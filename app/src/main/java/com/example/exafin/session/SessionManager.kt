package com.example.exafin.session

import android.net.Uri

data class UserSession(
    val nombre: String,
    val edad: Int,
    val tarjeta: String,
    val fotoUri: Uri?
)

object SessionManager {
    var currentUser: UserSession? = null
}
