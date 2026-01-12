package com.example.medidoresapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.medidoresapp.model.Medicion
import com.example.medidoresapp.viewmodel.MedicionViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroMedicionScreen(
    viewModel: MedicionViewModel,
    onGuardarClick: () -> Unit
) {

    // -------- ESTADO --------
    var valor by remember { mutableStateOf("") }
    var tipoSeleccionado by remember { mutableStateOf("AGUA") }

    var fechaSeleccionada by remember {
        mutableStateOf(System.currentTimeMillis())
    }

    var mostrarDatePicker by remember { mutableStateOf(false) }

    val datePickerState = rememberDatePickerState()

    // -------- UI --------
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Registro Medidor") })
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Valor del medidor
            OutlinedTextField(
                value = valor,
                onValueChange = { valor = it },
                label = { Text("Medidor") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            // Fecha (abre calendario)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        datePickerState.selectedDateMillis = fechaSeleccionada
                        mostrarDatePicker = true
                    }
            ) {
                OutlinedTextField(
                    value = formatFecha(fechaSeleccionada),
                    onValueChange = {},
                    label = { Text("Fecha") },
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth(),
                    trailingIcon = {
                        IconButton(
                            onClick = {
                                datePickerState.selectedDateMillis = fechaSeleccionada
                                mostrarDatePicker = true
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.CalendarToday,
                                contentDescription = "Seleccionar fecha"
                            )
                        }
                    }
                )

            }

            // Tipo
            Text("Medidor de:")

            listOf("AGUA", "LUZ", "GAS").forEach { tipo ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = tipoSeleccionado == tipo,
                        onClick = { tipoSeleccionado = tipo }
                    )
                    Text(tipo.lowercase().replaceFirstChar { it.uppercase() })
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Guardar
            Button(
                onClick = {
                    val valorDouble = valor.toDoubleOrNull()
                    if (valorDouble != null) {
                        val medicion = Medicion(
                            valor = valorDouble,
                            fecha = fechaSeleccionada,
                            tipo = tipoSeleccionado,
                            observacion = null
                        )
                        viewModel.agregarMedicion(medicion)
                        onGuardarClick()
                    }
                },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Registrar medición")
            }
        }

        // -------- DATE PICKER --------
        if (mostrarDatePicker) {
            DatePickerDialog(
                onDismissRequest = { mostrarDatePicker = false },
                confirmButton = {
                    TextButton(
                        onClick = {
                            datePickerState.selectedDateMillis?.let {
                                fechaSeleccionada = it
                            }
                            mostrarDatePicker = false
                        }
                    ) {
                        Text("Aceptar")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { mostrarDatePicker = false }) {
                        Text("Cancelar")
                    }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }
    }
}

// -------- FORMATEADOR DE FECHA --------
fun formatFecha(timestamp: Long): String {
    val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    return formatter.format(Date(timestamp))
}




