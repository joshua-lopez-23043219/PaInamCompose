package com.example.pa_inam.network
import android.content.Context
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.pa_inam.network.ReportesApi
import com.example.pa_inam.network.TokenManager


object RetrofitInstance {

    // IMPORTANTE: termina en /
    private const val BASE_URL = "http://TU_IP_PUBLICA_O_VM:8000/api/"

    // Cliente normal, SIN interceptor
    val apiReportes: ReportesApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ReportesApi::class.java)
    }
}
