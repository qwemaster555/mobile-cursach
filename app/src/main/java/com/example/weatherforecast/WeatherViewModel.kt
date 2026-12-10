package com.example.weatherforecast

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class DayForecast(
    val day: String,
    val highC: Int,
    val lowC: Int,
    val summary: String,
)

data class WeatherUiState(
    val city: String = "Samara",
    val temperatureC: Int = 5,
    val summary: String = "Облачно",
    val humidity: Int = 72,
    val windMs: Int = 4,
    val week: List<DayForecast> = emptyList(),
)

class WeatherViewModel : ViewModel() {

    var uiState by mutableStateOf(seed())
        private set

    fun refresh() {
        uiState = seed(city = uiState.city, shift = (1..3).random())
    }

    fun setCity(name: String) {
        uiState = seed(city = name.ifBlank { "Samara" })
    }

    private fun seed(city: String = "Samara", shift: Int = 0): WeatherUiState {
        val base = 3 + shift
        return WeatherUiState(
            city = city,
            temperatureC = base,
            summary = if (base > 4) "Ясно" else "Облачно, прохладно",
            humidity = 65 + shift * 3,
            windMs = 3 + shift,
            week = listOf(
                DayForecast("Пн", base + 2, base - 3, "Облачно"),
                DayForecast("Вт", base + 1, base - 4, "Дождь"),
                DayForecast("Ср", base + 3, base - 2, "Переменная"),
                DayForecast("Чт", base, base - 5, "Ветрено"),
                DayForecast("Пт", base + 4, base - 1, "Ясно"),
            )
        )
    }
}