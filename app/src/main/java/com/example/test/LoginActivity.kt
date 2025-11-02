package com.example.test

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : ComponentActivity() {
    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LoginFlowScreen(this, auth) }
    }
}

@Composable
fun LoginFlowScreen(activity: Activity, auth: FirebaseAuth) {
    var currentScreen by remember { mutableStateOf("signin") } // "signin" or "signup"

    when (currentScreen) {
        "signin" -> SignInScreen(
            onNavigateToSignUp = { currentScreen = "signup" },
            onSignInSuccess = {
                activity.startActivity(Intent(activity, MainActivity::class.java))
                activity.finish()
            },
            auth = auth
        )

        "signup" -> SignUpScreen(
            onNavigateToSignIn = { currentScreen = "signin" },
            onSignUpSuccess = {
                activity.startActivity(Intent(activity, MainActivity::class.java))
                activity.finish()
            },
            auth = auth
        )
    }
}
