package com.example.tarea1


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// 🔹 Enum para distinguir tipo de transacción
enum class TipoTransaccion {
    GASTO, INGRESO
}

// 🔹 Clase de datos para la transacción
data class Transaccion(
    val titulo: String,
    val fecha: String,
    val monto: Double,
    val tipo: TipoTransaccion
)

// 🔹 Colores personalizados
val AzulGasto = Color(0xFF1976D2)
val VerdeIngreso = Color(0xFF388E3C)

// 🔹 Tema simple dentro del mismo archivo
@Composable
fun ActividadTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(),
        typography = Typography(),
        content = content
    )
}

// 🔹 Composable para mostrar una sola transacción
@Composable
fun ItemTransaccion(transaccion: Transaccion) {
    val colorTexto = when (transaccion.tipo) {
        TipoTransaccion.GASTO -> AzulGasto
        TipoTransaccion.INGRESO -> VerdeIngreso
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = transaccion.titulo,
                    style = MaterialTheme.typography.titleMedium,
                    color = colorTexto
                )
                Text(
                    text = transaccion.fecha,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
            Text(
                text = "S/ " + String.format("%.2f", transaccion.monto),
                style = MaterialTheme.typography.titleMedium,
                color = colorTexto
            )
        }
    }
}

// 🔹 Composable para mostrar lista completa
@Composable
fun ListaTransacciones(transacciones: List<Transaccion>) {
    LazyColumn {
        items(transacciones) { transaccion ->
            ItemTransaccion(transaccion)
        }
    }
}

// 🔹 Pantalla principal con datos de prueba
@Composable
fun MainScreen() {
    val transacciones = listOf(
        Transaccion("Sueldo", "25/08/2025", 2500.0, TipoTransaccion.INGRESO),
        Transaccion("Supermercado", "24/08/2025", 150.0, TipoTransaccion.GASTO),
        Transaccion("Venta online", "23/08/2025", 300.0, TipoTransaccion.INGRESO),
        Transaccion("Transporte", "22/08/2025", 50.0, TipoTransaccion.GASTO),
        Transaccion("Freelance", "21/08/2025", 800.0, TipoTransaccion.INGRESO),
    )

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // 🔹 Título en lugar del TopAppBar
            Text(
                text = "Mis Transacciones",
                style = MaterialTheme.typography.titleLarge,
                color = Color.Black,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )

            // 🔹 Lista de transacciones
            ListaTransacciones(transacciones)
        }
    }
}

// 🔹 Actividad principal
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ActividadTheme {
                MainScreen()
            }
        }
    }
}

// 🔹 Preview para Compose
@Preview(showBackground = true)
@Composable
fun PreviewMainScreen() {
    ActividadTheme {
        MainScreen()
    }
}
