package com.example.pa_inam.network

import android.content.Context

private const val PREFS_NAME = "auth_prefs"
private const val KEY_TOKEN = "jwt_token"


class TokenManager(private val context: Context) {

     private val prefs = context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)

    fun saveToken(context: Context, token: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_TOKEN, token).apply()
    }

     fun getToken(): String? {
         return prefs.getString("jwt_token", null)
     }

     fun clearToken() {
         prefs.edit().clear().apply()
     }
}