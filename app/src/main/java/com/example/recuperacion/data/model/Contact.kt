package com.example.recuperacion.data.model

import com.google.gson.annotations.SerializedName

data class Contact(
    val id: Int,
    var name: String,
    var email: String? = null,
    @SerializedName("image_url")
    var imageUrl: String,
    var phone: String? = null
)

