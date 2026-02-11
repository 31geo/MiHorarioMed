package com.tantalean.mihorariomed.ui.screen

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.tantalean.mihorariomed.component.TimePickerDialog
import com.tantalean.mihorariomed.model.Toma
import com.tantalean.mihorariomed.state.TomaUiState

@Composable
fun FormScreen(
    uiState: TomaUiState,
    onSave: (Toma) -> Unit,
    onSuccess: () -> Unit,
    onClearError: () -> Unit,
    onClearSuccess: () -> Unit
) {
    val context = LocalContext.current
    var nombre by remember { mutableStateOf("") }
    var dosis by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }
    var frecuencia by remember { mutableStateOf("") }
    var notas by remember { mutableStateOf("") }
    var activo by remember { mutableStateOf(true) }
    var showTimePicker by remember { mutableStateOf(false) }

    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let {
            Toast.makeText(context, it, Toast.LENGTH_LONG).show()
            onClearError()
        }
    }

    LaunchedEffect(uiState.operationSuccess) {
        if (uiState.operationSuccess) {
            Toast.makeText(context, "Toma guardada exitosamente", Toast.LENGTH_SHORT).show()
            onClearSuccess()
            onSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Registrar nueva toma",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre del medicamento o vitaminas *") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = dosis,
            onValueChange = { dosis = it },
            label = { Text("Dosis *") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = { Text("Ej: 1 tableta, 5ml") }
        )

        OutlinedTextField(
            value = hora,
            onValueChange = {},
            label = { Text("Hora *") },
            modifier = Modifier.fillMaxWidth(),
            readOnly = true,
            singleLine = true,
            placeholder = { Text("HH:mm") },
            trailingIcon = {
                IconButton(onClick = { showTimePicker = true }) {
                    Icon(Icons.Filled.AccessTime, contentDescription = "Seleccionar hora")
                }
            }
        )

        OutlinedTextField(
            value = frecuencia,
            onValueChange = { frecuencia = it },
            label = { Text("Frecuencia") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = { Text("Ej: Diario, Cada 8 horas") }
        )

        OutlinedTextField(
            value = notas,
            onValueChange = { notas = it },
            label = { Text("Notas (opcional)") },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 3,
            placeholder = { Text("Ej: Tomar con comida") }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (activo) "Activo" else "Pausado",
                style = MaterialTheme.typography.bodyLarge
            )
            Switch(
                checked = activo,
                onCheckedChange = { activo = it }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (nombre.isBlank() || dosis.isBlank() || hora.isBlank()) {
                    Toast.makeText(
                        context,
                        "Nombre, dosis y hora son obligatorios",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@Button
                }
                onSave(
                    Toma(
                        nombre = nombre.trim(),
                        dosis = dosis.trim(),
                        hora = hora.trim(),
                        frecuencia = frecuencia.trim(),
                        notas = notas.trim(),
                        activo = activo
                    )
                )
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !uiState.isLoading
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp,
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text("Guardar")
        }
    }

    if (showTimePicker) {
        TimePickerDialog(
            onDismiss = { showTimePicker = false },
            onConfirm = { h, m ->
                hora = String.format("%02d:%02d", h, m)
                showTimePicker = false
            }
        )
    }
}
