package com.example.mycompanyapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.mycompanyapp.model.Office
import com.example.mycompanyapp.ui.viewmodels.OfficesUiState
import com.example.mycompanyapp.ui.viewmodels.SharedViewModel
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.rememberMarkerState


@Composable
fun OfficesScreen(
    officesUiState: OfficesUiState,
    sharedViewModel: SharedViewModel,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (officesUiState) {
            is OfficesUiState.Loading -> LoadingScreen(modifier = modifier.fillMaxSize())
            is OfficesUiState.Success -> ResultScreen(
                officesUiState.offices,  sharedViewModel, modifier = modifier.fillMaxWidth()
            )
            is OfficesUiState.Error -> ErrorScreen(modifier = modifier.fillMaxSize())
        }
    }
}

@Composable
fun ResultScreen(offices: List<Office>, sharedViewModel: SharedViewModel, modifier: Modifier = Modifier) {
    val finland = LatLng(62.376038, 25.676941)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(finland, 5f)    }

    val markerColor by sharedViewModel.markerColor.collectAsState()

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
                snippet = office.address,
                icon = BitmapDescriptorFactory.defaultMarker(markerColor)
            )
        }
    }
}
