package com.example.prostore.view.prostore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await


sealed interface LoginUiState {
    object Idle : LoginUiState
    object Loading : LoginUiState
    object Success : LoginUiState
    data class Error(val message: String) : LoginUiState
}


class LoginViewModel : ViewModel() {
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)

    val uiState = _uiState.asStateFlow()

    fun createUser(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = LoginUiState.Error("Email y contraseña no pueden estar vacíos")
            return
        }

        _uiState.value = LoginUiState.Loading

        viewModelScope.launch {
            try {
                auth.createUserWithEmailAndPassword(email, password).await()
                _uiState.value = LoginUiState.Success

            } catch (e: FirebaseAuthException) {
                val errorMessage = when (e.errorCode) {
                    "ERROR_EMAIL_ALREADY_IN_USE" -> "El email ya está en uso."
                    "ERROR_WEAK_PASSWORD" -> "La contraseña debe tener al menos 6 caracteres."
                    "ERROR_INVALID_EMAIL" -> "El formato del email es incorrecto."
                    else -> "Error desconocido: ${e.message}"
                }
                _uiState.value = LoginUiState.Error(errorMessage)
            } catch (e: Exception) {
                _uiState.value = LoginUiState.Error("Ocurrió un error inesperado: ${e.message}")
            }
        }
    }

    fun resetState() {
        _uiState.value = LoginUiState.Idle
    }

    fun signInUser(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = LoginUiState.Error("Email y contraseña no pueden estar vacíos")
            return
        }

        _uiState.value = LoginUiState.Loading

        viewModelScope.launch {
            try {
                auth.signInWithEmailAndPassword(email, password).await()
                _uiState.value = LoginUiState.Success

            } catch (e: FirebaseAuthException) {
                val errorMessage = when (e.errorCode) {
                    "ERROR_INVALID_CREDENTIAL", "ERROR_WRONG_PASSWORD", "ERROR_USER_NOT_FOUND" ->
                        "Email o contraseña incorrectos."
                    else -> "Error desconocido: ${e.message}"
                }
                _uiState.value = LoginUiState.Error(errorMessage)

            } catch (e: Exception) {
                _uiState.value = LoginUiState.Error("Ocurrió un error inesperado: ${e.message}")
            }
        }
    }
}

