package com.example.recuperacion.data.repository

import com.example.recuperacion.data.model.Contact
import com.example.recuperacion.data.remote.RetrofitInstance

class ContactRepository {

    suspend fun getContacts(): List<Contact> {
        return RetrofitInstance.api.getContacts()
    }
}
