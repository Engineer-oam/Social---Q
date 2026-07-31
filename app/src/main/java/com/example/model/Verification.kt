package com.example.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Verification(
    @SerialName("id") val id: String,
    @SerialName("user_id") val userId: String,
    @SerialName("status") val status: String = "pending", // pending, approved, rejected
    @SerialName("document_url") val documentUrl: String = ""
)
