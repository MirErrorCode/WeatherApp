package mir.errorcode.weatherapp.ui.screens.weather

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import mir.errorcode.weatherapp.R
import mir.errorcode.weatherapp.components.CityButton
import mir.errorcode.weatherapp.components.CustomCityDialog
import mir.errorcode.weatherapp.components.DayItem
import mir.errorcode.weatherapp.components.HourItem
import mir.errorcode.weatherapp.components.WeatherDetailsItem

@Preview
@Composable
fun WeatherScreen(viewModel: WeatherViewModel = hiltViewModel()) {

    val state = viewModel.weatherState
    var selectedDayIndex by remember { mutableStateOf(0) }
    val selectedDay = state?.forecast?.forecastday?.getOrNull(selectedDayIndex)

    var showDialog by remember { mutableStateOf(false) }
    var cityInput by remember { mutableStateOf("") }



    LaunchedEffect(Unit) {
        viewModel.loadWeather()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color("#59469d".toColorInt()),
                        Color("#643d67".toColorInt())
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    Spacer(modifier = Modifier.height(48.dp))
                    CityButton(
                        cityName = state?.location?.name ?: "Kyiv",
                        onClick = {
                            cityInput = state?.location?.name ?: ""
                            showDialog = true
                        }
                    )

                    if (showDialog) {
                        CustomCityDialog(
                            cityInput = cityInput,
                            onInputChange = { cityInput = it },
                            onConfirm = {
                                if (cityInput.isNotBlank()) {
                                    viewModel.loadWeatherForCity(cityInput.trim())
                                    showDialog = false
                                }
                            },
                            onDismiss = { showDialog = false }
                        )
                    }
                    val isToday = selectedDayIndex == 0
                    Text(
                        text = if (isToday) state?.location?.localtime
                            ?: "--" else selectedDay?.date ?: "--",
                        fontSize = 19.sp,
                        color = Color.White,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        textAlign = TextAlign.Center
                    )
                    Image(
                        painter = rememberAsyncImagePainter("https:${selectedDay?.day?.condition?.icon}"),
                        contentDescription = null,
                        modifier = Modifier
                            .size(150.dp)
                            .padding(top = 5.dp)
                    )
                    Text(
                        text = selectedDay?.day?.condition?.text ?: "Loading...",
                        fontSize = 22.sp,
                        color = Color.White,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp),
                        textAlign = TextAlign.Center
                    )


                    if (isToday) {
                        Text(
                            text = "${state?.current?.temp_c?.toInt() ?: "--"}°",
                            fontSize = 63.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp, start = 15.dp),
                            textAlign = TextAlign.Center
                        )
                    }

                    Text(
                        text = "H: ${selectedDay?.day?.maxtemp_c?.toInt() ?: "--"} L: ${selectedDay?.day?.mintemp_c?.toInt() ?: "--"} ",
                        fontSize = 16.sp,
                        color = Color.White,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        textAlign = TextAlign.Center
                    )


                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 16.dp)
                            .background(
                                color = colorResource(id = R.color.purple),
                                shape = RoundedCornerShape(25.dp)
                            )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(110.dp)
                                .padding(horizontal = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            WeatherDetailsItem(
                                icon = R.drawable.rain,
                                value = "${selectedDay?.day?.daily_chance_of_rain ?: "--"}%",
                                label = "Rain"
                            )

                            WeatherDetailsItem(
                                icon = R.drawable.wind,
                                value = "${if (isToday) state?.current?.wind_kph?.toInt() else selectedDay?.day?.maxwind_kph?.toInt() ?: "--"} km/h",
                                label = "Wind Speed"
                            )

                            WeatherDetailsItem(
                                icon = R.drawable.humidity,
                                value = "${if (isToday) state?.current?.humidity else selectedDay?.day?.avghumidity ?: "--"}%",
                                label = "Humidity"
                            )
                        }

                    }

                    Text(
                        text = if (isToday) "Today" else selectedDay?.date ?: "--",
                        fontSize = 20.sp,
                        color = Color.White,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp, vertical = 8.dp)
                    )
                }

                val currentTime = state?.location?.localtime ?: ""
                val allHours = selectedDay?.hour ?: emptyList()
                val upcomingHours = if (selectedDayIndex == 0) {
                    allHours.filter { hour -> hour.time >= currentTime }
                } else {
                    allHours
                }

                item {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {

                        items(upcomingHours) { hour ->
                            HourItem(hour = hour)
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Future",
                            fontSize = 20.sp,
                            color = Color.White,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                itemsIndexed(state?.forecast?.forecastday ?: emptyList()) { index, day ->
                    DayItem(
                        day = day,
                        isSelected = index == selectedDayIndex,
                        onClick = { selectedDayIndex = index }
                    )
                }
            }
        }

    }
}