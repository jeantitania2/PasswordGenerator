package com.example.passwordgenerator.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.passwordgenerator.PasswordDbHelper
import com.example.passwordgenerator.PasswordGenerator
import android.widget.Toast

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GeneratorScreen(
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    val dbHelper = remember { PasswordDbHelper(context.applicationContext) }
    var nombreContrasena by rememberSaveable { mutableStateOf("") }
    var longitudStr by rememberSaveable { mutableStateOf("") }
    var contrasenaGenerada by rememberSaveable { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Generar contraseña") },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver"
                    )
                }
            }
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = nombreContrasena,
                onValueChange = { nombreContrasena = it },
                label = { Text("Nombre de la contraseña") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = longitudStr,
                onValueChange = { newValue ->
                    if (newValue.isEmpty() || newValue.all { it.isDigit() }) {
                        longitudStr = newValue
                    }
                },
                label = { Text("Longitud (número)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Button(
                onClick = {
                    val longitud = longitudStr.toIntOrNull() ?: 12
                    val length = longitud.coerceIn(4, 64)
                    contrasenaGenerada = PasswordGenerator.generate(length)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Generar contraseña")
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = contrasenaGenerada,
                onValueChange = { },
                label = { Text("Contraseña generada") },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                singleLine = true
            )

            Button(
                onClick = {
                    if (nombreContrasena.isBlank()) {
                        Toast.makeText(context, "Escribe un nombre para la contraseña", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    if (contrasenaGenerada.isBlank()) {
                        Toast.makeText(context, "Genera una contraseña antes de guardar", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    val id = dbHelper.insertPassword(nombreContrasena.trim(), contrasenaGenerada)
                    if (id != -1L) {
                        Toast.makeText(context, "Contraseña guardada", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "Error al guardar", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar")
            }
        }
    }
}
