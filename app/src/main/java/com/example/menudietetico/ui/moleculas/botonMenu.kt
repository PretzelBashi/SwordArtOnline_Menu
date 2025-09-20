package com.example.menudietetico.ui.moleculas

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.menudietetico.Greeting
import com.example.menudietetico.ui.theme.MenuDieteticoTheme

@Composable
fun botones_circulares(
    id: String,
    al_pulsar_boton: () -> Unit,
    modificador: Modifier = Modifier,
){
    Button(
        onClick = al_pulsar_boton,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Gray
        )) {
        Text(id)
    }
}

