package com.example.mycompanyapp.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Credentials(
    var login: String = "",
    var pwd: String = "",
    var remember: Boolean = false,
    val loginTime: String = ""
): Parcelable {
    fun isNotEmpty(): Boolean {
        return login.isNotEmpty() && pwd.isNotEmpty()
    }
}