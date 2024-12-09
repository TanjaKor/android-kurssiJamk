package com.example.mycompanyapp.ui.screens

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycompanyapp.R
import com.example.mycompanyapp.model.NewsData
import com.example.mycompanyapp.ui.components.NewsItem

@Composable
fun NewsScreen(
    newsUiState: NewsUiState,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (newsUiState) {
            is NewsUiState.Loading -> LoadingScreen(modifier = modifier.fillMaxSize())
            is NewsUiState.Success -> ResultScreen(
                newsUiState.news, modifier = modifier.fillMaxWidth()
            )

            is NewsUiState.Error -> ErrorScreen(modifier = modifier.fillMaxSize())
        }
    }
}


@Composable
fun ResultScreen(news: List<NewsData>, modifier: Modifier = Modifier) {
    Text(
            text = "News",
            style = TextStyle(fontSize = 24.sp),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    LazyColumn(content = {
        items(news, key = { it.id }) { item ->
            NewsItem(newsData = item)
        }
    }, modifier = modifier.fillMaxSize()) }
//        items(
//            items = news,
//            key = {it.id}
//        ) { item ->
//            if (item != null) { // Null check if you suspect invalid data
//                NewsItem(newsData = item)
//                HorizontalDivider(thickness = 1.dp)
//            } else {
//                Text(
//                    text = "Error loading news item",
//                    color = Color.Red,
//                    modifier = Modifier.padding(8.dp)
//                )
//            }
//        }
//    }
//}