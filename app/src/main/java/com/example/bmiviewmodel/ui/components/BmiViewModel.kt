package com.example.bmiviewmodel.ui.components

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {

    var heightInput by mutableStateOf("")
        private set

    var weightInput by mutableStateOf("")
        private set

    val bmi: Double?
        get() {
            val h = heightInput.replace(',', '.').toDoubleOrNull()
            val w = weightInput.replace(',', '.').toDoubleOrNull()
            if (h == null || w == null || h <= 0.0) return null
            return w / (h * h)
        }

    fun onHeightChange(newValue: String) {
        heightInput = newValue
    }

    fun onWeightChange(newValue: String) {
        weightInput = newValue
    }
}
