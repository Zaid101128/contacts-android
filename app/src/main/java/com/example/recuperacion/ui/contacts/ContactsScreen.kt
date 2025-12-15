package com.example.recuperacion.ui.contacts

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

import com.example.recuperacion.viewmodel.ContactViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactsScreen(viewModel: ContactViewModel, nav: NavController) {

    val contactsMap by viewModel.contacts.collectAsState(initial = emptyMap())
    var query by remember { mutableStateOf("") }

    val filteredMap = remember(contactsMap, query) {
        val q = query.trim().lowercase()
        if (q.isEmpty()) {
            contactsMap.toSortedMap()
        } else {
            contactsMap
                .mapValues { (_, list) ->
                    list.filter { c ->
                        c.name.lowercase().contains(q) ||
                                (c.email?.lowercase()?.contains(q) == true) ||
                                (c.phone?.contains(q) == true)
                    }.sortedBy { it.name }
                }
                .filterValues { it.isNotEmpty() }
                .toSortedMap()
        }
    }

    Scaffold(
        topBar = {
            Column {
                CenterAlignedTopAppBar(
                    title = { Text("Contactos") }
                )

                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    singleLine = true,
                    placeholder = { Text("Buscar por nombre, email o teléfono") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    trailingIcon = {
                        if (query.isNotBlank()) {
                            IconButton(onClick = { query = "" }) {
                                Icon(Icons.Filled.Close, contentDescription = "Limpiar")
                            }
                        }
                    }
                )
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { nav.navigate("add") }) {
                Icon(Icons.Filled.Add, contentDescription = "Agregar")
            }
        }
    ) { paddingValues ->

        LazyColumn(modifier = Modifier.padding(paddingValues)) {
            filteredMap.forEach { (letter, list) ->

                item {
                    Text(
                        text = letter.toString(),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }

                items(list) { contact ->
                    // 👇 IMPORTANTE: esto depende de tu ContactItem (ver opción A o B abajo)
                    ContactItem(
                        contact = contact,
                        onClick = { nav.navigate("detail/${contact.id}") }
                    )
                }
            }
        }
    }
}



