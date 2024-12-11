package com.example.mycompanyapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycompanyapp.model.NewsData
import com.example.mycompanyapp.ui.components.NewsItem
import com.example.mycompanyapp.ui.viewmodels.NewsUiState
import com.example.mycompanyapp.ui.viewmodels.NewsViewModel

@Composable
fun NewsScreen(
    newsUiState: NewsUiState,
    viewModel: NewsViewModel,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (newsUiState) {
            is NewsUiState.Loading -> LoadingScreen(modifier = modifier.fillMaxSize())
            is NewsUiState.Success -> ResultScreen(
                news = newsUiState.news,
                selectedFont = viewModel.selectedFont,
                modifier = modifier.fillMaxWidth()
            )

            is NewsUiState.Error -> ErrorScreen(modifier = modifier.fillMaxSize())
        }
    }
}


@Composable
fun ResultScreen(news: List<NewsData>, selectedFont: Float, modifier: Modifier = Modifier) {
    Text(
            text = "News",
            style = TextStyle(fontSize = 24.sp),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(news) { item ->
            NewsItem(newsData = item, selectedFont = selectedFont)
            HorizontalDivider(thickness = 1.dp)
        }
    }
}