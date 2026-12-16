package com.arakyel.pulso;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.RemoteViews;

/**
 * Widget de tiempo de uso: total de hoy, apps más usadas y últimos 7 días.
 * Se actualiza cada 30 min, al abrir Kaizen y al tocarlo. Sin permiso, tocarlo abre "Acceso a uso".
 */
public class UsageWidget extends AppWidgetProvider {

    private static final String REFRESH = "com.arakyel.pulso.WIDGET_USAGE_REFRESH";

    @Override
    public void onReceive(Context c, Intent i) {
        super.onReceive(c, i);
        if (REFRESH.equals(i.getAction())) update(c, all(c));
    }

    @Override
    public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
        update(c, ids);
    }

    @Override
    public void onAppWidgetOptionsChanged(Context c, AppWidgetManager m, int id, Bundle options) {
        update(c, new int[]{id});
    }

    private static int[] all(Context c) {
        return AppWidgetManager.getInstance(c).getAppWidgetIds(new ComponentName(c, UsageWidget.class));
    }

    private static Intent refreshIntent(Context c) {
        return new Intent(c, UsageWidget.class).setAction(REFRESH);
    }

    static void refresh(Context c) {
        int[] ids = all(c);
        if (ids != null && ids.length > 0) c.sendBroadcast(refreshIntent(c));
    }

    /** Leer el uso puede tardar: se hace en otro hilo para no trabar el teléfono. */
    private void update(final Context c, final int[] ids) {
        if (ids == null || ids.length == 0) return;
        final PendingResult r = goAsync();
        new Thread(() -> {
            try {
                render(c, ids);
            } catch (Exception ignored) {
            } finally {
                if (r != null) r.finish();
            }
        }).start();
    }

    private static void render(Context c, int[] ids) {
        AppWidgetManager m = AppWidgetManager.getInstance(c);
        UsageData u = UsageData.load(c);
        int flags = PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE;
        PendingIntent tap = u == null
                ? PendingIntent.getActivity(c, 3401, new Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS)
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK), flags)
                : PendingIntent.getBroadcast(c, 3400, refreshIntent(c), flags);
        for (int id : ids) {
            int[] z = WidgetArt.size(m, id);
            RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_chart);
            v.setImageViewBitmap(R.id.c_img, WidgetArt.usage(c, z[0], z[1], WidgetArt.density(c), WidgetData.accent(c), u, WidgetData.last7Letters(c)));
            v.setContentDescription(R.id.c_img, Txt.t(c, "TIEMPO DE USO") + ": "
                    + (u == null ? Txt.t(c, "Toca para activar") : WidgetArt.dur(c, u.days[6])));
            v.setOnClickPendingIntent(R.id.c_root, tap);
            m.updateAppWidget(id, v);
        }
    }
}
