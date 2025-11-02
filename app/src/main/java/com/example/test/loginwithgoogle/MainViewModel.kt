package com.example.test.loginwithgoogle

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.test.presentation.sign_in.GoogleAuthUiClient
import com.google.android.gms.auth.api.identity.Identity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val googleAuthUiClient = GoogleAuthUiClient(
        context = application.applicationContext,
        oneTapClient = Identity.getSignInClient(application.applicationContext)
    )

    private val _isReady = MutableStateFlow(false)
    val isReady = _isReady.asStateFlow()

    private val _isUserSignedIn = MutableStateFlow(false)
    val isUserSignedIn = _isUserSignedIn.asStateFlow()

    init {
        checkIfUserSignedIn()
    }

    private fun checkIfUserSignedIn() {
        viewModelScope.launch {
            val user = googleAuthUiClient.getSignedInUser()
            _isUserSignedIn.value = user != null
            _isReady.value = true // Splash can hide after check
        }
    }

    fun getGoogleAuthUiClient(): GoogleAuthUiClient = googleAuthUiClient
}
