package mir.errorcode.weatherapp.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import mir.errorcode.weatherapp.R
import mir.errorcode.weatherapp.data.model.Hour


@Composable
fun HourItem(hour: Hour) {
    Column(
        modifier = Modifier
            .width(90.dp)
            .background(colorResource(id = R.color.purple), shape = RoundedCornerShape(8.dp))
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = hour.time.takeLast(5), color = Color.White)
        Image(
            painter = rememberAsyncImagePainter("https:${hour.condition.icon}"),
            contentDescription = null,
            modifier = Modifier.size(45.dp)
        )
        Text(text = "${hour.temp_c}°", color = Color.White)
    }

}