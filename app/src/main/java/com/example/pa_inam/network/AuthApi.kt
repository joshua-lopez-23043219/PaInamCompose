package com.example.pa_inam.network


import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("api/token/")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    companion object {
        fun create(): AuthApi {
            return Retrofit.Builder()
                .baseUrl("http://TU_IP_PUBLICA_O_VM:8000/")   // ← CAMBIA ESTO
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(AuthApi::class.java)
        }
    }
}