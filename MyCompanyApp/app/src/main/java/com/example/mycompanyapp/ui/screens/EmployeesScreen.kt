package com.example.mycompanyapp.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.startActivity
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.mycompanyapp.R
import com.example.mycompanyapp.model.Employee
import com.example.mycompanyapp.ui.components.EmployeeItem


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
fun ResultScreen(employees: List<Employee>,viewModel: EmployeesViewModel, modifier: Modifier = Modifier) {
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
