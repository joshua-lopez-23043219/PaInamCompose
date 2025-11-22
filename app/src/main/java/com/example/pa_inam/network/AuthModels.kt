package com.example.pa_inam.network

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    @SerializedName("username") val username: String,
    @SerializedName("password") val password: String
)

data class LoginResponse(
    @SerializedName("access") val access: String,
    @SerializedName("refresh") val refresh: String?
)