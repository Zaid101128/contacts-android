package com.example.recuperacion.ui.detail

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditContactScreen(viewModel: ContactViewModel, nav: NavController, contactId: Int) {

    val contact = viewModel.getById(contactId)

    if (contact == null) {
        nav.popBackStack()
        return
    }

    var name by remember { mutableStateOf(contact.name) }
    var phone by remember { mutableStateOf(contact.phone ?: "") }
    var email by remember { mutableStateOf(contact.email ?: "") }

    val nameValid = name.trim().isNotEmpty()
    val phoneValid = phone.length == 10 && phone.all { it.isDigit() }
    val emailValid = email.isBlank() || email.contains("@")
    val canSave = nameValid && phoneValid && emailValid

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Editar contacto") },
                navigationIcon = {
                    IconButton(onClick = { nav.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre") },
                singleLine = true,
                isError = !nameValid && name.isNotEmpty(),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = phone,
                onValueChange = { newValue ->
                    val digitsOnly = newValue.filter { it.isDigit() }
                    phone = digitsOnly.take(10)
                },
                label = { Text("Teléfono (10 dígitos)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = phone.isNotEmpty() && !phoneValid,
                supportingText = { Text("${phone.length}/10") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it.trim() },
                label = { Text("Email") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                isError = email.isNotEmpty() && !emailValid,
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    viewModel.update(
                        Contact(
                            id = contact.id,
                            name = name.trim(),
                            email = email.trim(),
                            phone = phone,
                            imageUrl = contact.imageUrl
                        )
                    )
                    nav.popBackStack()
                },
                enabled = canSave,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar cambios")
            }
        }
    }
}


