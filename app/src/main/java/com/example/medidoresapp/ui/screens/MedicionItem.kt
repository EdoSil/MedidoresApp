package com.example.medidoresapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.medidoresapp.ui.theme.MedidoresAPPTheme


@Composable
fun MedicionItem(
    tipo: String,
    valor: String,
    fecha: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Ícono según tipo
            Icon(imageVector = iconoPorTipo(tipo),
                 contentDescription = tipo,
                 modifier = Modifier
                 .size(20.dp)
                 .padding(end = 8.dp)
            )

            Text(
                text = tipo,
                modifier = Modifier.weight(1f)
            )

            Text(
                text = valor,
                modifier = Modifier.weight(1f)
            )

            Text(
                text = fecha,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.End
            )
        }
    }
}

fun iconoPorTipo(tipo: String): ImageVector {
    return when (tipo.uppercase()) {
        "AGUA" -> Icons.Filled.WaterDrop
        "LUZ" -> Icons.Filled.Bolt
        "GAS" -> Icons.Filled.LocalFireDepartment
        else -> Icons.Filled.WaterDrop
    }
}

@Preview(showBackground = true)
@Composable
fun MedicionItemMultiplePreview() {
    MedidoresAPPTheme {
        Column {
            MedicionItem(
                tipo = "AGUA",
                valor = "1900",
                fecha = "2024-01-13"
            )

        }
    }
}

