package mx.upiicsa.ipn.practica_5.ui.screens

import android.widget.CalendarView
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import java.util.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.draw.clip
import androidx.navigation.NavHostController
import mx.upiicsa.ipn.practica_5.ui.theme.*

@Composable
fun ScheduleScreen(navController: NavHostController) {
    var selectedDate by remember { mutableStateOf(Calendar.getInstance().timeInMillis) }
    val hours = listOf("09:00 a.m.", "10:00 a.m.", "11:00 a.m.", "12:00 p.m.", "01:00 p.m.", "02:00 p.m.", "03:00 p.m.", "04:00 p.m.", "05:00 p.m.")
    var selectedHourIndex by remember { mutableStateOf(6) }

    Column(
        modifier = Modifier.fillMaxSize().background(DarkBackground).padding(16.dp)
    ) {
        Text(text = "Fecha", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = White, modifier = Modifier.padding(vertical = 8.dp))

        Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(DarkSurface).padding(8.dp)) {
            AndroidView(
                factory = { ctx ->
                    CalendarView(ctx).apply {
                        date = selectedDate
                        setOnDateChangeListener { _, year, month, dayOfMonth ->
                            val cal = Calendar.getInstance()
                            cal.set(year, month, dayOfMonth, 0, 0, 0)
                            selectedDate = cal.timeInMillis
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(280.dp)
            )
        }

        Spacer(modifier = Modifier.height(18.dp))
        Text(text = "Hora", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = White, modifier = Modifier.padding(vertical = 8.dp))

        Box(modifier = Modifier.fillMaxWidth().height(90.dp).clip(RoundedCornerShape(20.dp)).background(DarkSurface), contentAlignment = Alignment.Center) {
            Text(text = hours.getOrElse(selectedHourIndex) { "03:00 p.m." }, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = White)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            hours.chunked(4).forEach { rowItems ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    rowItems.forEach { hour ->
                        val index = hours.indexOf(hour)
                        Box(
                            modifier = Modifier.weight(1f).height(44.dp).clip(RoundedCornerShape(12.dp))
                                .background(if (index == selectedHourIndex) PrimaryBlue else DarkSurface)
                                .clickable { selectedHourIndex = index },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = hour, color = if (index == selectedHourIndex) Color.White else GrayText, fontSize = 14.sp)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { navController.navigate("inicio") },
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text(text = "Aceptar", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }

        Text(text = "© 2025 TechFix Inc.", fontSize = 12.sp, color = GrayText, modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 10.dp))
    }
}