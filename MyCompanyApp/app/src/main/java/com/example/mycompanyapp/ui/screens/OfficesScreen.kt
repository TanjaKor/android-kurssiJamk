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
import com.example.mycompanyapp.model.Office
import com.example.mycompanyapp.ui.components.EmployeeItem
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.rememberMarkerState


@Composable
fun OfficesScreen(
    officesUiState: OfficesUiState,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (officesUiState) {
            is OfficesUiState.Loading -> LoadingScreen(modifier = modifier.fillMaxSize())
            is OfficesUiState.Success -> ResultScreen(
                officesUiState.offices, modifier = modifier.fillMaxWidth()
            )

            is OfficesUiState.Error -> ErrorScreen(modifier = modifier.fillMaxSize())
        }
    }
}

@Composable
fun ResultScreen(offices: List<Office>, modifier: Modifier = Modifier) {
    val finland = LatLng(62.376038, 25.676941)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(finland, 5f)    }

//    val testPos = LatLng(-6.5277643, 110.7095788)
//    val markerState = rememberMarkerState(position = testPos)
//    val cameraPositionState = rememberCameraPositionState {
//        position = CameraPosition.fromLatLngZoom(testPos, 5f)
//    }
    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState
    ) {
        for (office in offices) {
            val officeLatLong = LatLng(office.lat, office.long)
            val markerState = rememberMarkerState(position = officeLatLong)
            Marker(
                state = markerState,
                title = office.position,
                snippet = office.address
            )
        }
    }
}

//@Composable
//fun Result(employees: List<Employee>, modifier: Modifier = Modifier) {
//    Text(
//        text = "Employees",
//        style = TextStyle(fontSize = 24.sp),
//        textAlign = TextAlign.Center,
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(16.dp)
//    )
//    LazyColumn(modifier = modifier.fillMaxSize()) {
//        items(employees ) { employee ->
//            EmployeeItem(employee = employee)
//            Spacer(modifier = Modifier.height(16.dp))
//            HorizontalDivider(thickness = 1.dp)
//
//        }
//    }
//}



