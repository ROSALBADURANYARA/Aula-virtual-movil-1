
package com.example.aulavirttualmovil1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aulavirttualmovil1.ui.theme.AulaVirttualMovil1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AulaVirttualMovil1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AulaVirtual()
                }
            }
        }
    }
}


@Composable
fun AulaVirtual() {
    val mensaje = "Bienvenido al Aula Virtual"

    Column(modifier = Modifier.padding(24.dp)) {

        Text(text = mensaje)
        Button(onClick = { }) {
            Text("Iniciar Sesión")
        }
    }
}
@Preview(showBackground = true)
@Composable
fun AulaVirtualPreview() {
    AulaVirttualMovil1Theme {
        AulaVirtual()
    }
}
