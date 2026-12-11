package com.guide.cfopguide.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.guide.cfopguide.ui.HomeScreen
import com.guide.cfopguide.ui.ListScreen
import com.guide.cfopguide.ui.F2LScreen
import com.guide.cfopguide.ui.CrossScreen
import com.guide.cfopguide.ui.NotationScreen
import com.guide.cfopguide.ui.AboutScreen
import com.guide.cfopguide.ui.TimerScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(onOpenStage = { stage ->
                navController.navigate("list/$stage")
            })
        }
        composable("list/{stage}") { backStackEntry ->
            val stage = backStackEntry.arguments?.getString("stage") ?: "OLL"
            ListScreen(stage = stage, onBack = { navController.popBackStack() })
        }
        composable("list/{stage}") { backStackEntry ->
            val stage = backStackEntry.arguments?.getString("stage") ?: "OLL"
            when (stage) {
                "OLL", "PLL" -> ListScreen(stage = stage, onBack = { navController.popBackStack() })
                "F2L" -> F2LScreen(onBack = { navController.popBackStack() })
                "Cross" -> CrossScreen(onBack = { navController.popBackStack() })
                else -> ListScreen(stage = stage, onBack = { navController.popBackStack() })
            }
        }
        composable("list/{stage}") { backStackEntry ->
            val stage = backStackEntry.arguments?.getString("stage") ?: "OLL"
            when (stage) {
                "OLL", "PLL" -> ListScreen(stage = stage, onBack = { navController.popBackStack() })
                "F2L" -> F2LScreen(onBack = { navController.popBackStack() })
                "Cross" -> CrossScreen(onBack = { navController.popBackStack() })
                "Notation" -> NotationScreen(onBack = { navController.popBackStack() })
                "Timer" -> TimerScreen(onBack = { navController.popBackStack() })
                else -> ListScreen(stage = stage, onBack = { navController.popBackStack() })
            }
        }
        composable("list/{stage}") { backStackEntry ->
            val stage = backStackEntry.arguments?.getString("stage") ?: "OLL"
            when (stage) {
                "OLL", "PLL" -> ListScreen(stage = stage, onBack = { navController.popBackStack() })
                "F2L" -> F2LScreen(onBack = { navController.popBackStack() })
                "Cross" -> CrossScreen(onBack = { navController.popBackStack() })
                "Notation" -> NotationScreen(onBack = { navController.popBackStack() })
                "Timer" -> TimerScreen(onBack = { navController.popBackStack() })
                "About" -> AboutScreen(onBack = { navController.popBackStack() })
                else -> ListScreen(stage = stage, onBack = { navController.popBackStack() })
            }
        }
    }
}