package com.example.mycompanyapp.ui.screens

import androidx.lifecycle.ViewModel

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MainViewModel : ViewModel() {

    companion object {
        const val MODE_AUTO = 0
        const val MODE_DAY = 1
        const val MODE_NIGHT = 2
    }
    private val _themeUserSetting = MutableStateFlow(MODE_AUTO)
    val themeUserSetting: StateFlow<Int> = _themeUserSetting

    fun updateTheme(mode: Int) {
        _themeUserSetting.value = mode
    }
}
