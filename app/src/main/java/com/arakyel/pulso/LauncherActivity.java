package com.arakyel.pulso;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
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
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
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
