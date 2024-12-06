package com.example.mycompanyapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycompanyapp.R
import java.text.SimpleDateFormat
import java.util.Date


@Composable
fun UserCard(user: String) {
//nämä siirretään login sivulle, samoin user haetaan sieltä
// variable for simple date format.
    val sdf = SimpleDateFormat("dd.MM.yyyy @ HH:mm")

// calling a simple date format
    val formatTime = sdf.format(Date())
    val time = formatTime

    Card(colors = CardDefaults.cardColors(
        containerColor = Color.LightGray,
    ),) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(25.dp)) {
            Image(
                painter = painterResource(id = R.drawable.avatar),
                contentDescription = stringResource(id = R.string.avatar_desc)
            )
            Text(text = user, style = TextStyle(fontSize = 20.sp))
            Text(text = "You logged in $time")
        }
    }
}