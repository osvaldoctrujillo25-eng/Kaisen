package com.arakyel.pulso;

import android.content.Context;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/** Textos de los widgets en el idioma elegido en Kaizen (Ajustes > Idioma). */
final class Txt {

    private Txt() {}

    // español -> inglés, ruso, chino
    private static final Map<String, String[]> T = new HashMap<>();

    private static void add(String es, String en, String ru, String zh) {
        T.put(es, new String[]{en, ru, zh});
    }

    static {
        add("RACHA", "STREAK", "СЕРИЯ", "连续");
        add("Agua", "Water", "Вода", "喝水");
        add("Comidas", "Meals", "Еда", "饮食");
        add("Entreno", "Workout", "Тренировка", "训练");
        add("Hecho", "Done", "Готово", "完成");
        add("Pendiente", "Pending", "Ожидает", "待完成");
        add("TIEMPO DE USO", "SCREEN TIME", "ВРЕМЯ ЭКРАНА", "使用时长");
        add("HOY", "TODAY", "СЕГОДНЯ", "今天");
        add("Toca para activar", "Tap to turn on", "Нажми, чтобы включить", "点击开启");
        add("Permite “Acceso a uso” para Kaizen", "Allow “Usage access” for Kaizen", "Разреши «Доступ к истории» для Kaizen", "请允许 Kaizen 的“使用情况访问权限”");
        add("h", "h", "ч", "小时");
        add("min", "min", "мин", "分钟");
        add("AGUA HOY", "WATER TODAY", "ВОДА СЕГОДНЯ", "今日喝水");
        add("COMIDAS HOY", "MEALS TODAY", "ЕДА СЕГОДНЯ", "今日饮食");
        add("¡Meta cumplida!", "Goal reached!", "Цель достигнута!", "目标达成！");
        add("de %s · faltan %s", "of %s · %s left", "из %s · осталось %s", "目标 %s · 还差 %s");
        add("+%s de agua", "+%s of water", "+%s воды", "喝水 +%s");
        add("Sin registrar", "Nothing logged", "Нет записей", "未记录");
        add("%d comida", "%d meal", "Приёмов: %d", "%d 餐");
        add("%d comidas", "%d meals", "Приёмов: %d", "%d 餐");
        add("Desayuno", "Breakfast", "Завтрак", "早餐");
        add("Almuerzo", "Lunch", "Обед", "午餐");
        add("Cena", "Dinner", "Ужин", "晚餐");
        add("+ Registrar: %s", "+ Log: %s", "+ Записать: %s", "+ 记录：%s");
        add("%s registrado · %s", "%s logged · %s", "%s: записано · %s", "%s已记录 · %s");
        add("LMXJVSD", "MTWTFSS", "ПВСЧПСВ", "一二三四五六日");
    }

    static String t(Context c, String es) {
        String l = WidgetData.prefs(c).getString("lang", "es");
        int i = "en".equals(l) ? 0 : "ru".equals(l) ? 1 : "zh".equals(l) ? 2 : -1;
        String[] r = i < 0 ? null : T.get(es);
        return r == null ? es : r[i];
    }

    static String f(Context c, String es, Object... args) {
        return String.format(Locale.US, t(c, es), args);
    }
}
