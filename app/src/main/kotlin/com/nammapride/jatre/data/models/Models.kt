package com.nammapride.jatre.data.models

import kotlinx.serialization.Serializable

@Serializable
data class AuthRequest(val email: String, val password: String, val name: String = "")

@Serializable
data class AuthResponse(val token: String, val name: String)

@Serializable
data class Event(
    val time: String,
    val name: String,
    val location: String,
    val status: String,
    val category: String,
)

@Serializable
data class Alert(
    val type: String,
    val title: String,
    val body: String,
    val time: String,
    val icon: String,
)

@Serializable
data class LostFoundPost(
    val type: String,
    val item: String,
    val desc: String,
    val contact: String,
    val resolved: Boolean,
    val time: String,
    val emoji: String,
)

@Serializable
data class CulturalStory(
    val title: String,
    val category: String,
    val emoji: String,
    val summary: String,
    val body: String,
)

@Serializable
data class ParkingZone(
    val zone: String,
    val capacity: Int,
    val used: Int,
    val location: String,
)

@Serializable
data class EmergencyContact(
    val role: String,
    val number: String,
    val icon: String,
)

@Serializable
data class ParkingResponse(
    val zones: List<ParkingZone>,
    val emergencyContacts: List<EmergencyContact>,
)
