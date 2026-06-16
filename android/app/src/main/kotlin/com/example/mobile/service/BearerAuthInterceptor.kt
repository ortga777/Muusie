package com.example.mobile.service

import android.content.Context
import android.content.Intent
import okhttp3.Interceptor
import okhttp3.Response

class BearerAuthInterceptor(
    private val tokenStore: AuthTokenStore,
    private val context: Context
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        val token = tokenStore.getToken()

        val requestWithAuth = if (!token.isNullOrBlank()) {
            original.newBuilder()
                .header("Authorization", "Bearer $token")
                .build()
        } else {
            original
        }

        val response = chain.proceed(requestWithAuth)

        if (response.code == 401 || response.code == 403) {
            // Token inválido/expirado: limpa e volta para a tela de login
            tokenStore.clear()
            val intent = Intent(context, com.example.mobile.MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        }

        return response
    }
}



