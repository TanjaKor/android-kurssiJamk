package com.example.mycompanyapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.compose.MyCompanyAppTheme
import com.example.mycompanyapp.model.Credentials
import com.example.mycompanyapp.ui.components.AppLayout

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val credentials = intent.getParcelableExtra<Credentials>("USER_CREDENTIALS")
        val userLogin = credentials?.login ?: "Guest"
        val loginTime = credentials?.loginTime ?: "Unknown Time"

        setContent {
                MyCompanyAppTheme() {
                    Scaffold(
                        modifier = Modifier.fillMaxSize()
                    ) { innerPadding ->
                        AppLayout(
                            user = userLogin,
                            loginTime = loginTime,
                            modifier = Modifier.padding(innerPadding))
                    }
                }
            }
        }
    }