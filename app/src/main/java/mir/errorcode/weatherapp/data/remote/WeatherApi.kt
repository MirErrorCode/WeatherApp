package mir.errorcode.weatherapp.data.remote

import mir.errorcode.weatherapp.data.model.CurrentWeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET("forecast.json")
    suspend fun getForecast(
        @Query("key") apiKey: String,
        @Query("q") city: String,
        @Query("days") days: Int = 3
    ): CurrentWeatherResponse

}