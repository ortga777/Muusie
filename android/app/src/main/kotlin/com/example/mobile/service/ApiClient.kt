package com.example.mobile.service

import android.content.Context
import com.example.mobile.service.AuthTokenStore
import com.squareup.okhttp3.OkHttpClient
import com.squareup.okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit


object ApiClient {
    private var retrofit: Retrofit? = null
    
    private const val BASE_URL = "http://10.0.2.2:8080/" // Para emulador Android
    private const val BASE_URL_DEVICE = "http://localhost:8080/" // Para dispositivo físico
    
    fun getRetrofit(context: Context, useLocalhost: Boolean = false): Retrofit {
        return retrofit ?: run {
            val baseUrl = if (useLocalhost) BASE_URL_DEVICE else BASE_URL
            
            val logging = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
            
            val tokenStore = AuthTokenStore(context)

            val httpClient = OkHttpClient.Builder()
                .addInterceptor(logging)
                .addInterceptor(BearerAuthInterceptor(tokenStore))
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build()

            Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(httpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .also { retrofit = it }
        }
    }

    
    fun getBackendApi(context: Context, useLocalhost: Boolean = false): BackendApi {
        return getRetrofit(context, useLocalhost).create(BackendApi::class.java)
    }
    
    fun reset() {
        retrofit = null
    }
}
