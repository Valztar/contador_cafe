package com.moisesdiaz.contador_cafe


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.moisesdiaz.contador_cafe.ui.theme.Contador_cafeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Contador_cafeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Contador_cafeScreen()
                }
            }
        }
    }
}

// ── Composable con estado elevado ──
@Composable
fun Contador_cafeScreen() {
    var tazas by remember { mutableStateOf(0) }

    CafeContent(
        tazas = tazas,
        onAnadir = { tazas = tazas + 1 },
        onReiniciar = { tazas = 0 }
    )
}

@Composable
fun CafeContent(
    tazas: Int,
    onAnadir: () -> Unit,
    onReiniciar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Tazas: $tazas",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = onAnadir) {
            Text(text = "+ Añadir taza", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(onClick = onReiniciar) {
            Text(text = "Reiniciar", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (tazas >= 10) {
            Text(
                text = "¡Demasiada cafeína!",
                color = Color.Red,
                fontSize = 20.sp
            )
        }

        if (tazas > 10) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "⚠ Advertencia seria, para ya.",
                color = Color.Red,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}