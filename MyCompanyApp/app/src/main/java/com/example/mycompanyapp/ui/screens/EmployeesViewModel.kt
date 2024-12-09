package com.example.mycompanyapp.ui.screens

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mycompanyapp.model.Employee
import com.example.mycompanyapp.network.EmployeesApi
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface EmployeesUiState {
    data class Success(val employees: List<Employee>) : EmployeesUiState
    object Error : EmployeesUiState
    object Loading : EmployeesUiState
}

class EmployeesViewModel : ViewModel() {
    /** The mutable State that stores the status of the most recent request */
    var employeesUiState: EmployeesUiState by mutableStateOf(EmployeesUiState.Loading)
        private set

    init {
        getEmployeesData()
    }

    fun getEmployeesData() {
        viewModelScope.launch {
            employeesUiState = EmployeesUiState.Loading
            try {
                val response = EmployeesApi.retrofitService.getEmployees()
                Log.d("EmployeesViewModel", "Response: $response")
                employeesUiState = EmployeesUiState.Success(response)
            } catch (e: IOException) {
                NewsUiState.Error
            } catch (e: HttpException) {
                NewsUiState.Error
            }
        }
    }
}