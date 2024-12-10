package com.example.mycompanyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.compose.MyCompanyAppTheme
import com.example.mycompanyapp.ui.components.AppLayout
import com.example.mycompanyapp.ui.screens.MainViewModel

class DarkTheme(val isDark: Boolean)

val LocalTheme = compositionLocalOf { DarkTheme(isDark = false) }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: MainViewModel = viewModel()
            val themeUserSetting by viewModel.themeUserSetting.collectAsState()

            val isDarkMode = when (themeUserSetting) {
                MainViewModel.MODE_AUTO -> isSystemInDarkTheme()
                MainViewModel.MODE_DAY -> false
                MainViewModel.MODE_NIGHT -> true
                else -> isSystemInDarkTheme()
            }
            CompositionLocalProvider(LocalTheme provides DarkTheme(isDarkMode)) {
                MyCompanyAppTheme(darkTheme = isDarkMode) {
                    AppLayout(user = "Tanja", modifier = Modifier)
                    }
                }
            }
        }
    }


@Preview
@Composable
fun UserCardPreview() {
    AppLayout(user = "Tanja", modifier = Modifier)
}