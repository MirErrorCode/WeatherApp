package mir.errorcode.weatherapp

import androidx.compose.ui.graphics.Path

data class HourlyModel(
    val hour: String,
    val temp: Int,
    val picPath: String
)
