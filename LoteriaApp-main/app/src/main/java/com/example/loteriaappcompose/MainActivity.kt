package com.example.loteriaappcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.loteriaappcompose.ui.theme.LoteriaAppComposeTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoteriaAppComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LoteriaScreen()
                }
            }
        }
    }
}

@Composable
fun LoteriaScreen() {
    var numeros by remember { mutableStateOf(emptyList<Int>()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "🎲 Loteria",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1565C0)
        )

        Divider(
            modifier = Modifier
                .padding(top = 8.dp, bottom = 24.dp)
                .height(2.dp)
                .width(120.dp),
            color = Color(0xFF1565C0)
        )

        AnimatedContent(
            targetState = numeros,
            label = "Números sorteados"
        ) { numerosSorteados ->
            if (numerosSorteados.isNotEmpty()) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(numerosSorteados) { numero ->
                        NumeroBola(numero = numero)
                    }
                }
            } else {
                Text(
                    text = "Clique em Sortear para gerar números",
                    modifier = Modifier.padding(8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = { numeros = sortearNumeros(6, 1, 60) }, // Fixo em 6 números
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
            ) {
                Text(
                    text = "Sortear",
                    fontSize = 18.sp,
                    color = Color.White
                )
            }

            OutlinedButton(
                onClick = { numeros = emptyList() },
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Limpar", fontSize = 18.sp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (numeros.isNotEmpty()) {
            Text(
                text = "Total: ${numeros.size} números sorteados",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun NumeroBola(numero: Int) {
    Surface(
        modifier = Modifier.size(56.dp),
        shape = CircleShape,
        color = Color(0xFFBA68C8), // roxo
        tonalElevation = 4.dp,
        shadowElevation = 4.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = numero.toString(),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}


fun sortearNumeros(qtd: Int, min: Int, max: Int): List<Int> {
    require(qtd in 1..(max - min + 1)) { "Quantidade inválida para o intervalo" }
    val resultado = mutableSetOf<Int>()
    while (resultado.size < qtd) {
        resultado.add(Random.nextInt(min, max + 1))
    }
    return resultado.sorted()
}

@Preview(showBackground = true)
@Composable
fun LoteriaPreview() {
    LoteriaAppComposeTheme {
        LoteriaScreen()
    }
}
