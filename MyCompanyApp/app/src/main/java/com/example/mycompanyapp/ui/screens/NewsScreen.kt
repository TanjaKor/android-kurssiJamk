package com.example.mycompanyapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun NewsScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "News",
            style = TextStyle(fontSize = 24.sp),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
        LazyColumn(modifier = Modifier.fillMaxSize(),) {
            item {
               Column(modifier = Modifier.fillMaxWidth()) {
                   Text(
                       text = "pvm ja niin edelleen",
                       modifier = Modifier
                           .fillMaxWidth()
                           .padding(16.dp)
                           .align(Alignment.CenterHorizontally),
                       textAlign = TextAlign.Center,
                        style = TextStyle(fontWeight = FontWeight.Bold))
                   Text(
                       text = "Otsikko",
                       modifier = Modifier.padding(start = 10.dp, bottom = 10.dp),
                       style = TextStyle(fontSize = 20.sp))
                   Text(
                       text = "runkolksngdoi id <sd g sg <sg lng naö öanö nöa öjaög öa öahuöaerhy gnö ",
                       modifier = Modifier.padding(start = 16.dp, bottom=10.dp),
                       overflow = TextOverflow.Ellipsis)
                   HorizontalDivider(thickness = 2.dp)
               }
            }
        }
    }
}
