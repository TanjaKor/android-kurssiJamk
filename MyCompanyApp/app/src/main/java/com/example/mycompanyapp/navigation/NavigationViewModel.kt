package com.example.mycompanyapp.navigation

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class NavigationViewModel : ViewModel() {
    // State to track the selected screen in the drawer
    var selectedScreen = mutableStateOf(DrawerScreen.Home)

    // Function to change the currently selected screen
    fun changeScreen(screen: DrawerScreen) {
        selectedScreen.value = screen
    }
}