package com.example.fishapp.ui.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.fishapp.ui.screens.DiaFallidoDetailScreen
import com.example.fishapp.ui.screens.DiasFallidosScreen
import com.example.fishapp.ui.screens.CapturasScreen
import com.example.fishapp.ui.screens.EspecieDetailScreen
import com.example.fishapp.ui.screens.InicioScreen
import com.example.fishapp.ui.screens.EspeciesScreen
import com.example.fishapp.ui.screens.NuevaCapturaScreen
import com.example.fishapp.ui.screens.SitiosScreen
import com.example.fishapp.ui.screens.NuevoSitioScreen


@Composable
fun AppNavHost(navController: NavHostController,onRequestImagesPermission: () -> Unit) {
    NavHost(
        navController = navController,
        startDestination = Routes.INICIO
    ) {
        composable(Routes.INICIO) {
            InicioScreen(navController)
        }
        composable(Routes.CAPTURAS) {
            CapturasScreen(navController)
        }
        composable (Routes.NUEVACAPTURA){
            NuevaCapturaScreen(navController)
        }

        composable(Routes.SITIOS) {
            SitiosScreen(navController)
        }
        composable(Routes.NUEVOSITIO) {
            NuevoSitioScreen(navController)
        }
        composable(
            route = "blankDetail?spotId={spotId}",
            arguments = listOf(
                navArgument("spotId") {
                    type = NavType.LongType
                    defaultValue = 1L  // ← VALOR POR DEFECTO
                }
            )
        ) { backStackEntry ->
            val spotId = backStackEntry.arguments?.getLong("spotId") ?: 1L
            DiaFallidoDetailScreen(navController, spotId)
        }

        composable(Routes.NUEVODIAFALLIDO) {
            DiaFallidoDetailScreen(navController,0L)
        }
        composable(Routes.DIASFALLIDOS){
            DiasFallidosScreen(navController)
        }

        composable(Routes.ESPECIES) {
            EspeciesScreen(navController, onRequestImagesPermission)
        }
        composable(
            "especieDetail/{especieId}"
        ) { backStackEntry ->
            val especieIdString = backStackEntry.arguments?.getString("especieId") ?: "-1"
            val especieId = if (especieIdString == "-1") -1L else especieIdString.toLongOrNull() ?: 0L
            EspecieDetailScreen(navController, especieId)
        }

    }
}