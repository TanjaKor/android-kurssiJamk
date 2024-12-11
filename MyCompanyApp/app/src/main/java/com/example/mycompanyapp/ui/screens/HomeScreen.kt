package com.example.mycompanyapp.ui.screens

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mycompanyapp.ui.components.Meetings
import com.example.mycompanyapp.ui.components.Todos
import com.example.mycompanyapp.ui.components.UserCard


@Composable
fun HomeScreen(user: String, loginTime: String){
    LazyColumn(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()) {
        item {
            UserCard(user = user, loginTime = loginTime)
            Spacer(modifier = Modifier.height(20.dp))
            Meetings()
            Spacer(modifier = Modifier.height(20.dp))
            Todos() }
    }
}