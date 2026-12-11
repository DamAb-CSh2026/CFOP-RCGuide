**CFOP Guide**

CFOP Guide - Android-приложение для изучения и тренировки метода сборки кубика Рубика CFOP (Cross, F2L, OLL, PLL). Приложение содержит справочник формул с изображениями и встроенный таймер для замера времени сборки со случайной генерацией скрамбла.

**Возможности**

Приложение включает полный справочник по всем этапам метода CFOP: 57 случаев OLL, 21 случай PLL (в порядке Aa, Ab, E, F, Ga, Gb, Gc, Gd, H, Ja, Jb, Na, Nb, Ra, Rb, T, Ua, Ub, V, Y, Z) и 41 случай F2L. Дополнительно предусмотрены разделы Cross с советами по сборке креста и Notation с шпаргалкой обозначений движений.

Встроенный таймер генерирует случайный скрамбл из 20 ходов, позволяет замерять время с точностью до сотых долей секунды, сохраняет лучшее время и среднее из пяти попыток (ao5), а также ведёт историю последних пяти результатов.

Интерфейс построен на Jetpack Compose с использованием Material 3 и автоматически подстраивается под системную тему (светлую или тёмную).

**Технологии**

Язык: Kotlin

UI: Jetpack Compose (Material 3)

Архитектура: Single Activity, Navigation Compose

Хранение данных: SharedPreferences (таймер), встроенные списки (справочник)

Сборка: Gradle (Kotlin DSL)

Min SDK: API 24 (Android 7.0)

Target SDK: API 34 (Android 14)

<img width="320" height="650" alt="Главное меню" src="https://github.com/user-attachments/assets/8edc028d-9731-47a5-a89e-6cee8bb06fc1" />
<img width="320" height="652" alt="Вкладка F2L" src="https://github.com/user-attachments/assets/26ef4182-f8e3-4d61-bb41-8eb44ac25826" />
<img width="320" height="647" alt="Таймер" src="https://github.com/user-attachments/assets/c947664a-9f93-4983-b2d5-cc22d8b7db90" />


