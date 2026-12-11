package com.guide.cfopguide.data

import androidx.annotation.DrawableRes
import com.guide.cfopguide.R

data class CfopCase(
    val id: String,
    val stage: String,
    val name: String,
    @DrawableRes val imageResId: Int,
    val algorithm: String
)

object CfopData {
    val f2lCases = listOf(
        CfopCase("F2L_1", "F2L", "Угол над слотом, белая на вас, ребро справа (пара)", R.drawable.f2l_1, "U (R U' R')"),
        CfopCase("F2L_2", "F2L", "Угол над слотом, белая вправо, ребро спереди (пара)", R.drawable.f2l_2, "U' (F' U F)"),
        CfopCase("F2L_3", "F2L", "Угол над слотом, белая на вас, ребро слева (цвет правого центра)", R.drawable.f2l_3, "F' U' F"),
        CfopCase("F2L_4", "F2L", "Угол над слотом, белая вправо, ребро сзади (цвет переднего центра)", R.drawable.f2l_4, "R U R'"),
        CfopCase("F2L_5", "F2L", "Угол над слотом, белая на вас, ребро сзади (тот же цвет, что у угла)", R.drawable.f2l_5, "U' (R U R') U2 (R U' R')"),
        CfopCase("F2L_6", "F2L", "Угол над слотом, белая вправо, ребро слева (тот же цвет, что у угла)", R.drawable.f2l_6, "U' r U' R' U R U r'"),
        CfopCase("F2L_7", "F2L", "Угол над слотом, белая на вас, ребро слева (тот же цвет, что у угла)", R.drawable.f2l_7, "U' (R U2 R') U2 (R U' R')"),
        CfopCase("F2L_8", "F2L", "Угол над слотом, белая вправо, ребро сзади (тот же цвет, что у угла)", R.drawable.f2l_8, "r' U2 R2 U R2 U r"),
        CfopCase("F2L_9", "F2L", "Угол над слотом, белая на вас, ребро сзади (цвета сверху разные)", R.drawable.f2l_9, "U' (R U' R') U (F' U' F)"),
        CfopCase("F2L_10", "F2L", "Угол над слотом, белая вправо, ребро слева (цвета сверху разные)", R.drawable.f2l_10, "U' (R U R') U (R U R')"),
        CfopCase("F2L_11", "F2L", "Угол над слотом, белая на вас, ребро справа рядом (цвета сверху разные)", R.drawable.f2l_11, "y' R U2 R2 U' R2 U' R'"),
        CfopCase("F2L_12", "F2L", "Угол над слотом, белая вправо, ребро спереди рядом (цвета сверху разные)", R.drawable.f2l_12, "(R U' R' U) (R U' R') U2 (R U' R')"),
        CfopCase("F2L_13", "F2L", "Угол над слотом, белая на вас, ребро спереди рядом (цвета сверху разные)", R.drawable.f2l_13, "y' U (R' U R) U' (R' U' R)"),
        CfopCase("F2L_14", "F2L", "Угол над слотом, белая вправо, ребро справа рядом (цвета сверху разные)", R.drawable.f2l_14, "U' (R U' R') U (R U R')"),
        CfopCase("F2L_15", "F2L", "Угол над слотом, белая на вас, ребро спереди (тот же цвет, что у угла)", R.drawable.f2l_15, "(R U R') U2 (R U' R' U) (R U' R')"),
        CfopCase("F2L_16", "F2L", "Угол над слотом, белая вправо, ребро справа (тот же цвет, что у угла)", R.drawable.f2l_16, "(R U' R') U2 (F' U' F)"),
        CfopCase("F2L_17", "F2L", "Угол над слотом белой вверх, ребро справа (цвет переднего центра)", R.drawable.f2l_17, "(R U2 R') U' (R U R')"),
        CfopCase("F2L_18", "F2L", "Угол над слотом белой вверх, ребро спереди (цвет правого центра)", R.drawable.f2l_18, "y' (R' U2 R) U (R' U' R)"),
        CfopCase("F2L_19", "F2L", "Угол спереди слева белой вверх, ребро справа (цвет переднего центра)", R.drawable.f2l_19, "(R U2 R') U (R U' R')"),
        CfopCase("F2L_20", "F2L", "Угол сзади справа белой вверх, ребро спереди (цвет правого центра)", R.drawable.f2l_20, "y' (R' U2 R) U' (R' U R)"),
        CfopCase("F2L_21", "F2L", "Угол сзади слева белой вверх, ребро справа (цвет переднего центра)", R.drawable.f2l_21, "(R U R') U (R U' R')"),
        CfopCase("F2L_22", "F2L", "Угол над слотом белой вверх, ребро сзади (цвет правого центра)", R.drawable.f2l_22, "r U' r' U2 r U r'"),
        CfopCase("F2L_23", "F2L", "Угол над слотом белой вверх, ребро спереди (цвет переднего центра)", R.drawable.f2l_23, "U (R U' R') U' (R U' R') U (R U' R')"),
        CfopCase("F2L_24", "F2L", "Угол над слотом белой вверх, ребро справа (цвет правого центра)", R.drawable.f2l_24, "F (U R U' R') F' (R U' R')"),
        CfopCase("F2L_25", "F2L", "Угол уже стоит в слоте правильно, ребро справа (цвет переднего центра)", R.drawable.f2l_25, "R' F' R U (R U' R') F"),
        CfopCase("F2L_26", "F2L", "Угол уже стоит в слоте правильно, ребро спереди (цвет правого центра)", R.drawable.f2l_26, "U (R U' R') (F R' F' R)"),
        CfopCase("F2L_27", "F2L", "Угол в слоте, белая на вас, ребро справа (цвет переднего центра)", R.drawable.f2l_27, "(R U' R' U) (R U' R')"),
        CfopCase("F2L_28", "F2L", "Угол в слоте, белая вправо, ребро спереди (цвет правого центра)", R.drawable.f2l_28, "(R U R' U') (F R' F' R)"),
        CfopCase("F2L_29", "F2L", "Угол в слоте, белая на вас, ребро спереди (цвет правого центра)", R.drawable.f2l_29, "y (L' U' L U) (L' U' L)"),
        CfopCase("F2L_30", "F2L", "Угол в слоте, белая вправо, ребро справа (цвет переднего центра)", R.drawable.f2l_30, "(R U R' U') (R U R')"),
        CfopCase("F2L_31", "F2L", "Ребро в слоте перевёрнуто, угол над слотом белой вверх", R.drawable.f2l_31, "(R U' R' U) y' (R' U R)"),
        CfopCase("F2L_32", "F2L", "Ребро в слоте правильно, угол над слотом белой вверх", R.drawable.f2l_32, "U (R U' R') U (R U' R') U (R U' R')"),
        CfopCase("F2L_33", "F2L", "Ребро в слоте правильно, угол над слотом, белая на вас", R.drawable.f2l_33, "U' (R U' R') U2 (R U' R')"),
        CfopCase("F2L_34", "F2L", "Ребро в слоте правильно, угол над слотом, белая вправо", R.drawable.f2l_34, "U' (R U2 R') U (R U R')"),
        CfopCase("F2L_35", "F2L", "Ребро в слоте перевёрнуто, угол над слотом, белая на вас", R.drawable.f2l_35, "U' (R U R') d (R' U' R)"),
        CfopCase("F2L_36", "F2L", "Ребро в слоте перевёрнуто, угол над слотом, белая вправо", R.drawable.f2l_36, "U (F' U' F) U' (R U R')"),
        CfopCase("F2L_37", "F2L", "Обе детали в слоте: угол правильно, ребро перевёрнуто", R.drawable.f2l_37, "R2 U2 F R2 F' U2 R' U R'"),
        CfopCase("F2L_38", "F2L", "Обе детали в слоте: ребро правильно, белая наклейка угла на вас", R.drawable.f2l_38, "(R U' R' U') (R U R') U2 (R U' R')"),
        CfopCase("F2L_39", "F2L", "Обе детали в слоте: ребро правильно, белая наклейка угла вправо", R.drawable.f2l_39, "(R U' R' U) (R U2 R') U (R U' R')"),
        CfopCase("F2L_40", "F2L", "Обе детали в слоте: ребро перевёрнуто, белая наклейка угла на вас", R.drawable.f2l_40, "(R U' R' U') (R U' R') d (R' U' R)"),
        CfopCase("F2L_41", "F2L", "Обе детали в слоте: ребро перевёрнуто, белая наклейка угла вправо", R.drawable.f2l_41, "(R U R' U') (R U' R') U2 (F' U' F)")
    )

    val ollCases = listOf(
        CfopCase("OLL_1", "OLL", "OLL 1", R.drawable.oll_1, "R U2' (R2' F R F') U2' (R' F R F')"),
        CfopCase("OLL_2", "OLL", "OLL 2", R.drawable.oll_2, "L F L' (U2 R U2' R' U2) L F' L'"),
        CfopCase("OLL_3", "OLL", "OLL 3", R.drawable.oll_3, "r' R2 U R' U r U2' r' U M'"),
        CfopCase("OLL_4", "OLL", "OLL 4", R.drawable.oll_4, "l L2' U' L U' l' U2 l U' M'"),
        CfopCase("OLL_5", "OLL", "OLL 5", R.drawable.oll_5, "l' U2 L U L' U l"),
        CfopCase("OLL_6", "OLL", "OLL 6", R.drawable.oll_6, "r U2' R' U' R U' r'"),
        CfopCase("OLL_7", "OLL", "OLL 7", R.drawable.oll_7, "r U R' U R U2' r'"),
        CfopCase("OLL_8", "OLL", "OLL 8", R.drawable.oll_8, "l' U' L U' L' U2 l"),
        CfopCase("OLL_9", "OLL", "OLL 9", R.drawable.oll_9, "(R U R' U') R' F (R2 U R' U') F'"),
        CfopCase("OLL_10", "OLL", "OLL 10", R.drawable.oll_10, "r R2' U2' R U R' U R U R r'"),
        CfopCase("OLL_11", "OLL", "OLL 11", R.drawable.oll_11, "S' U2 R U R' U R U2' R' S"),
        CfopCase("OLL_12", "OLL", "OLL 12", R.drawable.oll_12, "M' R' U' R U' R' U2 R U' R r'"),
        CfopCase("OLL_13", "OLL", "OLL 13", R.drawable.oll_13, "F (U R U' R2') F' R (U R U' R')"),
        CfopCase("OLL_14", "OLL", "OLL 14", R.drawable.oll_14, "R' F R U R' F' R F U' F'"),
        CfopCase("OLL_15", "OLL", "OLL 15", R.drawable.oll_15, "l' U' l (L' U' L U) l' U l"),
        CfopCase("OLL_16", "OLL", "OLL 16", R.drawable.oll_16, "r U r' (R U R' U') r U' r'"),
        CfopCase("OLL_17", "OLL", "OLL 17", R.drawable.oll_17, "F R' F' R2 r' (U R U' R') U' M'"),
        CfopCase("OLL_18", "OLL", "OLL 18", R.drawable.oll_18, "r U R' U R U2' r2' U' R U' R' U2' r"),
        CfopCase("OLL_19", "OLL", "OLL 19", R.drawable.oll_19, "r' R U (R U R' U') M' (R' F R F')"),
        CfopCase("OLL_20", "OLL", "OLL 20", R.drawable.oll_20, "(r U R' U') M2' (U R U' R') U' M'"),
        CfopCase("OLL_21", "OLL", "OLL 21 (H)", R.drawable.oll_21, "R U R' U R U' R' U R U2' R'"),
        CfopCase("OLL_22", "OLL", "OLL 22 (Pi)", R.drawable.oll_22, "R U2' (R2' U' R2 U' R2') U2' R"),
        CfopCase("OLL_23", "OLL", "OLL 23 (U)", R.drawable.oll_23, "R2 D R' U2 R D' R' U2 R'"),
        CfopCase("OLL_24", "OLL", "OLL 24 (T)", R.drawable.oll_24, "(r U R' U') (r' F R F')"),
        CfopCase("OLL_25", "OLL", "OLL 25 (L)", R.drawable.oll_25, "(F R' F' r) (U R U' r')"),
        CfopCase("OLL_26", "OLL", "OLL 26 (Antisune)", R.drawable.oll_26, "R U2' R' U' R U' R'"),
        CfopCase("OLL_27", "OLL", "OLL 27 (Sune)", R.drawable.oll_27, "R U R' U R U2' R'"),
        CfopCase("OLL_28", "OLL", "OLL 28", R.drawable.oll_28, "r U R' U' r' R U R U' R'"),
        CfopCase("OLL_29", "OLL", "OLL 29", R.drawable.oll_29, "r U R' U' r' R (U R U' R')"),
        CfopCase("OLL_30", "OLL", "OLL 30", R.drawable.oll_30, "r' D' r U' r' D r2 U' r' U r U r'"),
        CfopCase("OLL_31", "OLL", "OLL 31", R.drawable.oll_31, "R' U' F (U R U' R') F' R"),
        CfopCase("OLL_32", "OLL", "OLL 32", R.drawable.oll_32, "(R U R' U') (R' F R F')"),
        CfopCase("OLL_33", "OLL", "OLL 33", R.drawable.oll_33, "R U R' U' R' F R F'"),
        CfopCase("OLL_34", "OLL", "OLL 34", R.drawable.oll_34, "R U R2 U' R' F R U R U' F'"),
        CfopCase("OLL_35", "OLL", "OLL 35", R.drawable.oll_35, "R U2' (R2' F R F') R U2' R'"),
        CfopCase("OLL_36", "OLL", "OLL 36", R.drawable.oll_36, "y2 L' U' L U' L' U L U L F' L' F"),
        CfopCase("OLL_37", "OLL", "OLL 37", R.drawable.oll_37, "F R' F' R U R U' R'"),
        CfopCase("OLL_38", "OLL", "OLL 38", R.drawable.oll_38, "R U R' U R U' R' U' R' F R F'"),
        CfopCase("OLL_39", "OLL", "OLL 39", R.drawable.oll_39, "R U R'"),
        CfopCase("OLL_40", "OLL", "OLL 40", R.drawable.oll_40, "R' F R U R' U' F' U R"),
        CfopCase("OLL_41", "OLL", "OLL 41", R.drawable.oll_41, "R U R' U R U2 R' F R U R' U' F'"),
        CfopCase("OLL_42", "OLL", "OLL 42", R.drawable.oll_42, "R' U' R U' R' U2 R F R U R' U' F'"),
        CfopCase("OLL_43", "OLL", "OLL 43", R.drawable.oll_43, "F' U' L' U L F"),
        CfopCase("OLL_44", "OLL", "OLL 44", R.drawable.oll_44, "F U R U' R' F'"),
        CfopCase("OLL_45", "OLL", "OLL 45", R.drawable.oll_45, "F R U R' U' F'"),
        CfopCase("OLL_46", "OLL", "OLL 46", R.drawable.oll_46, "R' U' R' F R F' U R"),
        CfopCase("OLL_47", "OLL", "OLL 47", R.drawable.oll_47, "R' U' R' F R F' R' F R F' U R"),
        CfopCase("OLL_48", "OLL", "OLL 48", R.drawable.oll_48, "F R U R' U' R U R' U' F'"),
        CfopCase("OLL_49", "OLL", "OLL 49", R.drawable.oll_49, "r U' r2 U r2 U r2 U' r"),
        CfopCase("OLL_50", "OLL", "OLL 50", R.drawable.oll_50, "r' U r2 U' r2 U' r2 U r'"),
        CfopCase("OLL_51", "OLL", "OLL 51", R.drawable.oll_51, "F U R U' R' U R U' R' F'"),
        CfopCase("OLL_52", "OLL", "OLL 52", R.drawable.oll_52, "R U R' U R U' B U' B' R'"),
        CfopCase("OLL_53", "OLL", "OLL 53", R.drawable.oll_53, "r' U' R U' R' U R U' R' U2 r"),
        CfopCase("OLL_54", "OLL", "OLL 54", R.drawable.oll_54, "r U R' U R U' R' U R U2 r'"),
        CfopCase("OLL_55", "OLL", "OLL 55", R.drawable.oll_55, "R U2 R2 U' R U' R' U2 F R F'"),
        CfopCase("OLL_56", "OLL", "OLL 56", R.drawable.oll_56, "r U r' U R U' R' U R U' R' r U' r'"),
        CfopCase("OLL_57", "OLL", "OLL 57", R.drawable.oll_57, "R U R' U' M' U R U' r'")
    )

    val pllCases = listOf(
        CfopCase("PLL_1",  "PLL", "Aa", R.drawable.pll_1,  "x R' U R' D2 R U' R' D2 R2"),
        CfopCase("PLL_2",  "PLL", "Ab", R.drawable.pll_2,  "x R2 D2 R U R' D2 R U' R"),
        CfopCase("PLL_3",  "PLL", "E",  R.drawable.pll_3,  "x' L' U L D' L' U' L D L' U' L D' L' U L D"),
        CfopCase("PLL_4",  "PLL", "F",  R.drawable.pll_4,  "R' U' F' R U R' U' R' F R2 U' R' U' R U R' U R"),
        CfopCase("PLL_5",  "PLL", "Ga", R.drawable.pll_5,  "R2 U R' U R' U' R U' R2 U' D R' U R D'"),
        CfopCase("PLL_6",  "PLL", "Gb", R.drawable.pll_6,  "R' U' R U D' R2 U R' U R U' R U' R2 D"),
        CfopCase("PLL_7",  "PLL", "Gc", R.drawable.pll_7,  "R2 U' R U' R U R' U R2 U D' R U' R' D"),
        CfopCase("PLL_8",  "PLL", "Gd", R.drawable.pll_8,  "R U R' U' D R2 U' R U' R' U R' U R2 D'"),
        CfopCase("PLL_9",  "PLL", "H",  R.drawable.pll_9,  "M2 U M2 U2 M2 U M2"),
        CfopCase("PLL_10", "PLL", "Ja", R.drawable.pll_10, "x R2 F R F' R U2 r' U r U2"),
        CfopCase("PLL_11", "PLL", "Jb", R.drawable.pll_11, "R U R' F' R U R' U' R' F R2 U' R'"),
        CfopCase("PLL_12", "PLL", "Na", R.drawable.pll_12, "R U R' U R U R' F' R U R' U' R' F R2 U' R' U2 R U' R'"),
        CfopCase("PLL_13", "PLL", "Nb", R.drawable.pll_13, "R' U R U' R' F' U' F R U R' F R' F' R U' R"),
        CfopCase("PLL_14", "PLL", "Ra", R.drawable.pll_14, "R U' R' U' R U R D R' U' R D' R' U2 R'"),
        CfopCase("PLL_15", "PLL", "Rb", R.drawable.pll_15, "R2 F R U R U' R' F' R U2 R' U2 R"),
        CfopCase("PLL_16", "PLL", "T",  R.drawable.pll_16, "R U R' U' R' F R2 U' R' U' R U R' F'"),
        CfopCase("PLL_17", "PLL", "Ua", R.drawable.pll_17, "M2 U M U2 M' U M2"),
        CfopCase("PLL_18", "PLL", "Ub", R.drawable.pll_18, "M2 U' M U2 M' U' M2"),
        CfopCase("PLL_19", "PLL", "V",  R.drawable.pll_19, "R' U R' U' y R' F' R2 U' R' U R' F R F"),
        CfopCase("PLL_20", "PLL", "Y",  R.drawable.pll_20, "F R U' R' U' R U R' F' R U R' U' R' F R F'"),
        CfopCase("PLL_21", "PLL", "Z",  R.drawable.pll_21, "M' U M2 U M2 U M' U2 M2")
    )

    fun casesFor(stage: String): List<CfopCase> = when (stage) {
        "OLL" -> ollCases
        "PLL" -> pllCases
        "F2L" -> f2lCases
        else -> emptyList()
    }
}