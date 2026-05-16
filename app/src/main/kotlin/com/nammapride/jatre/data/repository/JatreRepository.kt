package com.nammapride.jatre.data.repository

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.nammapride.jatre.data.api.JatreApi
import com.nammapride.jatre.data.models.*
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

object JatreRepository {
    private val json = Json { ignoreUnknownKeys = true; isLenient = true }

    private val client = OkHttpClient.Builder()
        .addInterceptor(HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY })
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(com.nammapride.jatre.BuildConfig.SERVER_URL)
        .client(client)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    private val api: JatreApi = retrofit.create(JatreApi::class.java)

    suspend fun register(email: String, password: String, name: String): Result<AuthResponse> =
        runCatching { api.register(AuthRequest(email, password, name)) }

    suspend fun login(email: String, password: String): Result<AuthResponse> =
        runCatching { api.login(AuthRequest(email, password)) }

    suspend fun getEvents(day: Int): Result<List<Event>> =
        runCatching { api.getEvents(day) }

    suspend fun getAlerts(): Result<List<Alert>> =
        runCatching { api.getAlerts() }

    suspend fun getLostFound(): Result<List<LostFoundPost>> =
        runCatching { api.getLostFound() }

    suspend fun getCultural(): Result<List<CulturalStory>> =
        runCatching { api.getCultural() }

    suspend fun getParking(): Result<ParkingResponse> =
        runCatching { api.getParking() }
}
