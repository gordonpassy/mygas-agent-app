package com.weetkit.mygasagent.ui

sealed class Screens(val route : String) {
    object Home : Screens("home_screen")
    object Order : Screens("order_screen")
    object Profile : Screens("profile_screen")
    object ShopForm: Screens("add_shop_screen")
}