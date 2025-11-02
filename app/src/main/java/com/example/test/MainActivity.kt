package com.example.test

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.test.loginwithgoogle.Login
import com.example.test.loginwithgoogle.MainViewModel
import com.example.test.loginwithgoogle.setupAnimatedSplashScreen
import com.example.test.ui.theme.TestTheme

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<MainViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val splashScreen = installSplashScreen()
        setupAnimatedSplashScreen(splashScreen, viewModel)

        setContent {
            TestTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val isReady by viewModel.isReady.collectAsState()
                    val isUserSignedIn by viewModel.isUserSignedIn.collectAsState()

                    if (isReady) {
                        Login(
                            context = applicationContext,
                            startDestination = if (isUserSignedIn) "profile" else "sign_in",
                            googleAuthUiClient = viewModel.getGoogleAuthUiClient()
                        )
                    }
                }
            }
        }
    }
}
