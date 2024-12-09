package com.example.mycompanyapp.ui.screens

import android.util.Log
import com.example.mycompanyapp.network.NewsApi

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mycompanyapp.model.NewsData
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

/**
 * UI state for the screen
 */
sealed interface NewsUiState {
    data class Success(val news: List<NewsData>) : NewsUiState
    object Loading : NewsUiState
    object Error : NewsUiState
}

class NewsViewModel : ViewModel() {
    /** The mutable State that stores the status of the most recent request */
    var newsUiState: NewsUiState = NewsUiState.Loading
        private set

    init {
        fetchNews()
    }

    private fun fetchNews() {
        viewModelScope.launch {
            newsUiState = NewsUiState.Loading
            try {
                val response = NewsApi.retrofitService.getNews()
                Log.d("NewsViewModel", "Fetched data: ${response.posts}")
                newsUiState = NewsUiState.Success(response.posts.filter { it.isValid() })
            } catch (e: IOException) {
                Log.e("NewsViewModel", "Network error", e)
                newsUiState = NewsUiState.Error
            } catch (e: HttpException) {
                Log.e("NewsViewModel", "HTTP error", e)
                newsUiState = NewsUiState.Error
            }
        }
    }
}
