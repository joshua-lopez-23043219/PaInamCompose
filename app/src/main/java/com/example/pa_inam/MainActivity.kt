package com.example.pa_inam

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import com.example.pa_inam.Composables.LoginScreen
import com.example.pa_inam.Composables.MenuPrincipalScreen
import com.example.pa_inam.ui.theme.PAINAMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PAINAMTheme {

                var showMenu by remember { mutableStateOf(false) }
                var userName by remember { mutableStateOf("Usuari1") }
                var userEmail by remember { mutableStateOf("useradmin3@gmail.com") }

                if (showMenu) {

                    MenuPrincipalScreen(
                        userName = userName,
                        userEmail = userEmail,
                        onLogout = {
                            Toast.makeText(this, "Cerrando sesión", Toast.LENGTH_SHORT).show()
                            showMenu = false   // vuelve al login
                        }
                    )
                } else {

                    LoginScreen(
                        onLogin = { user, pass, remember ->
                            Toast.makeText(
                                this,
                                "Login con $user / $pass (remember=$remember)",
                                Toast.LENGTH_SHORT
                            ).show()

                            // 👉 Aquí validar contra tu backend ASP.NET
                            // Si es correcto:
                            showMenu = true
                        },
                        onRegister = {
                            Toast.makeText(this, "Ir a registro", Toast.LENGTH_SHORT).show()
                        },
                        onForgotPassword = {
                            Toast.makeText(this, "Olvidó contraseña", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }
        }
    }

}
