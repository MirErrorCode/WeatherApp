package mir.errorcode.weatherapp.data.model


data class CurrentWeatherResponse(
    val location: Location,
    val current: Current,
    val forecast: Forecast

)


data class Location(val name: String, val localtime: String)

data class Current(
    val temp_c: Double,
    val condition: Condition,
    val wind_kph: Float,
    val humidity: Int,
)

data class Condition(val text: String, val icon: String)

data class Forecast(val forecastday: List<ForecastDay>)

data class ForecastDay(
    val date: String,
    val day: Day,
    val hour: List<Hour>,
)

data class Day(
    val maxtemp_c: Double,
    val mintemp_c: Double,
    val condition: Condition,
    val daily_chance_of_rain: Int,
    val maxwind_kph: Double,
    val avghumidity: Int

)

data class Hour(
    val time: String,
    val temp_c: Double,
    val condition: Condition
)