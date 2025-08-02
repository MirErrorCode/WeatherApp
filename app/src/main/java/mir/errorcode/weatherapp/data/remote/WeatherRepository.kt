package mir.errorcode.weatherapp.data.remote

import jakarta.inject.Inject
import mir.errorcode.weatherapp.data.model.CurrentWeatherResponse

class WeatherRepository @Inject constructor(
    private val api: WeatherApi
) {
    suspend fun getForecast(city: String): CurrentWeatherResponse {
        return api.getForecast(apiKey = "15d881b900a7482a9cf82628252606", city = city)
    }
}