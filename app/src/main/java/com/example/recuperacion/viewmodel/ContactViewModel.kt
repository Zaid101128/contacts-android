package com.example.recuperacion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recuperacion.data.model.Contact
import com.example.recuperacion.data.repository.ContactRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ContactViewModel : ViewModel() {

    private val repository = ContactRepository()

    private val _raw = MutableStateFlow<List<Contact>>(emptyList())
    private val _error = MutableStateFlow<String?>(null)

    val error: StateFlow<String?> = _error

    // ✅ Lista agrupada por letra A..Z
    val contacts: StateFlow<Map<Char, List<Contact>>> =
        _raw.map { list ->
            list.sortedBy { it.name.trim().lowercase() }
                .groupBy { c -> c.name.trim().firstOrNull()?.uppercaseChar() ?: '#' }
        }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyMap())

    init {
        refresh()
    }

    // ✅ Recargar contactos desde API
    fun refresh() {
        viewModelScope.launch {
            try {
                _error.value = null
                _raw.value = repository.getContacts()
            } catch (e: Exception) {
                _error.value = e.message ?: "Error cargando contactos"
                _raw.value = emptyList()
            }
        }
    }

    // ✅ CRUD local (UI)
    fun add(contact: Contact) {
        _raw.value = _raw.value + contact
    }

    fun delete(contact: Contact) {
        _raw.value = _raw.value - contact
    }

    fun deleteById(id: Int) {
        _raw.value = _raw.value.filterNot { it.id == id }
    }

    fun update(updated: Contact) {
        _raw.value = _raw.value.map { if (it.id == updated.id) updated else it }
    }

    // ✅ Buscar contacto por ID (para pantalla detalle/editar)
    fun getById(id: Int): Contact? = _raw.value.firstOrNull { it.id == id }
}


