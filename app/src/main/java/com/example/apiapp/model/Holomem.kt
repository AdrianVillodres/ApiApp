package com.example.apiapp.model
import com.google.gson.annotations.SerializedName

data class Holomem(
    @SerializedName("id")
    val id: String,
    @SerializedName("name")
    val name: String
    /*@SerializedName("image")
    val image: String*/
)
