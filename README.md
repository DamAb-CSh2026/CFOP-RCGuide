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

## Скриншоты

| Главное меню | Cross | F2L |
| :---: | :---: | :---: |
| ![Главное меню](screenshots/main.png) | ![Cross](screenshots/cross.png) | ![F2L](screenshots/f2l.png) |

| OLL | PLL | Notation |
| :---: | :---: | :---: |
| ![OLL](screenshots/oll.png) | ![PLL](screenshots/pll.png) | ![Notation](screenshots/notation.png) |

| О программе | Таймер |
| :---: | :---: |
| ![О программе](screenshots/about.png) | ![Таймер](screenshots/timer.png) |
