package com.example.mycompanyapp.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import android.graphics.Color

class SharedViewModel : ViewModel() {

    private val _markerColor = MutableStateFlow(BitmapDescriptorFactory.HUE_RED) // Default color red
    val markerColor: StateFlow<Float> = _markerColor

    fun setMarkerColor(newColor: Float) {
        _markerColor.value = newColor
    }
}