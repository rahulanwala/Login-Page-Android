package com.example.test

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
    var currentScreen by remember { mutableStateOf("login") } // "login" or "otp"
    var verificationId by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    when (currentScreen) {
        "login" -> LoginScreen(
            activity = activity,
            onCodeSent = { verId, phoneNum ->
                verificationId = verId
                phone = phoneNum
                currentScreen = "otp"
            },
            auth
        )

        "otp" -> OtpScreen(
            verificationId = verificationId,
            phone = phone,
            onVerified = {
                activity.startActivity(Intent(activity, MainActivity::class.java))
                activity.finish()
            },
            auth
        )
    }
}
