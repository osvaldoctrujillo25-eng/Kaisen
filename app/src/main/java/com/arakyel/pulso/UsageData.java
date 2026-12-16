package com.arakyel.pulso;

import android.app.AppOpsManager;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Process;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Tiempo en pantalla de los últimos 7 días y las apps más usadas hoy, a partir de los eventos de uso de Android. */
final class UsageData {

    private static final long HOUR = 3600000L;
    /** Pantalla de inicio que Kaizen tenía antes: sus eventos viejos no cuentan como uso. */
    private static final String OLD_LAUNCHER = "com.arakyel.pulso.LauncherActivity";

    /** Milisegundos por día; el último (6) es hoy. */
    final long[] days = new long[7];
    /** Apps más usadas hoy, de mayor a menor. */
    String[] names = {};
    long[] ms = {};

    private final long[] start = new long[8];
    private final Map<String, Long> todayApp = new HashMap<>();
    private final Set<String> homes = new HashSet<>();

    private UsageData() {}

    @SuppressWarnings("deprecation")
    private static boolean allowed(Context c) {
        AppOpsManager a = (AppOpsManager) c.getSystemService(Context.APP_OPS_SERVICE);
        return a != null && a.checkOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS, Process.myUid(), c.getPackageName())
                == AppOpsManager.MODE_ALLOWED;
    }

    /** Devuelve null si falta el permiso "Acceso a uso". */
    static UsageData load(Context c) {
        if (!allowed(c)) return null;
        UsageData u = new UsageData();
        u.read(c);
        return u;
    }

    private void read(Context c) {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        cal.add(Calendar.DAY_OF_YEAR, -6);
        for (int i = 0; i < 8; i++) {
            start[i] = cal.getTimeInMillis();
            cal.add(Calendar.DAY_OF_YEAR, 1);
        }
        long now = System.currentTimeMillis();
        PackageManager pm = c.getPackageManager();
        for (ResolveInfo r : pm.queryIntentActivities(new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME), 0)) {
            homes.add(r.activityInfo.packageName);
        }
        homes.add("com.android.systemui");
        homes.remove(c.getPackageName());

        // Los 6 días anteriores ya no cambian: se calculan una vez al día y después solo se lee hoy.
        SharedPreferences p = c.getSharedPreferences("kaizen_usage", Context.MODE_PRIVATE);
        String[] past = p.getString("past", "").split(",");
        boolean cached = past.length == 6 && WidgetData.today().equals(p.getString("day", ""));

        UsageStatsManager um = (UsageStatsManager) c.getSystemService(Context.USAGE_STATS_SERVICE);
        UsageEvents ev = um.queryEvents(cached ? start[6] - 6 * HOUR : start[0], now);
        UsageEvents.Event e = new UsageEvents.Event();
        Map<String, Long> open = new HashMap<>();   // paquete/clase -> desde cuándo está en pantalla
        while (ev.hasNextEvent()) {
            ev.getNextEvent(e);
            int type = e.getEventType();
            long ts = e.getTimeStamp();
            if (type == 16) {   // pantalla apagada: cierra todo lo abierto
                for (Map.Entry<String, Long> o : open.entrySet()) span(o.getKey(), o.getValue(), ts);
                open.clear();
                continue;
            }
            if (type != 1 && type != 2) continue;
            String key = e.getPackageName() + "/" + e.getClassName();
            if (type == 1) {
                open.put(key, ts);
            } else {
                Long from = open.remove(key);
                if (from != null) span(key, from, ts);
            }
        }
        for (Map.Entry<String, Long> o : open.entrySet()) span(o.getKey(), o.getValue(), now);

        if (cached) {
            for (int i = 0; i < 6; i++) days[i] = Long.parseLong(past[i]);
        } else {
            StringBuilder b = new StringBuilder();
            for (int i = 0; i < 6; i++) b.append(i > 0 ? "," : "").append(days[i]);
            p.edit().putString("past", b.toString()).putString("day", WidgetData.today()).apply();
        }

        List<Map.Entry<String, Long>> top = new ArrayList<>(todayApp.entrySet());
        Collections.sort(top, (a, b) -> Long.compare(b.getValue(), a.getValue()));
        List<String> n = new ArrayList<>();
        List<Long> t = new ArrayList<>();
        for (Map.Entry<String, Long> a : top) {
            if (n.size() == 4 || a.getValue() < 30000L) break;
            try {
                n.add(pm.getApplicationLabel(pm.getApplicationInfo(a.getKey(), 0)).toString());
                t.add(a.getValue());
            } catch (PackageManager.NameNotFoundException ignored) {
                // sin nombre visible (servicios del sistema): no se lista
            }
        }
        names = n.toArray(new String[0]);
        ms = new long[t.size()];
        for (int i = 0; i < ms.length; i++) ms[i] = t.get(i);
    }

    /** Suma un intervalo a su día (lo parte en la medianoche) y, si es de hoy, a su app. */
    private void span(String key, long from, long to) {
        int slash = key.indexOf('/');
        String pkg = key.substring(0, slash);
        if (homes.contains(pkg) || OLD_LAUNCHER.equals(key.substring(slash + 1))) return;
        to = Math.min(to, from + 6 * HOUR);   // evita intervalos que nunca se cerraron
        for (int i = 0; i < 7; i++) {
            long ov = Math.min(to, start[i + 1]) - Math.max(from, start[i]);
            if (ov <= 0) continue;
            days[i] += ov;
            if (i == 6) {
                Long cur = todayApp.get(pkg);
                todayApp.put(pkg, (cur == null ? 0L : cur) + ov);
            }
        }
    }
}
