package com.arakyel.pulso;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;

/** Widget de estadísticas (solo lectura): anillos de agua, comidas y entreno de hoy, y los últimos 7 días. */
public class StatsWidget extends AppWidgetProvider {

    @Override
    public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
        render(c, m, ids);
    }

    @Override
    public void onAppWidgetOptionsChanged(Context c, AppWidgetManager m, int id, Bundle options) {
        render(c, m, new int[]{id});
    }

    static void render(Context c, AppWidgetManager m, int[] ids) {
        String[] days = WidgetData.last7();
        int[] pct = new int[7];
        boolean[] trained = new boolean[7];
        for (int i = 0; i < 7; i++) {
            pct[i] = WidgetData.waterPct(c, days[i]);
            trained[i] = WidgetData.trained(c, days[i]);
        }
        int meals = 0, streak = WidgetData.streak(c), ml = WidgetData.water(c);
        for (String s : new String[]{"d", "a", "c"}) if (WidgetData.meals(c, s) > 0) meals++;
        String water = WidgetData.fmtWater(c, ml);

        for (int id : ids) {
            int[] z = WidgetArt.size(m, id);
            RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_chart);
            v.setImageViewBitmap(R.id.c_img, WidgetArt.stats(c, z[0], z[1], WidgetArt.density(c), WidgetData.accent(c), 7 - WidgetData.visibleDays(c), streak,
                    ml / (float) WidgetData.goal(c), water, meals, trained[6], pct, trained, WidgetData.last7Letters(c)));
            v.setContentDescription(R.id.c_img, Txt.t(c, "RACHA") + " " + streak + ". " + Txt.t(c, "Agua") + " " + water + ". "
                    + Txt.t(c, "Comidas") + " " + meals + "/3. " + Txt.t(c, "Entreno") + ": " + Txt.t(c, trained[6] ? "Hecho" : "Pendiente"));
            v.setOnClickPendingIntent(R.id.c_root, WaterWidget.open(c, "inicio", 3300));
            m.updateAppWidget(id, v);
        }
    }
}
