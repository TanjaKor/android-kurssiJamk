package com.example.mycompanyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mycompanyapp.ui.theme.MyCompanyAppTheme
import com.example.mycompanyapp.ui.components.AppLayout
import com.example.mycompanyapp.ui.screens.NewsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyCompanyAppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()) { innerPadding ->

                    AppLayout(user = "Tanja", modifier = Modifier.padding(innerPadding))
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