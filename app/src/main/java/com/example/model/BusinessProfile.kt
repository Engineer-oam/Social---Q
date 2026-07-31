package com.example.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BusinessProfile(
    @SerialName("id") val id: String,
    @SerialName("user_id") val userId: String,
    @SerialName("business_name") val businessName: String = "",
    @SerialName("category") val category: String = "",
    @SerialName("website") val website: String = "",
    @SerialName("business_email") val businessEmail: String = "",
    @SerialName("phone") val phone: String = "",
    @SerialName("address") val address: String = "",
    @SerialName("working_hours") val workingHours: String = ""
)
