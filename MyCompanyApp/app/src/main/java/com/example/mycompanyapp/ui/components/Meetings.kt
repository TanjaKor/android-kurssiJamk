package com.example.mycompanyapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


//Nämä voisi miettiä kääriskö boxiin tms, jotta pysyisivät samalla screenillä koko ajan...
//ja boxin sisään lazycolumn??
@Composable
fun Meetings() {
    Column {

        Text(
            text = "Meetings",
            style = TextStyle(fontSize = 20.sp),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth())
        MeetingInfo()
        MeetingInfo()
        MeetingInfo()
        MeetingInfo()
        MeetingInfo()
        MeetingInfo()
        MeetingInfo()
        MeetingInfo()
        MeetingInfo()
    }
}

@Composable
fun MeetingInfo() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(modifier = Modifier.padding(12.dp),
            imageVector = Icons.Filled.DateRange,
            contentDescription = "Edit Icon"
        )
        Column {
            Text(text = "Lääkäri")
            Text(text = "8.12.2024 22:00")
        }
    }
}