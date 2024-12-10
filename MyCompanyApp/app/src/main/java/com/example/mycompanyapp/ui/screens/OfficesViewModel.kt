package com.example.mycompanyapp.ui.screens

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mycompanyapp.model.Office
import com.example.mycompanyapp.network.OfficesApi
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface OfficesUiState {
    data class Success(val offices: List<Office>) : OfficesUiState
    object Error : OfficesUiState
    object Loading : OfficesUiState
}

class OfficesViewModel : ViewModel() {
    /** The mutable State that stores the status of the most recent request */
    var officesUiState: OfficesUiState by mutableStateOf(OfficesUiState.Loading)
        private set

    init {
        getOfficesData()
    }

    fun getOfficesData() {
        viewModelScope.launch {
            officesUiState = OfficesUiState.Loading
            try {
                val response = OfficesApi.retrofitService.getOffices()
                Log.d("OfficesViewModel", "Response: $response")
                officesUiState = OfficesUiState.Success(response)
            } catch (e: IOException) {
                NewsUiState.Error
            } catch (e: HttpException) {
                NewsUiState.Error
            }
        }
    }
}