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


//JSON löytyy osoitteesta https://student.labranet.jamk.fi/~AB3775/employees

@Composable
fun EmployeesScreen(
    employeesUiState: EmployeesUiState,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (employeesUiState) {
            is EmployeesUiState.Loading -> LoadingEmployees(modifier = modifier.fillMaxSize())
            is EmployeesUiState.Success -> ResultScreen(
                employeesUiState.employees, modifier = modifier.fillMaxWidth()
            )

            is EmployeesUiState.Error -> ErrorEmployees(modifier = modifier.fillMaxSize())
        }
    }
}

@Composable
fun LoadingEmployees(modifier: Modifier = Modifier) {
    Image(
        modifier = modifier.size(200.dp),
        painter = painterResource(R.drawable.loading_img),
        contentDescription = stringResource(R.string.loading)
    )
}

@Composable
fun ErrorEmployees(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_connection_error), contentDescription = ""
        )
        Text(text = stringResource(R.string.loading_failed), modifier = Modifier.padding(16.dp))
    }
}

@Composable
fun ResultScreen(employees: List<Employee>, modifier: Modifier = Modifier) {
    val ctx = LocalContext.current
    Text(
        text = "Employees",
        style = TextStyle(fontSize = 24.sp),
        textAlign = TextAlign.Center,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    )
    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(employees ) { item ->
            Column(modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ){
                    AsyncImage(
                        model = item.img,
                        error = painterResource(R.drawable.ic_connection_error),
                        placeholder = painterResource(R.drawable.loading_img),
                        contentDescription = stringResource(R.string.avatar_desc)
                    )
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        // Row for first and last name with horizontal spacing only
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = item.first_name,
                                style = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold),
                            )
                            Text(
                                text = item.last_name,
                                style = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            )
                        }

                        // Department text with small vertical space around it
                        Text(
                            text = item.department,
                            style = TextStyle(fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic),
                        )
                        Row {
                            Icon(
                                modifier = Modifier.padding(end=5.dp),
                                imageVector = Icons.Filled.Call,
                                contentDescription = "Edit Icon"
                            )
                            Text(
                                text = item.phone,
                                style = TextStyle(Color.Blue),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 0.dp)
                                    .clickable {

                                        val intent = Intent(Intent.ACTION_VIEW).apply {
                                            data = Uri.parse("tel:${item.phone}")
                                        }

                                        // Use Intent.createChooser to show available apps
                                        val chooserIntent = Intent.createChooser(
                                            intent,
                                            "Choose an app to make a call"
                                        )

                                        if (chooserIntent.resolveActivity(ctx.packageManager) != null) {
                                            ctx.startActivity(chooserIntent)
                                        } else {
                                            Toast
                                                .makeText(
                                                    ctx,
                                                    "No available app to handle the request",
                                                    Toast.LENGTH_LONG
                                                )
                                                .show()
                                        }
                                    }
                            )
                        }
                        Row {
                            Icon(
                                modifier = Modifier.padding(end=5.dp),
                                imageVector = Icons.Filled.Email,
                                contentDescription = "Edit Icon"
                            )
                            Text(
                                text = item.email,
                                style = TextStyle(Color.Blue),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 0.dp)
                                    .clickable {
                                        val intent = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_EMAIL, arrayOf(item.email))
                                        }
                                        if (intent.resolveActivity(ctx.packageManager) != null) {
                                            ctx.startActivity(intent)
                                        }
                                    }
                            )
                        }

                    }

                }
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(thickness = 1.dp)

            }
        }
    }
}