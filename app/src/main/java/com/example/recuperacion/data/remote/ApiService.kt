package com.example.recuperacion.data.remote

import com.example.recuperacion.data.model.Contact
import retrofit2.http.GET

interface ApiService {
    @GET("contacts")
    suspend fun getContacts(): List<Contact>
}
