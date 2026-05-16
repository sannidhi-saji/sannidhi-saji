package com.nammapride.jatre.data.api

import com.nammapride.jatre.data.models.*
import retrofit2.http.*

interface JatreApi {
    @POST("auth/register")
    suspend fun register(@Body request: AuthRequest): AuthResponse

    @POST("auth/login")
    suspend fun login(@Body request: AuthRequest): AuthResponse

    @GET("api/events")
    suspend fun getEvents(@Query("day") day: Int): List<Event>

    @GET("api/alerts")
    suspend fun getAlerts(): List<Alert>

    @GET("api/lostfound")
    suspend fun getLostFound(): List<LostFoundPost>

    @GET("api/cultural")
    suspend fun getCultural(): List<CulturalStory>

    @GET("api/parking")
    suspend fun getParking(): ParkingResponse
}
