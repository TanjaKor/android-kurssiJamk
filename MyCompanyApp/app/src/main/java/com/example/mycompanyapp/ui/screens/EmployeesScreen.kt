package com.example.mycompanyapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import com.example.mycompanyapp.model.Employee
import com.example.mycompanyapp.ui.components.EmployeeItem
import com.example.mycompanyapp.ui.viewmodels.EmployeesUiState
import com.example.mycompanyapp.ui.viewmodels.EmployeesViewModel


//JSON löytyy osoitteesta https://student.labranet.jamk.fi/~AB3775/employees

@Composable
fun EmployeesScreen(
    employeesUiState: EmployeesUiState,
    viewModel: EmployeesViewModel,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (employeesUiState) {
            is EmployeesUiState.Loading -> LoadingScreen(modifier = modifier.fillMaxSize())
            is EmployeesUiState.Success -> ResultScreen(
                employees = employeesUiState.employees,
                viewModel = viewModel,
                modifier = modifier.fillMaxWidth()
            )

            is EmployeesUiState.Error -> ErrorScreen(modifier = modifier.fillMaxSize())
        }
    }
}

@Composable
fun ResultScreen(employees: List<Employee>, viewModel: EmployeesViewModel, modifier: Modifier = Modifier) {
    Text(
        text = "Employees",
        style = TextStyle(fontSize = 24.sp),
        textAlign = TextAlign.Center,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    )
    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(employees ) { employee ->
            EmployeeItem(employee = employee, showDepartment = !viewModel.hideDepartmentNames)
            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(thickness = 1.dp)

            }
        }
    }
