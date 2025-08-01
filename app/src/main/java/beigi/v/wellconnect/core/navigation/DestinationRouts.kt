package beigi.v.wellconnect.core.navigation

sealed class DestinationRouts(val route: String) {
    data object Splash : DestinationRouts("SplashScreen")
    data object Root : DestinationRouts("RootScreen")
    data object Main : DestinationRouts("MainScreen")
    data object Settings : DestinationRouts("SettingsScreen")
}