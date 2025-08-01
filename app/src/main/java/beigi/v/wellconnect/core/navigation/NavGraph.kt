package beigi.v.wellconnect.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import beigi.v.wellconnect.presentation.screens.MainScreen
import beigi.v.wellconnect.presentation.screens.RootScreen
import beigi.v.wellconnect.presentation.screens.SettingsScreen
import beigi.v.wellconnect.presentation.screens.SplashScreen


@Composable
fun MyNavGraph() {
    val navController = rememberNavController()
    NavHost(startDestination = DestinationRouts.Splash.route, navController = navController) {
        composable(DestinationRouts.Splash.route) {
            SplashScreen(navController)
        }
        composable(DestinationRouts.Root.route) {
            RootScreen()
        }
    }
}

@Composable
fun SecondNavGraph(navController: NavHostController) {

    NavHost(startDestination = DestinationRouts.Main.route, navController = navController) {
        composable(DestinationRouts.Main.route) {
            MainScreen(navController)
        }
        composable(DestinationRouts.Settings.route) {
            SettingsScreen(navController)
        }
    }
}