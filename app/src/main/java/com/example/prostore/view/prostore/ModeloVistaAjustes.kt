package com.example.prostore.view.prostore

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth

class ModeloVistaAjustes : ViewModel() {

    private val auth = FirebaseAuth.getInstance()

    fun cerrarSesion() {
        auth.signOut()
    }
}