/* Traducciones de Kaizen. Solo se carga si el idioma no es español.
   Cada línea: español | inglés | ruso | chino.
   {} = cualquier texto (también se traduce) · {n} = número · ~ = plural opcional (s/es) · [a/b/c] = plural según el número */
(function(){
'use strict';
var L=localStorage.getItem('kz.lang'),COL={en:1,ru:2,zh:3}[L];
if(!COL)return;
var DATA=String.raw`
Pecho | Chest | Грудь | 胸部
Espalda | Back | Спина | 背部
Pierna | Legs | Ноги | 腿部
Hombro | Shoulders | Плечи | 肩部
Brazo | Arms | Руки | 手臂
Pec | Che | Гру | 胸
Esp | Bac | Спи | 背
Pie | Leg | Ног | 腿
Hom | Sho | Пле | 肩
Bra | Arm | Рук | 臂
Press banca | Bench press | Жим лёжа | 卧推
Press inclinado mancuernas | Incline dumbbell press | Жим гантелей на наклонной | 上斜哑铃卧推
Aperturas | Flyes | Разведения | 飞鸟
Fondos | Dips | Отжимания на брусьях | 双杠臂屈伸
Cruce de poleas | Cable crossover | Кроссовер | 绳索夹胸
Dominadas | Pull-ups | Подтягивания | 引体向上
Remo con barra | Barbell row | Тяга штанги в наклоне | 杠铃划船
Jalón al pecho | Lat pulldown | Тяга верхнего блока | 高位下拉
Remo en polea | Cable row | Тяга нижнего блока | 坐姿绳索划船
Peso muerto | Deadlift | Становая тяга | 硬拉
Sentadilla | Squat | Приседания | 深蹲
Peso muerto rumano | Romanian deadlift | Румынская тяга | 罗马尼亚硬拉
Prensa | Leg press | Жим ногами | 腿举
Zancadas | Lunges | Выпады | 弓步
Extensión de cuádriceps | Leg extension | Разгибание ног | 腿屈伸
Curl femoral | Leg curl | Сгибание ног | 腿弯举
Pantorrilla | Calf raise | Подъём на носки | 提踵
Press militar | Overhead press | Жим стоя | 站姿推举
Elevaciones laterales | Lateral raises | Махи в стороны | 侧平举
Pájaros | Reverse flyes | Обратные разведения | 反向飞鸟
Face pull | Face pull | Тяга к лицу | 面拉
Curl con barra | Barbell curl | Подъём штанги на бицепс | 杠铃弯举
Curl martillo | Hammer curl | Молотки | 锤式弯举
Extensión tríceps polea | Triceps pushdown | Разгибание на блоке | 绳索下压
Press francés | Skull crusher | Французский жим | 仰卧臂屈伸
Grupo | Group | Группа | 分组
Recordatorio | Reminder | Напоминание | 提醒
No se pudo guardar en este navegador. Exporta un respaldo. | Couldn't save in this browser. Export a backup. | Не удалось сохранить в браузере. Экспортируй копию. | 无法在此浏览器中保存，请导出备份。
Entreno libre | Free workout | Свободная тренировка | 自由训练
Grupo eliminado | Deleted group | Удалённая группа | 已删除的分组
Bajo peso | Underweight | Недостаточный вес | 偏瘦
Normal | Normal | Норма | 正常
Sobrepeso | Overweight | Избыточный вес | 超重
Obesidad | Obesity | Ожирение | 肥胖
¡Meta cumplida! | Goal reached! | Цель достигнута! | 目标达成！
Llevas | You've had | Выпито | 已喝
Llevas {} — te faltan {} para tus {} | {} so far — {} left to reach {} | Выпито {} — осталось {} до {} | 已喝 {}，距 {2} 还差 {1}
— te faltan {} para tus {} | — {} left to reach {} | — осталось {} до {} | ，距 {1} 还差 {0}
Correr | Running | Бег | 跑步
Nadar | Swimming | Плавание | 游泳
Otro | Other | Другое | 其他
Otros | Others | Другие | 其他
Desayuno | Breakfast | Завтрак | 早餐
Almuerzo | Lunch | Обед | 午餐
Cena | Dinner | Ужин | 晚餐
antes de las 12:00 | before 12:00 | до 12:00 | 12:00 之前
de 12:00 a 18:00 | 12:00 to 18:00 | с 12:00 до 18:00 | 12:00 至 18:00
después de las 18:00 | after 18:00 | после 18:00 | 18:00 之后
Progreso | Progress | Прогресс | 进度
Entrenos | Workouts | Тренировки | 训练
Bienestar | Wellness | Здоровье | 健康
Avisos | Alerts | Уведомления | 提醒
Ajustes | Settings | Настройки | 设置
Meta {} | Goal {} | Цель {} | 目标 {}
META {} | GOAL {} | ЦЕЛЬ {} | 目标 {}
Historial | History | История | 历史
registra más pesos | log more weights | добавь ещё замеры | 多记录几次体重
desde {} | since {} | с {} | 自 {}
toca “Altura” | tap “Height” | нажми «Рост» | 点“身高”
registra tu peso | log your weight | запиши вес | 记录体重
Cuerpo | Body | Тело | 身体
Peso actual | Current weight | Текущий вес | 当前体重
Cambio 30 días | 30-day change | За 30 дней | 30 天变化
Altura | Height | Рост | 身高
IMC | BMI | ИМТ | BMI
Registrar peso | Log weight | Записать вес | 记录体重
sesiones | sessions | тренировок | 次
sesión | session | тренировка | 次
Menos | Less | Меньше | 少
Más | More | Больше | 多
Vaso | Glass | Стакан | 一杯
Botella | Bottle | Бутылка | 一瓶
Termo | Flask | Термос | 保温杯
Jarra | Jug | Кувшин | 一壶
ml | ml | мл | 毫升
L | L | л | 升
Deshacer | Undo | Отменить | 撤销
Hecho | Done | Готово | 完成
con detalles | with details | с деталями | 有详情
No lo hiciste | You skipped it | Пропущено | 未完成
No | No | Нет | 否
Guardará los {n} ejercicio~ de tu rutina de {}. | Saves the {} exercise[/s] of your {} routine. | Сохранит {} упр. из программы «{}». | 将保存“{1}”计划中的 {0} 个动作。
{} no tiene rutina todavía: se guarda solo la sesión. | {} has no routine yet: only the session is saved. | Для «{}» ещё нет программы: сохранится только тренировка. | “{}”还没有计划：只保存本次训练。
Editar | Edit | Изменить | 编辑
Eliminar | Delete | Удалить | 删除
Recordatorios | Reminders | Напоминания | 提醒
No tienes recordatorios pendientes | No pending reminders | Нет активных напоминаний | 没有待办提醒
Abrir | Open | Открыть | 打开
Nuevo recordatorio | New reminder | Новое напоминание | 新提醒
Buenos días, {} | Good morning, {} | Доброе утро, {} | 早上好，{}
Buenas tardes, {} | Good afternoon, {} | Добрый день, {} | 下午好，{}
Buenas noches, {} | Good evening, {} | Добрый вечер, {} | 晚上好，{}
Buenos días | Good morning | Доброе утро | 早上好
Buenas tardes | Good afternoon | Добрый день | 下午好
Buenas noches | Good evening | Добрый вечер | 晚上好
Día | Day | День | 日
Semana | Week | Неделя | 周
Mes | Month | Месяц | 月
Año | Year | Год | 年
registradas | logged | записано | 已记录
promedio por día | daily average | в среднем за день | 日均
Cada cuadro es una comida del día: desayuno, almuerzo y cena. | Each square is a meal: breakfast, lunch and dinner. | Каждый квадрат — приём пищи: завтрак, обед и ужин. | 每个方块代表一餐：早餐、午餐和晚餐。
Desliza para cambiar de sección | Swipe to change section | Листай, чтобы сменить раздел | 滑动切换页面
Anterior | Previous | Назад | 上一个
Siguiente | Next | Вперёд | 下一个
día | day | день | 天
días | days | дн. | 天
día seguidos | day in a row | день подряд | 天连续
días seguidos | days in a row | дн. подряд | 天连续
Racha | Streak | Серия | 连续
Agua | Water | Вода | 喝水
{} días con meta | {} days on goal | {} дн. с целью | {} 天达标
Comidas | Meals | Еда | 饮食
Peso | Weight | Вес | 体重
Meta de agua cumplida | Water goal reached | Цель по воде достигнута | 喝水达标
💧 Meta de agua cumplida | 💧 Water goal reached | 💧 Цель по воде достигнута | 💧 喝水达标
= faltó al plan | = missed the plan | = пропуск по плану | = 未按计划
sin datos | no data | нет данных | 无数据
Cardio | Cardio | Кардио | 有氧
Fuerza | Strength | Силовые | 力量
Aún no hay cardio. Pulsa “Registrar” para tu primera sesión. | No cardio yet. Tap “Log” for your first session. | Кардио пока нет. Нажми «Записать», чтобы добавить первое. | 还没有有氧记录，点“记录”添加第一次。
Registrar | Log | Записать | 记录
Esta semana | This week | Эта неделя | 本周
Tiempo | Time | Время | 时间
Distancia | Distance | Дистанция | 距离
Mejor ritmo | Best pace | Лучший темп | 最佳配速
Sesiones | Sessions | Тренировки | 次数
Ritmo promedio por 100 m | Average pace per 100 m | Средний темп на 100 м | 每 100 米平均配速
Ritmo promedio por km | Average pace per km | Средний темп на км | 每公里平均配速
indica tiempo y distancia | enter time and distance | укажи время и дистанцию | 请填写时间和距离
Ej. bicicleta, remo, elíptica | E.g. bike, rowing, elliptical | Напр. велосипед, гребля | 例如：单车、划船机
Ej. {n} | E.g. {} | Напр. {} | 例如 {}
Fecha | Date | Дата | 日期
Tipo | Type | Тип | 类型
¿Qué hiciste? | What did you do? | Что делал? | 做了什么？
Tiempo (min) | Time (min) | Время (мин) | 时间（分钟）
Distancia (km) | Distance (km) | Дистанция (км) | 距离（公里）
Cancelar | Cancel | Отмена | 取消
Guardar | Save | Сохранить | 保存
Cumplido | Completed | Выполнено | 已完成
No realizado | Not done | Не сделано | 未完成
Pendiente | Pending | Ожидает | 待完成
Descanso | Rest | Отдых | 休息
Sin entrenos este día | No workouts this day | Нет тренировок в этот день | 当天没有训练
Añadir con detalles | Add with details | Добавить с деталями | 详细添加
Añadir sesión a este día | Add a session to this day | Добавить тренировку на этот день | 为当天添加训练
✓ Meta semanal cumplida | ✓ Weekly goal reached | ✓ Недельная цель достигнута | ✓ 本周目标达成
Te faltan {n} sesión(es) esta semana | {} session[/s] left this week | Осталось тренировок на неделе: {} | 本周还差 {} 次训练
Aún no hay sesiones. Registra tu primera o carga datos de prueba en Ajustes. | No sessions yet. Log your first or load sample data in Settings. | Тренировок пока нет. Запиши первую или загрузи демо-данные в Настройках. | 还没有训练。记录第一次，或在设置中加载示例数据。
Mes anterior | Previous month | Прошлый месяц | 上个月
Mes siguiente | Next month | Следующий месяц | 下个月
Programado: {} | Planned: {} | По плану: {} | 计划：{}
Programado: | Planned: | По плану: | 计划：
Agua: {} | Water: {} | Вода: {} | 喝水：{}
Semana actual | Current week | Текущая неделя | 本周
sesiones de la meta semanal | sessions of the weekly goal | тренировок из недельной цели | 次 / 每周目标
entrenos seguidos | workouts in a row | тренировок подряд | 次连续训练
{n} entreno~ seguidos | {} workouts in a row | тренировок подряд: {} | 连续训练 {} 次
{n} semana(s) seguidas con meta cumplida | {} week[/s] in a row on goal | недель подряд с целью: {} | 连续 {} 周达标
Registrar sesión | Log session | Записать тренировку | 记录训练
Editar plan | Edit plan | Изменить план | 编辑计划
Sesiones recientes | Recent sessions | Последние тренировки | 最近训练
Grupos y rutinas | Groups and routines | Группы и программы | 分组与计划
Hoy | Today | Сегодня | 今天
hoy | today | сегодня | 今天
Ayer | Yesterday | Вчера | 昨天
Mañana | Tomorrow | Завтра | 明天
Ir a hoy | Go to today | К сегодня | 回到今天
Sin tomas registradas este día | No drinks logged this day | Нет записей за этот день | 当天没有喝水记录
Día anterior | Previous day | Предыдущий день | 前一天
Día siguiente | Next day | Следующий день | 后一天
Cantidad exacta | Exact amount | Точное количество | 精确数量
Cantidad exacta ({}) | Exact amount ({}) | Точное количество ({}) | 精确数量（{}）
Registro del día | Day log | Записи за день | 当日记录
7 días hasta {} | 7 days up to {} | 7 дней до {} | 截至{}的 7 天
Últimos 7 días | Last 7 days | Последние 7 дней | 最近 7 天
Cuenta | Account | Аккаунт | 账户
Sesión iniciada | Signed in | Вход выполнен | 已登录
sin iniciar sesión | not signed in | вход не выполнен | 未登录
Nombre e inicio de sesión | Name and sign-in | Имя и вход | 姓名与登录
Idioma | Language | Язык | 语言
Apariencia | Appearance | Внешний вид | 外观
Color {} | {} color | Цвет: {} | {}
animaciones | animations | анимация | 动画
unidades | units | единицы | 单位
personalizado | custom | свой | 自定义
Hidratación | Hydration | Вода | 喝水
Meta diaria, botones rápidos y unidad | Daily goal, quick buttons and unit | Дневная цель, быстрые кнопки и единицы | 每日目标、快捷按钮和单位
Entrenamiento | Training | Тренировки | 训练
Plan semanal, grupos, colores y rutinas | Weekly plan, groups, colors and routines | План на неделю, группы, цвета и программы | 每周计划、分组、颜色与动作
Respaldo | Backup | Резервная копия | 备份
Exportar o importar tus datos | Export or import your data | Экспорт и импорт данных | 导出或导入数据
Datos | Data | Данные | 数据
Datos de prueba y borrar registros | Sample data and delete records | Демо-данные и удаление записей | 示例数据与清除记录
funciona sin conexión | works offline | работает без интернета | 可离线使用
Kaizen 改善 · funciona sin conexión | Kaizen 改善 · works offline | Kaizen 改善 · работает без интернета | Kaizen 改善 · 可离线使用
Si vas atrasado con tu meta de agua | If you're behind on your water goal | Если отстаёшь от цели по воде | 喝水进度落后时
Si no registraste desayuno, almuerzo o cena dentro de su franja | If you didn't log breakfast, lunch or dinner in time | Если не записал завтрак, обед или ужин вовремя | 未按时记录早餐、午餐或晚餐时
Si hoy toca entrenar y aún no lo marcas | If today is a training day and you haven't marked it | Если сегодня тренировка, а ты её не отметил | 今天有训练但尚未标记时
💧 Hora de tomar agua | 💧 Time to drink water | 💧 Пора попить воды | 💧 该喝水了
Llevas {} de {}. Te faltan {} para tu meta. | {} of {} so far. {} left to reach your goal. | Выпито {} из {}. До цели осталось {}. | 已喝 {} / {}，距目标还差 {}。
🍳 ¿Ya desayunaste? | 🍳 Had breakfast yet? | 🍳 Уже позавтракал? | 🍳 吃早餐了吗？
No has registrado el desayuno. La franja termina a las 12:00. | Breakfast isn't logged. The window ends at 12:00. | Завтрак не записан. Время до 12:00. | 还没记录早餐，12:00 截止。
🍽️ ¿Ya almorzaste? | 🍽️ Had lunch yet? | 🍽️ Уже пообедал? | 🍽️ 吃午餐了吗？
No has registrado el almuerzo. La franja termina a las 18:00. | Lunch isn't logged. The window ends at 18:00. | Обед не записан. Время до 18:00. | 还没记录午餐，18:00 截止。
🌙 ¿Ya cenaste? | 🌙 Had dinner yet? | 🌙 Уже поужинал? | 🌙 吃晚餐了吗？
No has registrado la cena de hoy. | Today's dinner isn't logged. | Сегодняшний ужин не записан. | 今天的晚餐还没记录。
🏋️ Hoy toca {} | 🏋️ Today: {} | 🏋️ Сегодня: {} | 🏋️ 今天练{}
Hoy toca {} | Today: {} | Сегодня: {} | 今天练{}
Aún no marcas el entreno de hoy. Entra y marca Hecho o No. | Today's workout isn't marked yet. Open and tap Done or No. | Тренировка ещё не отмечена. Открой и нажми «Готово» или «Нет». | 今天的训练还没标记，打开后点“完成”或“否”。
Vas atrasado con el agua | You're behind on water | Ты отстаёшь по воде | 喝水进度落后
Llevas {} de {} | {} of {} so far | Выпито {} из {} | 已喝 {} / {}
a esta hora deberías ir por {} | by now you should be at {} | к этому времени должно быть {} | 此时应喝到 {}
No registraste el desayuno | Breakfast not logged | Завтрак не записан | 未记录早餐
No registraste el almuerzo | Lunch not logged | Обед не записан | 未记录午餐
No registraste la cena | Dinner not logged | Ужин не записан | 未记录晚餐
Si ya comiste, regístralo para llevar la cuenta. | If you've eaten, log it to keep track. | Если уже поел, запиши это. | 如果已经吃了，记录一下吧。
Todavía no marcas el entreno de hoy. | Today's workout isn't marked yet. | Сегодняшняя тренировка не отмечена. | 今天的训练还没标记。
Pendiente de marcar. | Waiting to be marked. | Ещё не отмечено. | 待标记。
{n} registro~ añadido~ desde el widget | {} record[/s] added from the widget | Добавлено из виджета: {} | 已从小组件添加 {} 条记录
Quitar | Remove | Убрать | 移除
Unidad | Unit | Единица | 单位
Litros | Liters | Литры | 升
Mililitros | Milliliters | Миллилитры | 毫升
Meta diaria | Daily goal | Дневная цель | 每日目标
Se aplica desde hoy; los días anteriores conservan su meta. | Applies from today; earlier days keep their goal. | Действует с сегодня; прошлые дни сохраняют свою цель. | 从今天起生效，之前的日期保留原目标。
Botones rápidos (ml) | Quick buttons (ml) | Быстрые кнопки (мл) | 快捷按钮（毫升）
Añadir botón | Add button | Добавить кнопку | 添加按钮
Guardar botones | Save buttons | Сохранить кнопки | 保存按钮
Listo | Done | Готово | 完成
META SEMANAL | WEEKLY GOAL | ЦЕЛЬ НА НЕДЕЛЮ | 每周目标
El calendario usa este plan para marcar qué tocaba cada día. | The calendar uses this plan to mark each day. | Календарь использует этот план для отметок. | 日历按此计划标记每天的训练。
Rutina | Routine | Программа | 计划
{n} ejercicio~ | {} exercise[/s] | {} упр. | {} 个动作
{n} series | {} sets | {} подх. | {} 组
{n} min | {} min | {} мин | {} 分钟
{n} L | {} L | {} л | {} 升
{n} ml | {} ml | {} мл | {} 毫升
+{n} L | +{} L | +{} л | +{} 升
+{n} ml | +{} ml | +{} мл | +{} 毫升
Crear rutina | Create routine | Создать программу | 创建计划
Color de {} | Color of {} | Цвет: {} | {}的颜色
Nombre | Name | Имя | 名称
Eliminar grupo | Delete group | Удалить группу | 删除分组
Nuevo grupo | New group | Новая группа | 新分组
Plan semanal | Weekly plan | План на неделю | 每周计划
Grupos, colores y rutinas | Groups, colors and routines | Группы, цвета и программы | 分组、颜色与动作
Color personalizado | Custom color | Свой цвет | 自定义颜色
Color de la app | App color | Цвет приложения | 应用颜色
Cambia los botones y el menú. | Changes the buttons and menu. | Меняет кнопки и меню. | 更改按钮和菜单颜色。
Animaciones | Animations | Анимация | 动画
Activadas | On | Вкл. | 开启
Desactivadas | Off | Выкл. | 关闭
Animación de la portada al abrir la app. | Cover animation when opening the app. | Анимация при запуске. | 打开应用时的封面动画。
Unidad de peso | Weight unit | Единица веса | 体重单位
Cerrar | Close | Закрыть | 关闭
Tus datos ({n} registros) se guardan en este dispositivo y en tu cuenta. | Your data ({} records) is saved on this device and in your account. | Данные ({} записей) хранятся на устройстве и в аккаунте. | 你的数据（{} 条）保存在本设备和账户中。
Tus datos viven sólo en este dispositivo ({n} registros). Exporta un respaldo de vez en cuando o inicia sesión. | Your data lives only on this device ({} records). Export a backup now and then, or sign in. | Данные хранятся только на этом устройстве ({} записей). Делай копию или войди в аккаунт. | 数据仅保存在本设备（{} 条）。请定期导出备份或登录。
Exportar JSON | Export JSON | Экспорт JSON | 导出 JSON
Importar JSON | Import JSON | Импорт JSON | 导入 JSON
Copiar como texto | Copy as text | Копировать как текст | 复制为文本
Pegar texto | Paste text | Вставить текст | 粘贴文本
Cargar datos de prueba | Load sample data | Загрузить демо-данные | 加载示例数据
Genera ~11 meses de entrenos, hidratación y peso para ver las gráficas. Reemplaza los registros actuales. | Creates ~11 months of workouts, water and weight to see the charts. Replaces current records. | Создаёт ~11 месяцев тренировок, воды и веса для графиков. Заменяет текущие записи. | 生成约 11 个月的训练、喝水和体重数据以查看图表，会替换当前记录。
Borrar registros | Delete records | Удалить записи | 清除记录
Restablecer todo | Reset everything | Сбросить всё | 全部重置
“Borrar registros” mantiene tus ajustes, plan y metas. | “Delete records” keeps your settings, plan and goals. | «Удалить записи» сохраняет настройки, план и цели. | “清除记录”会保留设置、计划和目标。
Ver la bienvenida otra vez | See the welcome again | Показать приветствие снова | 再次查看欢迎页
Este navegador no permite notificaciones | This browser doesn't allow notifications | Браузер не поддерживает уведомления | 此浏览器不支持通知
Notificaciones activadas 🔔 | Notifications on 🔔 | Уведомления включены 🔔 | 通知已开启 🔔
Notificaciones activadas | Notifications on | Уведомления включены | 通知已开启
Notificaciones desactivadas | Notifications off | Уведомления выключены | 通知已关闭
llegan aunque la app esté cerrada | they arrive even if the app is closed | приходят, даже если приложение закрыто | 应用关闭时也会收到
en el navegador solo llegan con la app abierta | in the browser only while the app is open | в браузере — только при открытом приложении | 浏览器中仅在应用打开时收到
Marcar pendiente | Mark as pending | Вернуть в активные | 标为待办
Marcar hecho | Mark as done | Отметить готовым | 标为完成
vencido | overdue | просрочено | 已过期
{n} vencido~ | {} overdue | просрочено: {} | {} 个已过期
Nuevo | New | Новое | 新建
Ej. Examen de Ecuaciones | E.g. Equations exam | Напр. экзамен по уравнениям | 例如：方程考试
Detalles, lo que tienes que llevar, etc. | Details, what to bring, etc. | Детали, что взять с собой и т. д. | 详情、需要带的东西等
Asunto | Subject | Тема | 主题
Hora (opcional) | Time (optional) | Время (необязательно) | 时间（可选）
Sin hora, el aviso llega a las 8:00 a. m. de ese día. | Without a time, the alert arrives at 8:00 a.m. that day. | Без времени уведомление придёт в 8:00. | 不填时间则当天上午 8:00 提醒。
Apunte | Note | Заметка | 备注
{} registrado | {} logged | {}: записано | {}已记录
Añadir | Add | Добавить | 添加
Qué comiste… | What you ate… | Что ел… | 吃了什么…
Hora | Time | Время | 时间
Nota (opcional) | Note (optional) | Заметка (необязательно) | 备注（可选）
La franja se calcula con la hora: desayuno antes de las 12:00, almuerzo hasta las 18:00 y cena después. | The slot depends on the time: breakfast before 12:00, lunch until 18:00, then dinner. | Приём пищи зависит от времени: завтрак до 12:00, обед до 18:00, затем ужин. | 按时间判断：12:00 前为早餐，18:00 前为午餐，之后为晚餐。
Vas al día. No tienes nada pendiente. | You're all caught up. Nothing pending. | Всё сделано. Ничего не ожидает. | 一切就绪，没有待办。
Este navegador no permite notificaciones; instala la APK para recibirlas. | This browser doesn't allow notifications; install the APK to get them. | Браузер не поддерживает уведомления; установи APK. | 此浏览器不支持通知，请安装 APK。
Las notificaciones están bloqueadas en este navegador. | Notifications are blocked in this browser. | Уведомления заблокированы в браузере. | 此浏览器已屏蔽通知。
Activa las notificaciones para recibir los avisos. | Turn on notifications to get alerts. | Включи уведомления, чтобы получать напоминания. | 开启通知以接收提醒。
Activar | Turn on | Включить | 开启
Vencidos | Overdue | Просроченные | 已过期
Marca un recordatorio con ✓ cuando lo completes | Tap ✓ on a reminder when you finish it | Отметь напоминание ✓, когда выполнишь | 完成后点 ✓ 标记
Pendiente ahora | Pending now | Сейчас ожидает | 当前待办
Próximos | Upcoming | Ближайшие | 即将到来
Avisos automáticos | Automatic alerts | Автоматические уведомления | 自动提醒
Te llega una notificación solo si a esa hora todavía falta algo. Si ya lo registraste, el aviso se cancela solo. | You get a notification only if something is still missing at that time. If it's logged, the alert cancels itself. | Уведомление приходит, только если к этому времени что-то не сделано. Если записано — оно отменяется. | 只有到时仍未完成才会通知；已记录则自动取消。
Hechos | Done | Выполненные | 已完成
comida registrada | meal logged | приём пищи записан | 餐已记录
comidas registradas | meals logged | приёма пищи записано | 餐已记录
Añadir {} | Add {} | Добавить: {} | 添加{}
comida | meal | приём пищи | 餐
comidas | meals | приёма пищи | 餐
{n} comida~ | {} meal[/s] | приёмов пищи: {} | {} 餐
Sin comidas registradas este día | No meals logged this day | Нет записей о еде за этот день | 当天没有饮食记录
{} este día | {} this day | {} в этот день | 当天 {}
este día | this day | в этот день | 当天
Añadir con hora exacta | Add with exact time | Добавить с точным временем | 按准确时间添加
La hora decide la franja: antes de las 12:00 es desayuno, hasta las 18:00 almuerzo y después cena. | The time sets the slot: before 12:00 breakfast, until 18:00 lunch, then dinner. | Время определяет приём пищи: до 12:00 завтрак, до 18:00 обед, потом ужин. | 按时间判断：12:00 前早餐，18:00 前午餐，之后晚餐。
Alimentación | Food | Питание | 饮食
¿Seguro? | Are you sure? | Точно? | 确定吗？
Ejercicio | Exercise | Упражнение | 动作
Sugerencias | Suggestions | Подсказки | 建议
Rutina de {} | {} routine | Программа: {} | {}计划
Los ejercicios que haces este día. Al marcar el entreno como | The exercises you do this day. When you mark the workout as | Упражнения этого дня. Когда отметишь тренировку как | 当天的训练动作。将训练标记为
Series | Sets | Подходы | 组数
Reps | Reps | Повторы | 次数
Copiar última sesión | Copy last session | Копировать последнюю | 复制上次训练
Guardar rutina | Save routine | Сохранить программу | 保存计划
Opcional | Optional | Необязательно | 可选
Sensaciones, molestias, récords… | How it felt, aches, records… | Ощущения, боли, рекорды… | 感受、不适、纪录…
Editar sesión de fuerza | Edit strength session | Изменить силовую тренировку | 编辑力量训练
Registrar sesión de fuerza | Log strength session | Записать силовую тренировку | 记录力量训练
Nueva sesión de fuerza | New strength session | Новая силовая тренировка | 新力量训练
Grupo muscular | Muscle group | Группа мышц | 肌群
Ejercicios | Exercises | Упражнения | 动作
Duración (min) | Duration (min) | Длительность (мин) | 时长（分钟）
Copiar última de este grupo | Copy last of this group | Копировать последнюю этой группы | 复制该肌群上次训练
Notas rápidas | Quick notes | Заметки | 备注
Editar toma | Edit drink | Изменить запись | 编辑喝水记录
Cantidad ({}) | Amount ({}) | Количество ({}) | 数量（{}）
Consejo: pésate siempre a la misma hora, por ejemplo en la mañana. | Tip: always weigh yourself at the same time, for example in the morning. | Совет: взвешивайся в одно и то же время, например утром. | 建议：每次在同一时间称重，例如早晨。
Tu altura | Your height | Твой рост | 你的身高
Altura en centímetros | Height in centimeters | Рост в сантиметрах | 身高（厘米）
También puedes escribirla en metros (ej. 1.75). Se usa para calcular tu IMC. | You can also enter meters (e.g. 1.75). Used for your BMI. | Можно и в метрах (напр. 1.75). Нужно для ИМТ. | 也可以用米（如 1.75），用于计算 BMI。
Historial de peso | Weight history | История веса | 体重历史
Respaldo descargado | Backup downloaded | Копия скачана | 备份已下载
Respaldo guardado | Backup saved | Копия сохранена | 备份已保存
No se guardó el respaldo | Backup wasn't saved | Копия не сохранена | 备份未保存
Respaldo como texto | Backup as text | Копия в виде текста | 文本备份
Copia este texto y guárdalo en una nota o envíatelo por correo. | Copy this text and keep it in a note or email it to yourself. | Скопируй текст и сохрани в заметке или отправь себе на почту. | 复制此文本，保存到笔记或发到自己的邮箱。
Copiar | Copy | Копировать | 复制
El archivo no es un JSON válido | The file isn't valid JSON | Файл не является корректным JSON | 文件不是有效的 JSON
El JSON no parece un respaldo de Kaizen | That JSON doesn't look like a Kaizen backup | Это не похоже на копию Kaizen | 该 JSON 不像 Kaizen 备份
Se reemplazarán tus datos actuales por el respaldo ({n} registros). | Your current data will be replaced by the backup ({} records). | Текущие данные будут заменены копией ({} записей). | 当前数据将被备份替换（{} 条）。
Importar | Import | Импорт | 导入
Respaldo importado | Backup imported | Копия импортирована | 备份已导入
Buena energía | Good energy | Много энергии | 精力充沛
Récord personal | Personal record | Личный рекорд | 个人纪录
Algo cansado | A bit tired | Немного устал | 有点累
Molestia leve en hombro | Slight shoulder discomfort | Лёгкий дискомфорт в плече | 肩部轻微不适
sin conexión | offline | нет сети | 无网络
Correo no válido | Invalid email | Неверная почта | 邮箱无效
Correo o contraseña incorrectos | Wrong email or password | Неверная почта или пароль | 邮箱或密码错误
Ese correo ya tiene cuenta: usa "Entrar" | That email already has an account: use "Sign in" | Аккаунт уже есть: нажми «Войти» | 该邮箱已有账户，请点“登录”
La contraseña debe tener al menos 6 caracteres | The password needs at least 6 characters | Пароль — минимум 6 символов | 密码至少 6 个字符
Sin conexión a internet | No internet connection | Нет интернета | 没有网络连接
Ventana cerrada antes de terminar | Window closed before finishing | Окно закрыто раньше времени | 窗口提前关闭
Demasiados intentos, espera un momento | Too many attempts, wait a moment | Слишком много попыток, подожди | 尝试过多，请稍候
Ese método de acceso no está habilitado en Firebase | That sign-in method isn't enabled in Firebase | Этот способ входа не включён в Firebase | Firebase 未启用该登录方式
Firebase rechazó el acceso: revisa las reglas de Firestore | Firebase denied access: check the Firestore rules | Firebase отклонил доступ: проверь правила Firestore | Firebase 拒绝访问：请检查 Firestore 规则
Esta página no está autorizada en Firebase (Authentication → Configuración → Dominios autorizados) | This page isn't authorized in Firebase (Authentication → Settings → Authorized domains) | Страница не авторизована в Firebase (Authentication → Settings → Authorized domains) | 此页面未在 Firebase 授权（Authentication → Settings → Authorized domains）
Desde un archivo abierto en el navegador no se puede usar Google. Usa la APK o la página web publicada. | Google can't be used from a local file. Use the APK or the published page. | Google не работает из локального файла. Используй APK или сайт. | 本地文件无法使用 Google 登录，请用 APK 或已发布的网页。
Sin conexión con la nube | No cloud connection | Нет связи с облаком | 未连接云端
Conectando con la nube… | Connecting to the cloud… | Подключение к облаку… | 正在连接云端…
No se pudo conectar con la nube ({}). Se reintentará al volver a abrir la app. | Couldn't reach the cloud ({}). It will retry when you reopen the app. | Нет связи с облаком ({}). Повторим при следующем запуске. | 无法连接云端（{}），重新打开应用时会重试。
Sincronizando… | Syncing… | Синхронизация… | 正在同步…
Error al sincronizar: {} | Sync error: {} | Ошибка синхронизации: {} | 同步出错：{}
Datos descargados de tu cuenta | Data downloaded from your account | Данные загружены из аккаунта | 已从账户下载数据
Los datos de la nube están dañados | The cloud data is damaged | Данные в облаке повреждены | 云端数据已损坏
Tus datos superan el límite de 1 MB de la nube. Exporta un respaldo. | Your data exceeds the 1 MB cloud limit. Export a backup. | Данные превышают лимит облака 1 МБ. Экспортируй копию. | 数据超过云端 1 MB 限制，请导出备份。
No se pudo subir: {} | Couldn't upload: {} | Не удалось загрузить: {} | 上传失败：{}
¿Qué datos quieres usar? | Which data do you want to use? | Какие данные использовать? | 要使用哪些数据？
Tu cuenta ya tiene datos en la nube ( | Your account already has cloud data ( | В аккаунте уже есть данные ( | 你的账户已有云端数据（
{n} registros | {} records | записей: {} | {} 条记录
Usar los de la nube | Use the cloud data | Взять из облака | 使用云端数据
Subir los de este dispositivo | Upload this device's data | Загрузить с устройства | 上传本设备数据
Los que no elijas se reemplazan. Si dudas, cierra esto y exporta un respaldo primero. | The ones you don't choose get replaced. If unsure, close this and export a backup first. | Невыбранные данные будут заменены. Если сомневаешься, закрой и сделай копию. | 未选择的数据会被替换。不确定时请先关闭并导出备份。
Aún no hay conexión con la nube | No cloud connection yet | Облако пока не подключено | 尚未连接云端
Falta googleWebClientId en la configuración | googleWebClientId is missing in the settings | В настройках нет googleWebClientId | 配置中缺少 googleWebClientId
Abriendo Google… | Opening Google… | Открываем Google… | 正在打开 Google…
Inicio de sesión cancelado | Sign-in canceled | Вход отменён | 登录已取消
Sesión iniciada con Google | Signed in with Google | Вход через Google выполнен | 已用 Google 登录
Crear cuenta | Create account | Создать аккаунт | 创建账户
Entrar con correo | Sign in with email | Войти по почте | 邮箱登录
Ej. Arakyel | E.g. Arakyel | Напр. Arakyel | 例如 Arakyel
Tu nombre | Your name | Твоё имя | 你的名字
Mínimo 6 caracteres | At least 6 characters | Минимум 6 символов | 至少 6 个字符
Entrar | Sign in | Войти | 登录
¿Ya tienes cuenta? | Already have an account? | Уже есть аккаунт? | 已有账户？
¿Olvidaste tu contraseña? | Forgot your password? | Забыл пароль? | 忘记密码？
Correo | Email | Почта | 邮箱
Contraseña | Password | Пароль | 密码
Conectar Firebase | Connect Firebase | Подключить Firebase | 连接 Firebase
Pega el bloque | Paste the block | Вставь блок | 粘贴
que te da Firebase (Configuración del proyecto → Tus apps → Web). Sólo afecta a este dispositivo; para todos, ponlo en el archivo (ver LEEME). | from Firebase (Project settings → Your apps → Web). It only affects this device; for all, put it in the file (see LEEME). | из Firebase (Project settings → Your apps → Web). Только для этого устройства; для всех — впиши в файл (см. LEEME). | 代码块（Firebase 项目设置 → 你的应用 → Web）。仅对本设备有效；要全局生效请写入文件（见 LEEME）。
ID de cliente web de Google (para “Continuar con Google” en la APK) | Google web client ID (for “Continue with Google” in the APK) | Google web client ID (для входа через Google в APK) | Google 网页客户端 ID（用于 APK 中的 Google 登录）
Guardar y conectar | Save and connect | Сохранить и подключить | 保存并连接
Para iniciar sesión con Google y tener tus datos en el teléfono y la computadora, conecta tu proyecto de Firebase (pasos en LEEME.md). | To sign in with Google and have your data on phone and computer, connect your Firebase project (steps in LEEME.md). | Чтобы войти через Google и иметь данные на телефоне и компьютере, подключи проект Firebase (см. LEEME.md). | 要用 Google 登录并在手机和电脑间同步数据，请连接 Firebase 项目（步骤见 LEEME.md）。
Conectando… | Connecting… | Подключение… | 连接中…
Reintentar | Retry | Повторить | 重试
Crea tu usuario para guardar tus datos en la nube y usarlos en varios dispositivos. | Create your user to keep your data in the cloud and use it on several devices. | Создай пользователя, чтобы хранить данные в облаке и на разных устройствах. | 创建用户，将数据保存到云端并在多台设备使用。
Continuar con Google | Continue with Google | Продолжить с Google | 使用 Google 继续
Mi cuenta | My account | Мой аккаунт | 我的账户
Sincronizado | Synced | Синхронизировано | 已同步
Sincronización activa | Sync is on | Синхронизация включена | 同步已开启
Sincronizar ahora | Sync now | Синхронизировать | 立即同步
Cerrar sesión | Sign out | Выйти | 退出登录
Quitar configuración | Remove configuration | Убрать настройку | 移除配置
¿Cómo te llamas? | What's your name? | Как тебя зовут? | 你叫什么名字？
Usuario | User | Пользователь | 用户
Cuenta en la nube | Cloud account | Облачный аккаунт | 云端账户
Bienvenido a Kaizen | Welcome to Kaizen | Добро пожаловать в Kaizen | 欢迎使用 Kaizen
Hola, {} | Hi, {} | Привет, {} | 你好，{}
Omitir | Skip | Пропустить | 跳过
Empezar | Start | Начать | 开始
: pequeños avances, todos los días. Aquí registras tus entrenos, tu agua y tu progreso. | : small steps, every day. Here you log your workouts, your water and your progress. | : маленькие шаги каждый день. Здесь ты записываешь тренировки, воду и прогресс. | ：每天进步一点点。在这里记录训练、喝水和进度。
Así te saludará la app. | That's how the app will greet you. | Так приложение будет к тебе обращаться. | 应用会这样称呼你。
Tu cuerpo | Your body | Твоё тело | 你的身体
Para seguir tu peso y calcular tu IMC. Puedes cambiarlo después. | To track your weight and BMI. You can change it later. | Чтобы следить за весом и ИМТ. Можно изменить позже. | 用于跟踪体重和 BMI，之后可以修改。
Altura (cm) | Height (cm) | Рост (см) | 身高（厘米）
Tus metas | Your goals | Твои цели | 你的目标
Agua al día y entrenos por semana. | Daily water and weekly workouts. | Вода в день и тренировки в неделю. | 每日喝水量和每周训练次数。
Agua diaria | Daily water | Вода в день | 每日喝水
Entrenos por semana | Workouts per week | Тренировок в неделю | 每周训练
Guarda tus datos en tu cuenta y úsalos en el teléfono y la computadora. | Keep your data in your account and use it on phone and computer. | Храни данные в аккаунте и используй на телефоне и компьютере. | 将数据保存到账户，在手机和电脑上使用。
Tus datos se guardan en este dispositivo. Cuando conectes Firebase podrás iniciar sesión con Google desde Ajustes. | Your data is saved on this device. Once Firebase is connected you can sign in with Google from Settings. | Данные хранятся на устройстве. После подключения Firebase можно войти через Google в Настройках. | 数据保存在本设备。连接 Firebase 后可在设置中用 Google 登录。
Crear cuenta con correo | Create account with email | Создать аккаунт по почте | 用邮箱创建账户
Seguir sin cuenta | Continue without account | Продолжить без аккаунта | 不登录继续
Entrar a Kaizen | Enter Kaizen | Войти в Kaizen | 进入 Kaizen
Atrás | Back | Назад | 返回
¡Listo, {}! A mejorar cada día | All set, {}! Better every day | Готово, {}! Лучше с каждым днём | 准备好了，{}！每天进步
¡Listo! A mejorar cada día | All set! Better every day | Готово! Лучше с каждым днём | 准备好了！每天进步
Rojo | Red | Красный | 红色
Carmesí | Crimson | Малиновый | 深红
Sakura | Sakura | Сакура | 樱花
Naranja | Orange | Оранжевый | 橙色
Dorado | Gold | Золотой | 金色
Verde | Green | Зелёный | 绿色
Jade | Jade | Нефрит | 翡翠
Turquesa | Turquoise | Бирюзовый | 青绿
Azul | Blue | Синий | 蓝色
Índigo | Indigo | Индиго | 靛蓝
Violeta | Violet | Фиолетовый | 紫色
Plata | Silver | Серебряный | 银色
{n} ejercicio~ de tu rutina | {} exercise[/s] from your routine | {} упр. из программы | 计划中的 {} 个动作
Marca retirada | Mark removed | Отметка снята | 已取消标记
{}: hecho | {}: done | {}: готово | {}：完成
faltan {} | {} left | осталось {} | 还差 {}
{} · faltan {} | {} · {} left | {} · осталось {} | {} · 还差 {}
Aún no hay sesiones de este grupo | No sessions of this group yet | Пока нет тренировок этой группы | 该肌群还没有训练
No hay sesiones previas de este grupo | No previous sessions of this group | Нет прошлых тренировок этой группы | 该肌群没有以往训练
Copiado del {} | Copied from {} | Скопировано: {} | 已复制自 {}
Rutina de {}: {} | {} routine: {} | Программа «{}»: {} | {}计划：{}
Rutina de {} vacía | {} routine is empty | Программа «{}» пуста | {}计划为空
Escribe una cantidad | Enter an amount | Введи количество | 请输入数量
Máximo 5,000 ml por toma | 5,000 ml max per drink | Не более 5 000 мл за раз | 每次最多 5,000 毫升
Mostrando litros | Showing liters | Показаны литры | 以升显示
Mostrando mililitros | Showing milliliters | Показаны миллилитры | 以毫升显示
La cantidad debe ser mayor que 0 | The amount must be greater than 0 | Количество должно быть больше 0 | 数量必须大于 0
Toma actualizada | Drink updated | Запись обновлена | 记录已更新
Eliminar la toma de {} ({}). | Delete the {} drink ({}). | Удалить запись {} ({}). | 删除 {} 的记录（{}）。
Toma eliminada | Drink deleted | Запись удалена | 记录已删除
Eliminar la sesión de {} del {}. | Delete the {} session on {}. | Удалить тренировку «{}» ({}). | 删除 {1} 的{0}训练。
Sesión eliminada | Session deleted | Тренировка удалена | 训练已删除
Elige una fecha válida | Pick a valid date | Выбери корректную дату | 请选择有效日期
Elige un grupo muscular | Pick a muscle group | Выбери группу мышц | 请选择肌群
Sesión actualizada | Session updated | Тренировка обновлена | 训练已更新
Sesión guardada 💪 | Session saved 💪 | Тренировка сохранена 💪 | 训练已保存 💪
Sesión guardada | Session saved | Тренировка сохранена | 训练已保存
Debe quedar al menos un grupo | At least one group must remain | Должна остаться хотя бы одна группа | 至少保留一个分组
Eliminar el grupo “{}”. | Delete the group “{}”. | Удалить группу «{}». | 删除分组“{}”。
Eliminar el grupo “{}”. Sus {n} sesión(es) se conservan como “Otros”. | Delete the group “{}”. Its {} session[/s] stay as “Others”. | Удалить группу «{}». Её тренировки ({}) останутся в «Других». | 删除分组“{}”，其 {} 次训练保留为“其他”。
Escribe un peso válido | Enter a valid weight | Введи корректный вес | 请输入有效体重
Peso guardado: {} | Weight saved: {} | Вес сохранён: {} | 体重已保存：{}
Eliminar el registro de {} del {}. | Delete the {} record on {}. | Удалить запись {} ({}). | 删除 {1} 的 {0} 记录。
Registro eliminado | Record deleted | Запись удалена | 记录已删除
Escribe una altura válida en cm | Enter a valid height in cm | Введи корректный рост в см | 请输入有效身高（厘米）
Altura guardada: {} | Height saved: {} | Рост сохранён: {} | 身高已保存：{}
Nombre borrado | Name cleared | Имя удалено | 名称已清除
ID de cliente guardado | Client ID saved | Client ID сохранён | 客户端 ID 已保存
Falta apiKey, authDomain o projectId | apiKey, authDomain or projectId is missing | Не хватает apiKey, authDomain или projectId | 缺少 apiKey、authDomain 或 projectId
Configuración guardada. Reinicia la app para aplicarla. | Configuration saved. Restart the app to apply it. | Настройка сохранена. Перезапусти приложение. | 配置已保存，重启应用后生效。
Quitar la configuración de Firebase de este dispositivo. | Remove the Firebase configuration from this device. | Убрать настройку Firebase с устройства. | 从本设备移除 Firebase 配置。
Escribe correo y contraseña | Enter email and password | Введи почту и пароль | 请输入邮箱和密码
¡Cuenta creada! | Account created! | Аккаунт создан! | 账户已创建！
Escribe tu correo arriba | Enter your email above | Введи почту выше | 请在上方输入邮箱
Te enviamos un correo para cambiarla | We sent you an email to change it | Мы отправили письмо для смены пароля | 已发送重置邮件
Cerrar sesión. Tus datos se quedan en este dispositivo. | Sign out. Your data stays on this device. | Выйти. Данные останутся на устройстве. | 退出登录，数据仍保留在本设备。
Sesión cerrada | Signed out | Выход выполнен | 已退出登录
Datos subidos a tu cuenta | Data uploaded to your account | Данные загружены в аккаунт | 数据已上传到账户
Escribe tu nombre o un apodo | Enter your name or a nickname | Введи имя или ник | 请输入名字或昵称
Eliminar esta sesión de cardio. | Delete this cardio session. | Удалить эту кардио-тренировку. | 删除这次有氧训练。
Indica al menos el tiempo o la distancia | Enter at least the time or the distance | Укажи хотя бы время или дистанцию | 请至少填写时间或距离
Borrar | Delete | Удалить | 删除
Eliminar esta comida del registro. | Delete this meal from the log. | Удалить этот приём пищи. | 删除这条饮食记录。
Comida eliminada | Meal deleted | Приём пищи удалён | 饮食记录已删除
Indica la hora | Enter the time | Укажи время | 请填写时间
Escribe el asunto | Enter the subject | Введи тему | 请输入主题
Elige la fecha | Pick the date | Выбери дату | 请选择日期
Te avisaré {} | I'll remind you {} | Напомню {} | 将提醒你：{}
Guardado (la fecha ya pasó) | Saved (the date has passed) | Сохранено (дата уже прошла) | 已保存（日期已过）
Para recibir el aviso en tu celular, activa las notificaciones. | To get the alert on your phone, turn on notifications. | Чтобы получить напоминание, включи уведомления. | 要在手机上收到提醒，请开启通知。
¡Hecho! ✓ | Done! ✓ | Готово! ✓ | 完成！✓
Marcado como pendiente | Marked as pending | Снова в активных | 已标为待办
Eliminar el recordatorio “{}”. | Delete the reminder “{}”. | Удалить напоминание «{}». | 删除提醒“{}”。
Recordatorio eliminado | Reminder deleted | Напоминание удалено | 提醒已删除
La meta debe estar entre 250 ml y 10 L | The goal must be between 250 ml and 10 L | Цель должна быть от 250 мл до 10 л | 目标须在 250 毫升到 10 升之间
Meta actualizada: {} | Goal updated: {} | Цель обновлена: {} | 目标已更新：{}
Debe quedar al menos un botón | At least one button must remain | Должна остаться хотя бы одна кнопка | 至少保留一个按钮
Escribe al menos una cantidad | Enter at least one amount | Введи хотя бы одно количество | 请至少输入一个数量
Botones actualizados | Buttons updated | Кнопки обновлены | 按钮已更新
activados | on | вкл. | 已开启
desactivados | off | выкл. | 已关闭
Avisos de {} activados | {} alerts on | Уведомления «{}» включены | {}提醒已开启
Avisos de {} desactivados | {} alerts off | Уведомления «{}» выключены | {}提醒已关闭
Copiado | Copied | Скопировано | 已复制
Copiado al portapapeles | Copied to clipboard | Скопировано в буфер | 已复制到剪贴板
Selecciona y copia manualmente | Select and copy manually | Выдели и скопируй вручную | 请手动选择并复制
Importar desde texto | Import from text | Импорт из текста | 从文本导入
Pega aquí el contenido de tu respaldo. | Paste your backup here. | Вставь сюда содержимое копии. | 在此粘贴备份内容。
Se reemplazarán tus registros actuales por datos de prueba (tus ajustes se conservan). | Your current records will be replaced by sample data (settings are kept). | Текущие записи заменятся демо-данными (настройки сохранятся). | 当前记录将被示例数据替换（保留设置）。
Cargar | Load | Загрузить | 加载
Datos de prueba cargados | Sample data loaded | Демо-данные загружены | 示例数据已加载
Se borrarán todos tus registros: entrenos, cardio, agua, comidas, peso, sueño, meditación, estudio y recordatorios. Tus ajustes se conservan. | All your records will be deleted: workouts, cardio, water, meals, weight, sleep, meditation, study and reminders. Settings are kept. | Будут удалены все записи: тренировки, кардио, вода, еда, вес, сон, медитация, учёба и напоминания. Настройки сохранятся. | 将删除所有记录：训练、有氧、喝水、饮食、体重、睡眠、冥想、学习和提醒。保留设置。
Registros borrados | Records deleted | Записи удалены | 记录已清除
Se borrarán todos los registros y ajustes (meta, plan, grupos, botones). | All records and settings will be deleted (goal, plan, groups, buttons). | Будут удалены все записи и настройки (цель, план, группы, кнопки). | 将删除所有记录和设置（目标、计划、分组、按钮）。
Restablecer | Reset | Сбросить | 重置
App restablecida | App reset | Приложение сброшено | 应用已重置
No se pudo leer el archivo | Couldn't read the file | Не удалось прочитать файл | 无法读取文件
Sin nombre | No name | Без названия | 未命名
Día de inicio | Start day | День начала | 起始日
Progreso, racha, calendario y widgets cuentan desde este día. Lo anterior no se borra, solo deja de mostrarse. | Progress, streak, calendar and widgets count from this day. Earlier data isn't deleted, just hidden. | Прогресс, серия, календарь и виджеты считаются с этого дня. Прошлое не удаляется, а просто скрыто. | 进度、连续天数、日历和小组件都从这天开始计算。之前的数据不会删除，只是不显示。
Empezar desde hoy | Start from today | Начать с сегодня | 从今天开始
O elige otro día | Or pick another day | Или выбери другой день | 或选择其他日期
Usar mi primer registro | Use my first record | Взять первую запись | 使用第一条记录
Día de inicio guardado | Start day saved | День начала сохранён | 起始日已保存
meta {} | goal {} | цель {} | 目标 {}
{} / meta {} | {} / goal {} | {} / цель {} | {} / 目标 {}
{}: {} / meta {} | {}: {} / goal {} | {}: {} / цель {} | {}: {} / 目标 {}
{}: {n} comida~ | {}: {} meal[/s] | {}: приёмов пищи {} | {}: {} 餐
{}: {n} min | {}: {} min | {}: {} мин | {}: {} 分钟
{n} L de {n} L | {} L of {} L | {} л из {} л | {} / {} 升
{n} ml de {n} ml | {} ml of {} ml | {} мл из {} мл | {} / {} 毫升
{n} tomas | {} drink[/s] | записей: {} | {} 次
{} {n}×{n} @{} | {} {}×{} @{} | {} {}×{} @{} | {} {}×{} @{}
corriendo | running | бег | 跑步
cumpliendo el plan | following the plan | по плану | 按计划完成
sin rutina | no routine | без программы | 无计划
sesion | session | тренировка | 次
Registrar cardio | Log cardio | Записать кардио | 记录有氧
Editar cardio | Edit cardio | Изменить кардио | 编辑有氧
Registrar peso corporal | Log body weight | Записать вес тела | 记录体重
Editar peso corporal | Edit body weight | Изменить вес тела | 编辑体重
(kaizen) significa | (kaizen) means | (кайдзен) означает | （kaizen）意为
mejora continua | continuous improvement | непрерывное улучшение | 持续改进
se guardan solos. | they save themselves. | они сохранятся сами. | 时会自动保存。
Agua: | Water: | Вода: | 喝水：
Estatura | Height | Рост | 身高
Estatura (cm) | Height (cm) | Рост (см) | 身高（厘米）
Grasa | Body fat | Жир | 体脂
Grasa corporal | Body fat | Процент жира | 体脂率
Grasa corporal (%) | Body fat (%) | Жир (%) | 体脂率（%）
{n}% grasa | {}% fat | {}% жира | 体脂 {}%
IMC {n} | BMI {} | ИМТ {} | BMI {}
sin registro | no record | нет записи | 无记录
Actualizar medidas | Update measurements | Обновить данные | 更新数据
Añadir mis medidas | Add my measurements | Добавить мои данные | 添加我的数据
Mis medidas | My measurements | Мои данные | 我的数据
Editar medidas | Edit measurements | Изменить данные | 编辑数据
Historial de medidas | Measurement history | История данных | 数据历史
Medidas guardadas | Measurements saved | Данные сохранены | 数据已保存
La grasa debe estar entre 2 y 70 % | Body fat must be between 2 and 70 % | Жир должен быть от 2 до 70 % | 体脂率须在 2 到 70 % 之间
Racha {n} | Streak {} | Серия {} | 连续 {}
Entreno | Workout | Тренировка | 训练
Comida | Food | Еда | 饮食
Registro | Log | Записи | 记录
Otra cantidad | Other amount | Другое количество | 其他数量
Cambiar meta | Change goal | Изменить цель | 更改目标
de {n} L | of {} L | из {} л | / {} 升
de {n} ml | of {} ml | из {} мл | / {} 毫升
Sin sesiones todavía | No sessions yet | Пока нет тренировок | 还没有训练
Todo al día | All caught up | Всё сделано | 一切就绪
Plan de entreno | Training plan | План тренировок | 训练计划
`;
var exact=new Map(),pats=[];
DATA.trim().split('\n').forEach(function(l){
  var a=l.split(' | ');if(a.length!==4){console.warn('lang',l);return}
  var es=a[0].trim(),to=a[COL].trim();
  if(!/\{n?\}|[a-z]~/.test(es)){exact.set(es,to);return}
  var re=es.replace(/[.*+?^$()|[\]\\]/g,'\\$&').replace(/~/g,'(?:s|es)?').replace(/\{n\}/g,'([\\d.,]+)').replace(/\{\}/g,'(.+?)');
  pats.push([new RegExp('^'+re+'$'),to,es.replace(/\{n?\}/g,'').length]);
});
pats.sort(function(a,b){return b[2]-a[2]});   // lo más específico primero
function plural(n,f){
  if(f.length===2)return n===1?f[0]:f[1];
  var a=n%10,b=n%100;return a===1&&b!==11?f[0]:a>1&&a<5&&(b<12||b>14)?f[1]:f[2];
}
function fill(to,args){
  var i=0,num=args.map(function(x){return parseFloat(String(x).replace(/,/g,''))}).filter(function(x){return !isNaN(x)})[0];
  return to.replace(/\{(\d?)\}/g,function(_,k){return args[k===''?i++:+k]}).replace(/\[([^\]]*\/[^\]]*)\]/g,function(_,f){return plural(num,f.split('/'))});
}
var cache=new Map();
function core(s){
  if(exact.has(s))return exact.get(s);
  var c=s.charAt(0).toUpperCase()+s.slice(1);
  if(c!==s&&exact.has(c)){var r=exact.get(c);return L==='ru'||L==='en'?r.charAt(0).toLowerCase()+r.slice(1):r}
  for(var i=0;i<pats.length;i++){var m=pats[i][0].exec(s);if(m)return fill(pats[i][1],m.slice(1).map(tr))}
  if(s.indexOf(' · ')>0)return s.split(' · ').map(tr).join(' · ');
  if(s.slice(0,2)==='· ')return '· '+tr(s.slice(2));
  if(s.slice(-2)===' ·')return tr(s.slice(0,-2))+' ·';
  return s;
}
function tr(s){
  s=String(s);if(!/[a-zá-úñL]/i.test(s))return s;
  if(cache.has(s))return cache.get(s);
  var m=/^(\s*)([\s\S]*?)(\s*)$/.exec(s),r=m[1]+core(m[2].replace(/\s+/g,' '))+m[3];
  if(cache.size>3000)cache.clear();
  cache.set(s,r);return r;
}
var ATTR=['placeholder','aria-label'];
function text(n){var p=n.parentNode;if(p&&/^(SCRIPT|STYLE|TEXTAREA)$/.test(p.nodeName))return;var v=n.nodeValue,r=tr(v);if(r!==v)n.nodeValue=r}
function attrs(e){ATTR.forEach(function(a){var v=e.getAttribute(a);if(v){var r=tr(v);if(r!==v)e.setAttribute(a,r)}})}
function walk(n){
  if(n.nodeType===3)return text(n);
  if(n.nodeType!==1)return;
  attrs(n);n.querySelectorAll('[placeholder],[aria-label]').forEach(attrs);
  for(var w=document.createTreeWalker(n,4),t;(t=w.nextNode());)text(t);
}
new MutationObserver(function(ms){ms.forEach(function(m){
  if(m.type==='childList')m.addedNodes.forEach(walk);else if(m.type==='characterData')text(m.target);else attrs(m.target);
})}).observe(document.body,{childList:true,subtree:true,characterData:true,attributes:true,attributeFilter:ATTR});
var LOC={en:'en-US',ru:'ru-RU',zh:'zh-CN'}[L],f=function(o){var x=new Intl.DateTimeFormat(LOC,o);return function(d){return x.format(d)}};
var long=f({weekday:'long',day:'numeric',month:'long'}),short=f({weekday:'short',day:'numeric',month:'short'}),dm=f({day:'numeric',month:'short'}),my=f({month:'long',year:'numeric'}),wd=f({weekday:'short'}),mo=f({month:'long'}),ms=f({month:'short'});
document.documentElement.lang=LOC;
var up=function(s){return s.charAt(0).toUpperCase()+s.slice(1)};
window.KZL={tr:tr,long:long,short:short,
  days:[5,6,7,8,9,10,11].map(function(n){return up(wd(new Date(2026,0,n)))}),
  months:Array.from({length:12},function(_,i){return up(mo(new Date(2026,i,1)))}),
  msh:Array.from({length:12},function(_,i){return up(ms(new Date(2026,i,1))).replace('.','')}),
  range:function(m,s,e){return m==='day'?up(long(s))+' '+s.getFullYear():m==='week'?dm(s)+' – '+dm(e)+' '+e.getFullYear():m==='month'?up(my(s)):String(s.getFullYear())}};
walk(document.body);
})();
