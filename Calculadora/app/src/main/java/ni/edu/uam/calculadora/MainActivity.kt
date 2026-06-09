package ni.edu.uam.calculadora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PantallaCalculadora()
                }
            }
        }
    }
}

@Composable
fun PantallaCalculadora() {
    val calculadora = remember { Calculadora() }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = { resultado = calculadora.sumar(5, 3).toString() },
            modifier = Modifier.testTag("botonSumar")
        ) {
            Text("Calcular")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { resultado = calculadora.restar(10, 4).toString() },
            modifier = Modifier.testTag("botonRestar")
        ) {
            Text("Restar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = resultado,
            modifier = Modifier.testTag("resultado")
        )
    }
}