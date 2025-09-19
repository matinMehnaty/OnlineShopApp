package com.example.onlineshopapp.repository.base

import java.util.Locale

open class baseRepository {
    protected fun prepareToken(token: String): String {
        var fixedToken = token
        if (!fixedToken.lowercase(Locale.getDefault()).startsWith("bearer")) {
            fixedToken = "Bearer $token"
        }
        return fixedToken
    }
}