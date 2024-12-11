package com.example.mycompanyapp.ui.viewmodels

import androidx.lifecycle.ViewModel
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class SharedViewModel : ViewModel() {

    private val _markerColor = MutableStateFlow(BitmapDescriptorFactory.HUE_RED) // Default color red
    val markerColor: StateFlow<Float> = _markerColor

    fun setMarkerColor(newColor: Float) {
        _markerColor.value = newColor
    }
}