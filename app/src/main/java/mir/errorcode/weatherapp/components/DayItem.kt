package mir.errorcode.weatherapp.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import mir.errorcode.weatherapp.data.model.ForecastDay


@Composable
fun DayItem(day: ForecastDay, isSelected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp)
            .background(
                if (isSelected) Color.Black.copy(alpha = 0.1f) else Color.Transparent,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(day.date, color = Color.White, modifier = Modifier
            .weight(1f)
            .padding(start = 5.dp))
        Row(
            modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically
        ) {
            Text("${day.day.condition.text}", color = Color.White)
            Image(
                painter = rememberAsyncImagePainter("https:${day.day.condition.icon}"),
                contentDescription = null,
                modifier = Modifier.size(45.dp)
            )
        }

        Text("${day.day.maxtemp_c}° / ", color = Color.White)
        Text("${day.day.mintemp_c}°", color = Color.White, modifier = Modifier.padding(end = 5.dp))
    }
}