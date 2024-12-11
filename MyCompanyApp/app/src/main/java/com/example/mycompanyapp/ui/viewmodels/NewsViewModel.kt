package com.example.mycompanyapp.ui.viewmodels

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mycompanyapp.model.NewsData
import com.example.mycompanyapp.network.NewsApi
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
    var newsUiState: NewsUiState by mutableStateOf(NewsUiState.Loading)
        private set

    // Add a new state for font selection
    var selectedFont by mutableStateOf(16f)
        private set

    init {
        getNewsData()
    }

    private fun getNewsData() {
        viewModelScope.launch {
            newsUiState = NewsUiState.Loading
            try {
                val response = NewsApi.retrofitService.getNews()

                newsUiState = NewsUiState.Success(response)
            } catch (e: IOException) {
                Log.e("NewsViewModel", "Network error", e)
                newsUiState = NewsUiState.Error
            } catch (e: HttpException) {
                Log.e("NewsViewModel", "HTTP error", e)
                newsUiState = NewsUiState.Error
            }
        }
    }

    // Handle changes to font size
    fun changeFontSize(size: Float) {
        selectedFont = size
    }
}
