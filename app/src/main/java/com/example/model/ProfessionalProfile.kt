package com.example.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProfessionalProfile(
    @SerialName("id") val id: String,
    @SerialName("user_id") val userId: String,
    @SerialName("industry") val industry: String = "",
    @SerialName("experience_years") val experienceYears: Int = 0,
    @SerialName("education") val education: String = "",
    @SerialName("skills") val skills: String = "",
    @SerialName("portfolio_url") val portfolioUrl: String = ""
)
