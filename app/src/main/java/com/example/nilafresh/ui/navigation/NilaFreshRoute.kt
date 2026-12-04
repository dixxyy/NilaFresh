package com.example.nilafresh.ui.navigation

sealed class NilaFreshRoute(
    val route: String
) {

    data object Splash : NilaFreshRoute("splash")

    data object Home : NilaFreshRoute("home")

    data object Camera : NilaFreshRoute("camera")

    data object Crop : NilaFreshRoute("crop")

    data object Processing : NilaFreshRoute("processing")

    data object Result : NilaFreshRoute("result")
}