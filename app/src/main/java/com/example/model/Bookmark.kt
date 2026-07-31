package com.example.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Bookmark(
    @SerialName("id") val id: String,
    @SerialName("user_id") val userId: String,
    @SerialName("item_id") val itemId: String, // Post ID or Reel ID
    @SerialName("item_type") val itemType: String, // "post" or "reel"
    @SerialName("created_at") val createdAt: String = ""
)
