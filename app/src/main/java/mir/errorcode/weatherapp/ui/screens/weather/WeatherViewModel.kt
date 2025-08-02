package mir.errorcode.weatherapp.ui.screens.weather

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import mir.errorcode.weatherapp.data.model.CurrentWeatherResponse
import mir.errorcode.weatherapp.data.remote.WeatherRepository
import javax.inject.Inject


@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val repository: WeatherRepository
) : ViewModel() {
    var weatherState by mutableStateOf<CurrentWeatherResponse?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    fun loadWeather(city: String = "Kyiv") {
        viewModelScope.launch {
            isLoading = true
            try {
                weatherState = repository.getForecast(city)
            } catch (e: Exception) {
                println("Problem in WeatherViewModel $e")
            }
            isLoading = false
        }
    }


    fun loadWeatherForCity(city: String) {
        viewModelScope.launch {
            isLoading = true
            try {
                weatherState = repository.getForecast(city)
            } catch (e: Exception) {
                println("Problem in loadWeatherForCity: $e")
            }
            isLoading = false
        }
    }
}

