package com.example.teamteachingpractice.data

import com.google.gson.annotations.SerializedName

data class Characters (
    @SerializedName (value = "name" ) val nombre: String,
    @SerializedName (value = "photo") val imagen: String
)