package com.example.mycompanyapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycompanyapp.R
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color
import com.google.android.gms.maps.model.BitmapDescriptorFactory


@Composable
fun SettingsScreen(user: String, viewModel: EmployeesViewModel, sharedViewModel: SharedViewModel, newsViewModel: NewsViewModel,) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(25.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = R.drawable.avatar),
                contentDescription = stringResource(id = R.string.avatar_desc)
            )
            Text(text = user, style = TextStyle(fontSize = 20.sp))
        }
        Spacer(modifier = Modifier.height(20.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Switch(
                checked = viewModel.hideDepartmentNames,
                onCheckedChange = {
                    viewModel.hideDepartmentNames = it // Toggle the global setting
                }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Hide department names", fontSize = 16.sp)
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text("Select Marker Color", fontSize = 20.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { sharedViewModel.setMarkerColor(BitmapDescriptorFactory.HUE_RED) }
            ) {
                Text("Red")
            }
            Button(
                onClick = { sharedViewModel.setMarkerColor(BitmapDescriptorFactory.HUE_GREEN) }
            ) {
                Text("Green")
            }
            Button(
                onClick = { sharedViewModel.setMarkerColor(BitmapDescriptorFactory.HUE_BLUE) }
            ) {
                Text("Blue")
            }
        }
        Spacer(modifier = Modifier.height(18.dp))
        Column(horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Adjust News Body Font Size",
                fontSize = 20.sp,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        val newSize = (newsViewModel.selectedFont - 2).coerceAtLeast(10f)
                        newsViewModel.changeFontSize(newSize)
                    }
                ) {
                    Text("-")
                }

                Text(
                    text = "Font Size: ${newsViewModel.selectedFont.toInt()} px",
                    style = TextStyle(fontSize = 16.sp)
                )

                Button(
                    onClick = {
                        val newSize = (newsViewModel.selectedFont + 2).coerceAtMost(30f)
                        newsViewModel.changeFontSize(newSize)
                    }
                ) {
                    Text("+")
                }
            }

        }
    }
}


