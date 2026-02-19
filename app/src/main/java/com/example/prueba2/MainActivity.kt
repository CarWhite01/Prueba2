package com.example.prueba2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.prueba2.ui.theme.Prueba2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val nombres: List<String> = listOf("k me v", "saka", "otro cat")
        setContent {
            Prueba2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->


                    Column(modifier = Modifier.padding(innerPadding)) {


                        for (nombre in nombres) {

                            Greeting(name = nombre)
                        }
                    }
                }
            }
        }
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Surface(
        color = MaterialTheme.colorScheme.primary,
        modifier = modifier.padding(vertical = 4.dp, horizontal = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)

                .fillMaxSize()
        ) {
            Text(text = "Hello $name!")
            Text(text = "otro gato")
        }
    }
}
        @Preview(showBackground = true)
        @Composable
        fun GreetingPreview() {
            Prueba2Theme {
                Greeting("Carlooooos")
            }
        }