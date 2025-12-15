package com.example.recuperacion.ui.add

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.recuperacion.data.model.Contact
import com.example.recuperacion.viewmodel.ContactViewModel
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddContactScreen(
    viewModel: ContactViewModel,
    nav: NavController
) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    // ✅ Validaciones
    val nameValid = name.trim().isNotEmpty()
    val phoneValid = phone.length == 10 && phone.all { it.isDigit() }
    val emailValid = email.isBlank() || email.contains("@")
    val canSave = nameValid && phoneValid && emailValid

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nuevo contacto") },
                navigationIcon = {
                    IconButton(onClick = { nav.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre") },
                isError = !nameValid && name.isNotEmpty(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = phone,
                onValueChange = {
                    if (it.length <= 10 && it.all { c -> c.isDigit() }) {
                        phone = it
                    }
                },
                label = { Text("Teléfono (10 dígitos)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = !phoneValid && phone.isNotEmpty(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email (opcional)") },
                isError = email.isNotBlank() && !email.contains("@")
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    viewModel.add(
                        Contact(
                            id = Random.nextInt(),
                            name = name.trim(),
                            email = email.trim(),
                            phone = phone,
                            imageUrl = "https://i.pravatar.cc/150?img=${Random.nextInt(1, 70)}"
                        )
                    )
                    nav.popBackStack()
                },
                enabled = canSave,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar")
            }
        }
    }
}


