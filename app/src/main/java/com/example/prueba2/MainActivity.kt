package com.example.prueba2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import com.example.prueba2.ui.theme.Prueba2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            Prueba2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ContadorApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ContadorApp(modifier: Modifier = Modifier) {
    val nombres = listOf("otrousuario1", "otrousuario2", "otrousuario3")
    var count by remember { mutableStateOf(0) }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        for (nombre in nombres) {
            Text(text = "Hello $nombre!", modifier = Modifier.padding(8.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "El contador es: $count",
            color = Color.Blue,
            style = MaterialTheme.typography.headlineMedium
        )

        Button(onClick = { count++ }) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Aumentar contador")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Prueba2Theme {
        ContadorApp()
    }
}