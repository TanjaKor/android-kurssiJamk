package com.example.mycompanyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.compose.MyCompanyAppTheme
import com.example.mycompanyapp.ui.screens.LoginForm

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent{
            MyCompanyAppTheme {
                LoginForm()
            }

        }
    }
}