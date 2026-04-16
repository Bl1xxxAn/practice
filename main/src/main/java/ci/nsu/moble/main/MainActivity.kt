package ci.nsu.moble.main

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ci.nsu.moble.main.ui.theme.PracticeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PracticeTheme {
                ColorPickerScreen()
            }
        }
    }
}

private const val TAG = "ColorPickerApp"

/*
   Все ключи делаем в lowercase,
   чтобы поиск работал независимо от регистра
*/
private val colorsMap = mapOf(
    "red" to Color.Red,
    "orange" to Color(0xFFFFA500),
    "yellow" to Color.Yellow,
    "green" to Color.Green,
    "blue" to Color.Blue,
    "indigo" to Color(0xFF4B0082),
    "violet" to Color(0xFFEE82EE)
)

@Composable
fun ColorPickerScreen() {

    var userInput by remember { mutableStateOf("") }
    var buttonColor by remember { mutableStateOf(Color.Gray) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        OutlinedTextField(
            value = userInput,
            onValueChange = { userInput = it },
            label = { Text("Введите название цвета") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val color = colorsMap[userInput.lowercase().trim()]

                if (color != null) {
                    buttonColor = color
                    Log.d(TAG, "Цвет '$userInput' найден и применён")
                } else {
                    Log.e(TAG, "Цвет '$userInput' не найден в доступной палитре")
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = buttonColor)
        ) {
            Text(
                text = "Применить цвет",
                color = if (
                    buttonColor == Color.Yellow ||
                    buttonColor == Color(0xFFFFA500) ||
                    buttonColor == Color(0xFFEE82EE)
                ) Color.Black else Color.White
            )
        }

        Text("Доступная палитра цветов:")

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(colorsMap.toList()) { (name, color) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .background(color, RoundedCornerShape(8.dp))
                        .padding(start = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = name,
                        color = if (
                            color == Color.Yellow ||
                            color == Color(0xFFFFA500) ||
                            color == Color(0xFFEE82EE)
                        ) Color.Black else Color.White
                    )
                }
            }
        }
    }
}