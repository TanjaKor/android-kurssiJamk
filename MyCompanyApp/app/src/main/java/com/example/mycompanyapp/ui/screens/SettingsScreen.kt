package com.example.mycompanyapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycompanyapp.R

@Composable
fun SettingsScreen(user: String, viewModel: MainViewModel) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(25.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = R.drawable.avatar),
                contentDescription = stringResource(id = R.string.avatar_desc)
            )
            Text(text = user, style = TextStyle(fontSize = 20.sp))
        }

        Column() {
            Button(onClick = { viewModel.updateTheme(MainViewModel.MODE_AUTO) }) {
                Text("Auto Theme")
            }
            Button(onClick = { viewModel.updateTheme(MainViewModel.MODE_DAY) }) {
                Text("Light Theme")
            }
            Button(onClick = { viewModel.updateTheme(MainViewModel.MODE_NIGHT) }) {
                Text("Dark Theme")
            }
        }
    }
}