package com.arakyel.pulso;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Bundle;

import java.util.Locale;

/**
 * Dibuja los widgets de estadísticas y de tiempo de uso. Android no permite anillos en un widget,
 * así que se pintan en una imagen del tamaño exacto del widget. Todas las medidas están en dp.
 */
final class WidgetArt {

    static final int FG = 0xFFFFFFFF, DIM = 0xFF8E8E93, TRACK = 0xFF1F1F1F, LINE = 0xFF262626, DOT = 0xFF3A3A3A;
    private static final Typeface SANS = Typeface.create("sans-serif", Typeface.NORMAL);
    private static final Typeface BOLD = Typeface.create("sans-serif", Typeface.BOLD);
    private static final float PAD = 18, HEAD = 22;

    private final Context c;
    private final Canvas g;
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final float w, h;
    private final int accent;   // color de acento elegido en Kaizen (rojo por defecto)

    private WidgetArt(Context c, Bitmap b, float w, float h, float density, int accent) {
        this.c = c;
        this.accent = accent;
        this.w = w;
        this.h = h;
        g = new Canvas(b);
        g.scale(density, density);
    }

    /** Ancho y alto (dp) del widget con el teléfono en vertical. */
    static int[] size(AppWidgetManager m, int id) {
        Bundle o = m.getAppWidgetOptions(id);
        int w = o.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH, 0);
        int h = o.getInt(AppWidgetManager.OPTION_APPWIDGET_MAX_HEIGHT, 0);
        return new int[]{w > 0 ? Math.min(w, 600) : 330, h > 0 ? Math.min(h, 500) : 230};
    }

    static float density(Context c) {
        return c.getResources().getDisplayMetrics().density;
    }

    private static Bitmap bitmap(int w, int h, float d) {
        return Bitmap.createBitmap(Math.round(w * d), Math.round(h * d), Bitmap.Config.ARGB_8888);
    }

    // ---------- Estadísticas de Kaizen ----------

    static Bitmap stats(Context c, int w, int h, float d, int accent, int from, int streak, float water, String waterText, int meals,
                        boolean done, int[] pct, boolean[] trained, String[] letters) {
        Bitmap b = bitmap(w, h, d);
        new WidgetArt(c, b, w, h, d, accent).drawStats(from, streak, water, waterText, meals, done, pct, trained, letters);
        return b;
    }

    private void drawStats(int from, int streak, float water, String waterText, int meals, boolean done,
                           int[] pct, boolean[] trained, String[] letters) {
        header("KAIZEN", t("RACHA") + " " + streak);
        float room = h - 2 * PAD - HEAD;
        float week = room >= 108 ? Math.max(42, Math.min(96, room * .4f)) : 0;
        float ring = Math.min(Math.min(120, w * .34f), room - (week > 0 ? week + 10 : 0));
        float top = PAD + HEAD + (room - week - (week > 0 ? 10 : 0) - ring) / 2;

        float[] f = {water, meals / 3f, done ? 1 : 0};
        float stroke = ring * .07f, cx = PAD + ring / 2, cy = top + ring / 2;
        for (int i = 0; i < 3; i++) ring(cx, cy, ring / 2 - stroke / 2 - i * stroke * 1.5f, stroke, f[i]);

        String[] name = {t("Agua"), t("Comidas"), t("Entreno")};
        String[] val = {waterText, meals + " / 3", t(done ? "Hecho" : "Pendiente")};
        float x = PAD + ring + 16, right = w - PAD, row = Math.min(30, ring / 3), y = cy - row * 1.5f;
        float size = Math.min(15, row * .6f);
        // El nombre y su valor nunca se montan: si la fila más larga no cabe, baja el tamaño de las tres
        for (int i = 0; i < 3; i++) {
            float need = width(name[i], SANS, size) + width(val[i], BOLD, size * 1.07f), room2 = right - x - 16 - 10;
            if (need > room2) size *= room2 / need;
        }
        for (int i = 0; i < 3; i++) {
            float mid = y + row * (i + .5f);
            fill(tone(f[i]));
            g.drawCircle(x + 4, mid, 4, p);
            text(name[i], x + 16, mid + size * .35f, size, DIM, Paint.Align.LEFT);
            text(val[i], right, mid + size * .35f, size * 1.07f, f[i] > 0 ? FG : DIM, Paint.Align.RIGHT);
            if (i < 2) {
                fill(LINE);
                g.drawRect(x, y + row * (i + 1) - .5f, right, y + row * (i + 1) + .5f, p);
            }
        }
        if (week == 0) return;
        float bottom = h - PAD, col = (w - 2 * PAD) / 7, base = bottom - 24, max = week - 24;
        for (int i = from; i < 7; i++) {
            float x0 = PAD + col * (i - from + .5f), v = Math.min(1, pct[i] / 100f);
            bar(x0, base, Math.max(3, v * max), tone(v));
            fill(trained[i] ? 0xFFFFFFFF : DOT);
            g.drawCircle(x0, base + 7, 2.5f, p);
            text(letters[i], x0, bottom, 10, i == 6 ? FG : DIM, Paint.Align.CENTER);
        }
    }

    // ---------- Tiempo de uso ----------

    static Bitmap usage(Context c, int w, int h, float d, int accent, UsageData u, String[] letters) {
        Bitmap b = bitmap(w, h, d);
        new WidgetArt(c, b, w, h, d, accent).drawUsage(u, letters);
        return b;
    }

    private void drawUsage(UsageData u, String[] letters) {
        header(t("TIEMPO DE USO"), t("HOY"));
        if (u == null) {
            text(t("Toca para activar"), PAD, h / 2 + 4, 20, FG, Paint.Align.LEFT);
            text(t("Permite “Acceso a uso” para Kaizen"), PAD, h / 2 + 24, 12, DIM, Paint.Align.LEFT);
            return;
        }
        float room = h - 2 * PAD - HEAD, total = 38;
        float week = room >= 118 ? Math.max(38, Math.min(56, room * .28f)) : 0;
        int rows = Math.min(u.names.length, Math.min(4, (int) ((room - total - week) / 20)));
        float row = rows > 0 ? Math.min(26, (room - total - week - (week > 0 ? 6 : 0)) / rows) : 0;
        String sum = dur(c, u.days[6]);
        float big = Math.min(32, 32 * (w - 2 * PAD) / width(sum, BOLD, 32));
        text(sum, PAD - 1, PAD + HEAD + 27, big, FG, Paint.Align.LEFT);

        float y = PAD + HEAD + total, bx = PAD + (w - 2 * PAD) * .31f, br = w - PAD - 54;
        for (int i = 0; i < rows; i++) {
            float mid = y + row * (i + .5f);
            text(fit(u.names[i], bx - PAD - 8, 14), PAD, mid + 5, 14, FG, Paint.Align.LEFT);
            pill(bx, br, mid, TRACK);
            pill(bx, bx + Math.max(5, (br - bx) * u.ms[i] / u.ms[0]), mid, accent);
            text(shortDur(u.ms[i]), w - PAD, mid + 5, 13, DIM, Paint.Align.RIGHT);
        }
        if (week == 0) return;
        long mx = 1;
        for (long t : u.days) mx = Math.max(mx, t);
        float bottom = h - PAD, col = (w - 2 * PAD) / 7, base = bottom - 13, max = week - 13;
        for (int i = 0; i < 7; i++) {
            float x0 = PAD + col * (i + .5f), v = u.days[i] / (float) mx;
            bar(x0, base, Math.max(3, v * max), tone(i == 6 ? 1 : v * .5f));
            text(letters[i], x0, bottom, 10, i == 6 ? FG : DIM, Paint.Align.CENTER);
        }
    }

    private String t(String es) {
        return Txt.t(c, es);
    }

    static String dur(Context c, long ms) {
        long m = Math.round(ms / 60000.0);
        String h = Txt.t(c, "h"), min = Txt.t(c, "min");
        return m >= 60 ? String.format(Locale.US, "%d %s %02d %s", m / 60, h, m % 60, min) : m + " " + min;
    }

    private static String shortDur(long ms) {
        long m = Math.round(ms / 60000.0);
        return m >= 60 ? String.format(Locale.US, "%dh%02d", m / 60, m % 60) : m + "m";
    }

    // ---------- Piezas ----------

    /** Acento según el avance (0 a 1): oscuro al empezar y pleno al completar. */
    private int tone(float f) {
        float k = .4f + .6f * Math.max(0, Math.min(1, f));
        return 0xFF000000 | Math.round((accent >> 16 & 255) * k) << 16
                | Math.round((accent >> 8 & 255) * k) << 8 | Math.round((accent & 255) * k);
    }

    private void fill(int color) {
        p.setStyle(Paint.Style.FILL);
        p.setColor(color);
    }

    private void text(String s, float x, float y, float size, int color, Paint.Align a) {
        fill(color);
        p.setTypeface(color == FG ? BOLD : SANS);
        p.setTextSize(size);
        p.setTextAlign(a);
        g.drawText(s, x, y, p);
    }

    private void header(String left, String right) {
        text("改善", PAD, PAD + 11, 13, accent, Paint.Align.LEFT);
        p.setLetterSpacing(.16f);
        text(left, PAD + 34, PAD + 10, 11, DIM, Paint.Align.LEFT);
        p.setLetterSpacing(.06f);
        text(right, w - PAD, PAD + 10, 12, FG, Paint.Align.RIGHT);
        p.setLetterSpacing(0);
    }

    private float width(String s, Typeface f, float size) {
        p.setTypeface(f);
        p.setTextSize(size);
        return p.measureText(s);
    }

    private String fit(String s, float max, float size) {
        p.setTypeface(BOLD);
        p.setTextSize(size);
        if (p.measureText(s) <= max) return s;
        int n = s.length();
        while (n > 1 && p.measureText(s.substring(0, n) + "…") > max) n--;
        return s.substring(0, n).trim() + "…";
    }

    private void ring(float cx, float cy, float r, float stroke, float f) {
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(stroke);
        p.setColor(TRACK);
        g.drawCircle(cx, cy, r, p);
        p.setColor(tone(f));
        p.setStrokeCap(Paint.Cap.ROUND);
        // Un arco mínimo deja el punto inicial visible cuando está en cero
        g.drawArc(new RectF(cx - r, cy - r, cx + r, cy + r), -90, Math.max(.1f, Math.min(1, f) * 360), false, p);
    }

    private void pill(float x1, float x2, float mid, int color) {
        fill(color);
        g.drawRoundRect(new RectF(x1, mid - 2.5f, x2, mid + 2.5f), 2.5f, 2.5f, p);
    }

    private void bar(float cx, float base, float height, int color) {
        fill(color);
        float a = Math.min(5, height), b = Math.min(2, height);
        Path s = new Path();
        s.addRoundRect(new RectF(cx - 11, base - height, cx + 11, base),
                new float[]{a, a, a, a, b, b, b, b}, Path.Direction.CW);
        g.drawPath(s, p);
    }
}
