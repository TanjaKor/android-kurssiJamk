package com.example.mycompanyapp.ui.screens

import android.util.Log
import com.example.mycompanyapp.network.NewsApi

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mycompanyapp.model.NewsData
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

/**
 * UI state for the screen
 */
sealed interface NewsUiState {
    data class Success(val news: List<NewsData>) : NewsUiState
    object Error : NewsUiState
    object Loading : NewsUiState
}

class NewsViewModel : ViewModel() {
    /** The mutable State that stores the status of the most recent request */
    var newsUiState: NewsUiState by mutableStateOf(NewsUiState.Loading)
        private set

    init {
        getNewsData()
    }

    fun getNewsData() {
        viewModelScope.launch {
            newsUiState = NewsUiState.Loading
            try {
                val response = NewsApi.retrofitService.getNews()
                Log.d("NewsViewModel", "Response: $response")
                newsUiState = NewsUiState.Success(response.posts)
            } catch (e: IOException) {
                NewsUiState.Error
            } catch (e: HttpException) {
                NewsUiState.Error
            }
        }
    }
}