package com.arakyel.pulso;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/**
 * Datos que muestran los widgets de estadísticas, agua y comida.
 * La app (index.html) envía el resumen del día; lo que se registra desde un widget
 * se guarda como "pendiente" y la app lo incorpora la próxima vez que se abre.
 */
final class WidgetData {

    private WidgetData() {}

    static final String P = "kaizen_widget";

    static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(P, Context.MODE_PRIVATE);
    }

    static String today() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
    }

    static String nowTime() {
        return new SimpleDateFormat("HH:mm", Locale.US).format(new Date());
    }

    /** desayuno antes de las 12:00, almuerzo hasta las 18:00 y cena después (igual que la app). */
    static String slotNow() {
        int h = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
        return h < 12 ? "d" : h < 18 ? "a" : "c";
    }

    /** Valores del día de hoy: si lo guardado es de otro día, agua y comidas empiezan en cero. */
    static int water(Context c) {
        SharedPreferences p = prefs(c);
        return today().equals(p.getString("date", "")) ? p.getInt("water", 0) : 0;
    }

    static int meals(Context c, String slot) {
        SharedPreferences p = prefs(c);
        return today().equals(p.getString("date", "")) ? p.getInt("m_" + slot, 0) : 0;
    }

    static int goal(Context c) {
        return Math.max(1, prefs(c).getInt("goal", 3000));
    }

    static String unit(Context c) {
        return prefs(c).getString("unit", "L");
    }

    static int quick(Context c, int i) {
        return prefs(c).getInt("q" + i, i == 1 ? 250 : 500);
    }

    private static SimpleDateFormat dayFmt() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    }

    /** 0 = lunes … 6 = domingo. */
    static int dow(Calendar d) {
        return (d.get(Calendar.DAY_OF_WEEK) + 5) % 7;
    }

    /** Fechas (yyyy-MM-dd) de los últimos 7 días; hoy es la última. */
    static String[] last7() {
        Calendar d = Calendar.getInstance();
        d.add(Calendar.DAY_OF_MONTH, -6);
        String[] out = new String[7];
        for (int i = 0; i < 7; i++) {
            out[i] = dayFmt().format(d.getTime());
            d.add(Calendar.DAY_OF_MONTH, 1);
        }
        return out;
    }

    /** Inicial de cada uno de los últimos 7 días (X = miércoles). */
    static String[] last7Letters(Context c) {
        int t = dow(Calendar.getInstance());
        String[] out = new String[7];
        for (int i = 0; i < 7; i++) out[i] = Txt.t(c, "LMXJVSD").substring((t + i + 1) % 7, (t + i + 1) % 7 + 1);
        return out;
    }

    /** Cuántos de los últimos 7 días cuentan: los anteriores al día de inicio no se dibujan. */
    static int visibleDays(Context c) {
        String start = prefs(c).getString("start", "");
        int n = 0;
        for (String d : last7()) if (d.compareTo(start) >= 0) n++;
        return Math.max(1, n);
    }

    /** Color de acento elegido en Ajustes de Kaizen. */
    static int accent(Context c) {
        try {
            return 0xFF000000 | Integer.parseInt(prefs(c).getString("accent", "#dc2626").substring(1), 16);
        } catch (Exception e) {
            return 0xFFDC2626;
        }
    }

    static boolean trained(Context c, String day) {
        return prefs(c).getStringSet("wk", new HashSet<String>()).contains(day);
    }

    /** Agua de uno de los últimos 7 días, en % de su meta (puede pasar de 100). */
    static int waterPct(Context c, String day) {
        SharedPreferences p = prefs(c);
        // El día guardado (hoy, o el último con datos) se calcula con lo registrado desde los widgets
        if (day.equals(p.getString("date", ""))) return (int) (p.getInt("water", 0) * 100L / goal(c));
        try {
            return new JSONObject(p.getString("wp", "{}")).optInt(day, 0);
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Racha calculada por la app. Si desde entonces pasó un día con entreno planeado
     * y sin registrar, la racha se cortó (misma regla que streaks() en index.html).
     */
    static int streak(Context c) {
        int n = prefs(c).getInt("streak", 0);
        if (n == 0) return 0;
        String plan = prefs(c).getString("plan", "0000000"), t = today();
        Calendar d = Calendar.getInstance();
        try {
            d.setTime(dayFmt().parse(prefs(c).getString("sdate", t)));
        } catch (Exception e) {
            return n;
        }
        for (int i = 0; i < 8; i++) {
            String k = dayFmt().format(d.getTime());
            if (k.compareTo(t) >= 0) break;
            if (plan.charAt(dow(d)) == '1' && !trained(c, k)) return 0;
            d.add(Calendar.DAY_OF_MONTH, 1);
        }
        return n;
    }

    private static Set<String> toSet(JSONArray a) {
        Set<String> s = new HashSet<>();
        if (a != null) for (int i = 0; i < a.length(); i++) s.add(a.optString(i));
        return s;
    }

    static String fmtWater(Context c, int ml) {
        if ("ml".equals(unit(c))) {
            return NumberFormat.getIntegerInstance(Locale.US).format(ml) + " ml";
        }
        double l = ml / 1000.0;
        return String.format(Locale.US, ml % 100 == 0 ? "%.1f L" : "%.2f L", l);
    }

    /** Resumen enviado por la app. Suma lo pendiente de hoy que la app aún no conoce. */
    static void setFromApp(Context c, String json) {
        try {
            JSONObject o = new JSONObject(json);
            String look = prefs(c).getString("lang", "") + prefs(c).getString("accent", "");
            String date = o.optString("date", today());
            int water = o.optInt("water", 0);
            int md = o.optInt("d", 0), ma = o.optInt("a", 0), mc = o.optInt("c", 0);
            JSONArray pend = new JSONArray(prefs(c).getString("pending", "[]"));
            for (int i = 0; i < pend.length(); i++) {
                JSONObject e = pend.getJSONObject(i);
                if (!date.equals(e.optString("date"))) continue;
                if ("w".equals(e.optString("t"))) water += e.optInt("ml", 0);
                else if ("m".equals(e.optString("t"))) {
                    String s = e.optString("slot", "d");
                    if ("d".equals(s)) md++;
                    else if ("a".equals(s)) ma++;
                    else mc++;
                }
            }
            prefs(c).edit()
                    .putString("date", date)
                    .putInt("water", water)
                    .putInt("goal", o.optInt("goal", 3000))
                    .putString("unit", o.optString("unit", "L"))
                    .putInt("m_d", md).putInt("m_a", ma).putInt("m_c", mc)
                    .putInt("q1", o.optInt("q1", 250))
                    .putInt("q2", o.optInt("q2", 500))
                    .putStringSet("wk", toSet(o.optJSONArray("wk")))
                    .putString("wp", o.has("wp") ? o.getJSONObject("wp").toString() : "{}")
                    .putString("lang", o.optString("lang", "es"))
                    .putString("start", o.optString("start", ""))
                    .putString("accent", o.optString("accent", "#dc2626"))
                    .putInt("streak", o.optInt("streak", 0))
                    .putString("plan", o.optString("plan", "0000000"))
                    .putString("sdate", date)
                    .apply();
            // Idioma o color nuevos: el widget de tiempo de uso también se redibuja
            if (!look.equals(o.optString("lang", "es") + o.optString("accent", "#dc2626"))) UsageWidget.refresh(c);
        } catch (Exception ignored) {
        }
        updateAll(c);
    }

    /** Si lo guardado es de otro día, deja el día de hoy en cero (conserva meta y unidades). */
    private static SharedPreferences.Editor rollDay(Context c) {
        SharedPreferences p = prefs(c);
        SharedPreferences.Editor ed = p.edit();
        if (!today().equals(p.getString("date", ""))) {
            // Antes de empezar el día, guarda el agua del anterior para la gráfica
            String old = p.getString("date", "");
            try {
                JSONObject wp = new JSONObject(p.getString("wp", "{}"));
                wp.put(old, waterPct(c, old));
                ed.putString("wp", wp.toString());
            } catch (Exception ignored) {
            }
            ed.putString("date", today()).putInt("water", 0).putInt("m_d", 0).putInt("m_a", 0).putInt("m_c", 0);
        }
        return ed;
    }

    private static void addPending(Context c, JSONObject e) {
        try {
            JSONArray a = new JSONArray(prefs(c).getString("pending", "[]"));
            a.put(e);
            prefs(c).edit().putString("pending", a.toString()).apply();
        } catch (Exception ignored) {
        }
    }

    static String addWater(Context c, int ml) {
        if (ml <= 0) return "";
        String id = "wg" + System.currentTimeMillis();
        rollDay(c).apply();
        prefs(c).edit().putInt("water", water(c) + ml).apply();
        try {
            JSONObject e = new JSONObject();
            e.put("t", "w");
            e.put("id", id);
            e.put("date", today());
            e.put("time", nowTime());
            e.put("ml", ml);
            addPending(c, e);
        } catch (Exception ignored) {
        }
        updateAll(c);
        return id;
    }

    /** Registra una comida a la hora actual y devuelve la franja ("d", "a" o "c"). */
    static String addMeal(Context c) {
        String slot = slotNow();
        rollDay(c).apply();
        prefs(c).edit().putInt("m_" + slot, meals(c, slot) + 1).apply();
        try {
            JSONObject e = new JSONObject();
            e.put("t", "m");
            e.put("id", "mg" + System.currentTimeMillis());
            e.put("date", today());
            e.put("time", nowTime());
            e.put("slot", slot);
            addPending(c, e);
        } catch (Exception ignored) {
        }
        updateAll(c);
        return slot;
    }

    /** Hora con la que se anota una comida de la franja pedida: la actual si coincide, o una típica. */
    private static String timeForSlot(String slot) {
        if (slot.equals(slotNow())) return nowTime();
        return "d".equals(slot) ? "08:00" : "a".equals(slot) ? "13:00" : "19:00";
    }

    /** Registra una comida en la franja indicada ("d", "a" o "c") y devuelve el id del registro. */
    static String addMealSlot(Context c, String slot) {
        if (!"d".equals(slot) && !"a".equals(slot) && !"c".equals(slot)) return "";
        String id = "mg" + System.currentTimeMillis();
        rollDay(c).apply();
        prefs(c).edit().putInt("m_" + slot, meals(c, slot) + 1).apply();
        try {
            JSONObject e = new JSONObject();
            e.put("t", "m");
            e.put("id", id);
            e.put("date", today());
            e.put("time", timeForSlot(slot));
            e.put("slot", slot);
            addPending(c, e);
        } catch (Exception ignored) {
        }
        updateAll(c);
        return id;
    }

    /** Marca que hoy se entrenó. Kaizen lo convierte en una sesión rápida la próxima vez que se abre. */
    static String addWorkout(Context c) {
        String id = "kg" + System.currentTimeMillis();
        try {
            JSONObject e = new JSONObject();
            e.put("t", "k");
            e.put("id", id);
            e.put("date", today());
            e.put("time", nowTime());
            addPending(c, e);
        } catch (Exception ignored) {
        }
        return id;
    }

    /** Lo registrado que Kaizen aún no ha incorporado (no lo borra). */
    static String peekPending(Context c) {
        return prefs(c).getString("pending", "[]");
    }

    /** Quita un registro que sigue pendiente. Devuelve false si Kaizen ya lo incorporó. */
    static boolean undo(Context c, String id) {
        try {
            JSONArray a = new JSONArray(prefs(c).getString("pending", "[]"));
            JSONArray out = new JSONArray();
            JSONObject hit = null;
            for (int i = 0; i < a.length(); i++) {
                JSONObject e = a.getJSONObject(i);
                if (hit == null && id.equals(e.optString("id"))) hit = e;
                else out.put(e);
            }
            if (hit == null) return false;
            SharedPreferences.Editor ed = prefs(c).edit().putString("pending", out.toString());
            if (today().equals(hit.optString("date"))) {
                if ("w".equals(hit.optString("t"))) {
                    ed.putInt("water", Math.max(0, prefs(c).getInt("water", 0) - hit.optInt("ml", 0)));
                } else if ("m".equals(hit.optString("t"))) {
                    String k = "m_" + hit.optString("slot", "d");
                    ed.putInt(k, Math.max(0, prefs(c).getInt(k, 0) - 1));
                }
            }
            ed.apply();
            updateAll(c);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /** Entrega a la app lo registrado desde los widgets y lo borra de aquí. */
    static String takePending(Context c) {
        String s = prefs(c).getString("pending", "[]");
        prefs(c).edit().putString("pending", "[]").apply();
        return s;
    }

    static void updateAll(Context c) {
        try {
            AppWidgetManager m = AppWidgetManager.getInstance(c);
            int[] s = m.getAppWidgetIds(new ComponentName(c, StatsWidget.class));
            if (s != null && s.length > 0) StatsWidget.render(c, m, s);
            int[] w = m.getAppWidgetIds(new ComponentName(c, WaterWidget.class));
            if (w != null && w.length > 0) WaterWidget.render(c, m, w);
            int[] f = m.getAppWidgetIds(new ComponentName(c, MealWidget.class));
            if (f != null && f.length > 0) MealWidget.render(c, m, f);
        } catch (Exception ignored) {
        }
    }
}
