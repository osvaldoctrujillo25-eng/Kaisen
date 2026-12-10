package com.arakyel.pulso;

import android.app.Activity;
import android.app.AppOpsManager;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.speech.RecognizerIntent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.webkit.WebViewAssetLoader;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Locale;
import java.util.Set;

/**
 * Kaizen Launcher: pantalla de inicio minimalista dentro de la propia app Kaizen.
 * Carga assets/launcher.html con el mismo origen que la app (appassets.androidplatform.net),
 * así comparte el almacenamiento local y puede mostrar tus estadísticas reales
 * (agua, comidas, entreno y racha) sin pedir cuentas ni internet.
 */
public class LauncherActivity extends Activity {

    private static final String HOST = "appassets.androidplatform.net";
    private static final String URL = "https://" + HOST + "/assets/launcher.html";

    private WebView web;
    private boolean loaded = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        web = new WebView(this);
        web.setBackgroundColor(0xFF000000);
        web.setOverScrollMode(View.OVER_SCROLL_NEVER);
        web.setLongClickable(false);
        web.setOnLongClickListener(v -> true);
        web.setHapticFeedbackEnabled(false);
        setContentView(web);

        final WebViewAssetLoader loader = new WebViewAssetLoader.Builder()
                .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this))
                .build();

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(false);
        s.setSupportZoom(false);
        s.setTextZoom(100);

        web.setWebViewClient(new WebViewClient() {
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                return loader.shouldInterceptRequest(request.getUrl());
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri u = request.getUrl();
                if (HOST.equals(u.getHost())) return false;
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, u));
                } catch (Exception ignored) {
                }
                return true;
            }
        });

        web.addJavascriptInterface(new Bridge(), "LauncherBridge");
        web.loadUrl(URL);
        loaded = true;
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Al volver (de Kaizen u otra app) se refrescan las apps y las estadísticas.
        if (loaded) js("window.refreshApps&&window.refreshApps()");
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        // Botón de inicio estando ya aquí: cierra la lista y vuelve al reloj.
        if (Intent.ACTION_MAIN.equals(intent.getAction())) js("window.goHome&&window.goHome()");
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {
        // Un launcher no se cierra con "atrás": solo cierra menús y la lista.
        js("window.onBack&&window.onBack()");
    }

    @Override
    protected void onDestroy() {
        if (web != null) {
            web.removeJavascriptInterface("LauncherBridge");
            web.destroy();
            web = null;
        }
        super.onDestroy();
    }


    private boolean hasUsageAccess() {
        try {
            AppOpsManager aom = (AppOpsManager) getSystemService(Context.APP_OPS_SERVICE);
            int mode;
            if (Build.VERSION.SDK_INT >= 29) {
                mode = aom.unsafeCheckOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS,
                        android.os.Process.myUid(), getPackageName());
            } else {
                mode = aom.checkOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS,
                        android.os.Process.myUid(), getPackageName());
            }
            return mode == AppOpsManager.MODE_ALLOWED;
        } catch (Exception e) {
            return false;
        }
    }

    private static String dayKey(long t) {
        Calendar c = Calendar.getInstance();
        c.setTimeInMillis(t);
        return String.format(Locale.US, "%04d-%02d-%02d",
                c.get(Calendar.YEAR), c.get(Calendar.MONTH) + 1, c.get(Calendar.DAY_OF_MONTH));
    }

    private void computeUsage(JSONObject out) throws Exception {
        PackageManager pm = getPackageManager();
        UsageStatsManager um = (UsageStatsManager) getSystemService(Context.USAGE_STATS_SERVICE);

        // Inicio de cada uno de los últimos 7 días (hoy es el último).
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        cal.add(Calendar.DAY_OF_YEAR, -6);
        long[] ds = new long[8];
        for (int i = 0; i < 8; i++) {
            ds[i] = cal.getTimeInMillis();
            cal.add(Calendar.DAY_OF_YEAR, 1);
        }
        long now = System.currentTimeMillis();

        // Apps de pantalla de inicio (no cuentan como uso), salvo este mismo paquete.
        Set<String> homes = new HashSet<>();
        Intent hi = new Intent(Intent.ACTION_MAIN);
        hi.addCategory(Intent.CATEGORY_HOME);
        for (ResolveInfo ri : pm.queryIntentActivities(hi, 0)) homes.add(ri.activityInfo.packageName);
        homes.add("com.android.systemui");
        final String me = getPackageName();
        final String myLauncher = LauncherActivity.class.getName();

        long[] dayMs = new long[7];
        Map<String, Long> todayApp = new HashMap<>();
        Map<String, Long> open = new HashMap<>(); // paquete/clase -> inicio

        UsageEvents ev = um.queryEvents(ds[0], now);
        UsageEvents.Event e = new UsageEvents.Event();
        while (ev.hasNextEvent()) {
            ev.getNextEvent(e);
            int type = e.getEventType();
            long ts = e.getTimeStamp();
            if (type == 16) { // pantalla apagada: cierra todo lo abierto
                for (Map.Entry<String, Long> en : open.entrySet())
                    addSpan(en.getKey(), en.getValue(), ts, ds, dayMs, todayApp, homes, me, myLauncher);
                open.clear();
                continue;
            }
            String key = e.getPackageName() + "/" + e.getClassName();
            if (type == 1) { // ACTIVITY_RESUMED
                open.put(key, ts);
            } else if (type == 2) { // ACTIVITY_PAUSED
                Long st = open.remove(key);
                if (st != null) addSpan(key, st, ts, ds, dayMs, todayApp, homes, me, myLauncher);
            }
        }
        for (Map.Entry<String, Long> en : open.entrySet())
            addSpan(en.getKey(), en.getValue(), now, ds, dayMs, todayApp, homes, me, myLauncher);

        JSONArray days = new JSONArray();
        for (int i = 0; i < 7; i++) {
            JSONObject d = new JSONObject();
            d.put("d", dayKey(ds[i] + 3600000L));
            d.put("ms", dayMs[i]);
            days.put(d);
        }
        out.put("days", days);

        List<Map.Entry<String, Long>> top = new ArrayList<>(todayApp.entrySet());
        Collections.sort(top, (a, b) -> Long.compare(b.getValue(), a.getValue()));
        JSONArray arr = new JSONArray();
        for (Map.Entry<String, Long> en : top) {
            if (arr.length() >= 6) break;
            if (en.getValue() < 30000L) continue;
            String label;
            try {
                label = pm.getApplicationLabel(pm.getApplicationInfo(en.getKey(), 0)).toString();
            } catch (Exception ex) {
                continue; // sin nombre visible (servicios del sistema): no se lista
            }
            JSONObject o = new JSONObject();
            o.put("n", label);
            o.put("p", en.getKey());
            o.put("ms", en.getValue());
            arr.put(o);
        }
        out.put("top", arr);
    }

    /**
     * Apps ordenadas por uso real de los últimos 7 días: cada vez que abres una app suma un punto,
     * y los puntos de hace poco valen más (se reducen a la mitad cada ~2 días). Incluye cuándo se usó por última vez.
     */
    private JSONArray computeRanking() throws Exception {
        PackageManager pm = getPackageManager();
        UsageStatsManager um = (UsageStatsManager) getSystemService(Context.USAGE_STATS_SERVICE);
        long now = System.currentTimeMillis();
        long from = now - 7L * 24L * 3600000L;

        Set<String> homes = new HashSet<>();
        Intent hi = new Intent(Intent.ACTION_MAIN);
        hi.addCategory(Intent.CATEGORY_HOME);
        for (ResolveInfo ri : pm.queryIntentActivities(hi, 0)) homes.add(ri.activityInfo.packageName);
        homes.add("com.android.systemui");
        final String me = getPackageName();
        final String myLauncher = LauncherActivity.class.getName();

        Map<String, double[]> acc = new HashMap<>(); // paquete -> {puntos, última vez}
        String lastPkg = null;
        UsageEvents ev = um.queryEvents(from, now);
        UsageEvents.Event e = new UsageEvents.Event();
        while (ev.hasNextEvent()) {
            ev.getNextEvent(e);
            int type = e.getEventType();
            long ts = e.getTimeStamp();
            if (type == 16) { // pantalla apagada: la siguiente apertura vuelve a contar
                lastPkg = null;
                continue;
            }
            if (type != 1 && type != 2) continue;
            String pkg = e.getPackageName();
            boolean isHome = homes.contains(pkg) && !me.equals(pkg);
            if (me.equals(pkg) && myLauncher.equals(e.getClassName())) isHome = true;
            if (isHome) {
                if (type == 1) lastPkg = null; // volviste al inicio
                continue;
            }
            double[] a = acc.get(pkg);
            if (type == 1) {
                if (a == null) {
                    a = new double[]{0, 0};
                    acc.put(pkg, a);
                }
                if (!pkg.equals(lastPkg)) a[0] += Math.exp(-(double) (now - ts) / (2.9 * 86400000.0));
                if (ts > a[1]) a[1] = ts;
                lastPkg = pkg;
            } else if (a != null && ts > a[1]) {
                a[1] = ts;
            }
        }

        List<Map.Entry<String, double[]>> list = new ArrayList<>(acc.entrySet());
        Collections.sort(list, (x, y) -> Double.compare(y.getValue()[0], x.getValue()[0]));
        JSONArray arr = new JSONArray();
        for (Map.Entry<String, double[]> en : list) {
            if (arr.length() >= 40) break;
            JSONObject o = new JSONObject();
            o.put("p", en.getKey());
            o.put("s", en.getValue()[0]);
            o.put("l", (long) en.getValue()[1]);
            arr.put(o);
        }
        return arr;
    }

    /** Suma un intervalo de uso a su día (partiéndolo en la medianoche) y a la app de hoy. */
    private void addSpan(String key, long from, long to, long[] ds, long[] dayMs, Map<String, Long> todayApp,
                         Set<String> homes, String me, String myLauncher) {
        int slash = key.indexOf('/');
        String pkg = key.substring(0, slash), cls = key.substring(slash + 1);
        if (me.equals(pkg)) {
            if (myLauncher.equals(cls)) return;
        } else if (homes.contains(pkg)) {
            return;
        }
        if (to <= from) return;
        if (to - from > 6 * 3600000L) to = from + 6 * 3600000L; // evita intervalos que nunca se cerraron
        for (int i = 0; i < 7; i++) {
            long ov = Math.min(to, ds[i + 1]) - Math.max(from, ds[i]);
            if (ov > 0) {
                dayMs[i] += ov;
                if (i == 6) {
                    Long cur = todayApp.get(pkg);
                    todayApp.put(pkg, (cur == null ? 0L : cur) + ov);
                }
            }
        }
    }

    private static final int REQ_VOICE = 4711;

    /** Recibe lo que el reconocimiento de voz de Android entendió y se lo pasa a la página. */
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != REQ_VOICE) return;
        JSONArray arr = new JSONArray();
        if (resultCode == RESULT_OK && data != null) {
            ArrayList<String> r = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            if (r != null) for (String t : r) arr.put(t);
        }
        js("window.onVoice&&window.onVoice(" + arr.toString().replace("\u2028", "\\u2028").replace("\u2029", "\\u2029") + ")");
    }

    private void js(String code) {
        if (web != null) web.evaluateJavascript(code, null);
    }

    /** Funciones que la página puede llamar. Solo hay acciones sobre apps instaladas. */
    private class Bridge {

        @JavascriptInterface
        public String getApps() {
            PackageManager pm = getPackageManager();
            Intent q = new Intent(Intent.ACTION_MAIN);
            q.addCategory(Intent.CATEGORY_LAUNCHER);
            List<ResolveInfo> list = pm.queryIntentActivities(q, 0);
            final Locale loc = Locale.getDefault();
            List<String[]> apps = new ArrayList<>();
            Set<String> seen = new HashSet<>();
            for (ResolveInfo ri : list) {
                String pkg = ri.activityInfo.packageName;
                // Este mismo launcher no aparece en su propia lista.
                if (LauncherActivity.class.getName().equals(ri.activityInfo.name)) continue;
                if (!seen.add(pkg)) continue;
                CharSequence label = ri.loadLabel(pm);
                apps.add(new String[]{label == null ? pkg : label.toString(), pkg});
            }
            Collections.sort(apps, (a, b) -> a[0].toLowerCase(loc).compareTo(b[0].toLowerCase(loc)));
            JSONArray out = new JSONArray();
            try {
                for (String[] a : apps) {
                    JSONObject o = new JSONObject();
                    o.put("n", a[0]);
                    o.put("p", a[1]);
                    out.put(o);
                }
            } catch (Exception ignored) {
            }
            return out.toString();
        }

        @JavascriptInterface
        public void open(final String pkg) {
            runOnUiThread(() -> {
                try {
                    Intent i = getPackageManager().getLaunchIntentForPackage(pkg);
                    if (i != null) {
                        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(i);
                    }
                } catch (Exception ignored) {
                }
            });
        }

        @JavascriptInterface
        public void info(final String pkg) {
            runOnUiThread(() -> {
                try {
                    Intent i = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                            Uri.parse("package:" + pkg));
                    startActivity(i);
                } catch (Exception ignored) {
                }
            });
        }

        @JavascriptInterface
        public void uninstall(final String pkg) {
            runOnUiThread(() -> {
                try {
                    startActivity(new Intent(Intent.ACTION_DELETE, Uri.parse("package:" + pkg)));
                } catch (Exception ignored) {
                }
            });
        }


        // ---------- Registro rápido (como los widgets de Kaizen) ----------

        @JavascriptInterface
        public String logWater(int ml) {
            return WidgetData.addWater(LauncherActivity.this, Math.max(0, Math.min(ml, 5000)));
        }

        @JavascriptInterface
        public String logMeal(String slot) {
            return WidgetData.addMealSlot(LauncherActivity.this, slot == null ? "" : slot);
        }

        @JavascriptInterface
        public String logWorkout() {
            return WidgetData.addWorkout(LauncherActivity.this);
        }

        /** Registros hechos desde aquí que Kaizen aún no incorpora. */
        @JavascriptInterface
        public String getPending() {
            return WidgetData.peekPending(LauncherActivity.this);
        }

        @JavascriptInterface
        public boolean undo(String id) {
            return id != null && WidgetData.undo(LauncherActivity.this, id);
        }

        /** Cantidades rápidas de agua que ya usan los widgets de Kaizen. */
        @JavascriptInterface
        public String getQuick() {
            JSONObject o = new JSONObject();
            try {
                o.put("q1", WidgetData.quick(LauncherActivity.this, 1));
                o.put("q2", WidgetData.quick(LauncherActivity.this, 2));
            } catch (Exception ignored) {
            }
            return o.toString();
        }

        // ---------- Tiempo de uso ----------

        @JavascriptInterface
        public boolean usageAccess() {
            return hasUsageAccess();
        }

        @JavascriptInterface
        public void openUsageAccess() {
            runOnUiThread(() -> {
                try {
                    startActivity(new Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS,
                            Uri.parse("package:" + getPackageName())));
                } catch (Exception e) {
                    try {
                        startActivity(new Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS));
                    } catch (Exception ignored) {
                    }
                }
            });
        }

        /**
         * Tiempo en pantalla de los últimos 7 días y las apps más usadas hoy.
         * Se calcula con los eventos de uso de Android (no cuenta este launcher ni la pantalla de inicio).
         */
        @JavascriptInterface
        public String getUsage() {
            JSONObject out = new JSONObject();
            try {
                boolean ok = hasUsageAccess();
                out.put("access", ok);
                if (!ok) return out.toString();
                computeUsage(out);
            } catch (Exception ignored) {
            }
            return out.toString();
        }

        /** Las apps que más y más recientemente usas (para armar el inicio). Necesita el acceso a uso. */
        @JavascriptInterface
        public String getRanking() {
            JSONObject out = new JSONObject();
            try {
                boolean ok = hasUsageAccess();
                out.put("access", ok);
                out.put("apps", ok ? computeRanking() : new JSONArray());
            } catch (Exception ignored) {
            }
            return out.toString();
        }

        /** Abre el reconocimiento de voz de Android; el resultado vuelve por window.onVoice(lista). */
        @JavascriptInterface
        public void startVoice(final String langTag, final String prompt) {
            runOnUiThread(() -> {
                try {
                    Intent i = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
                    i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
                    i.putExtra(RecognizerIntent.EXTRA_LANGUAGE, langTag);
                    i.putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 5);
                    i.putExtra(RecognizerIntent.EXTRA_PROMPT, prompt);
                    startActivityForResult(i, REQ_VOICE);
                } catch (Exception e) {
                    js("window.onVoice&&window.onVoice(null,'unavailable')");
                }
            });
        }

        /** Pinta la barra de estado y la de navegación del color del tema activo. */
        @JavascriptInterface
        public void setBars(final String hex, final boolean lightBackground) {
            runOnUiThread(() -> {
                try {
                    int c = Color.parseColor(hex);
                    getWindow().setStatusBarColor(c);
                    getWindow().setNavigationBarColor(c);
                    web.setBackgroundColor(c);
                    View d = getWindow().getDecorView();
                    int f = d.getSystemUiVisibility();
                    int light = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
                    if (Build.VERSION.SDK_INT >= 26) light |= View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
                    d.setSystemUiVisibility(lightBackground ? (f | light) : (f & ~light));
                } catch (Exception ignored) {
                }
            });
        }
    }
}
