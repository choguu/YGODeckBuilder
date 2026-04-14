package com.example.ygodeckbuilder.cardinfo.api.entities

import com.google.gson.annotations.SerializedName

data class CardInfoDatabaseVersionResponseEntity(
    @SerializedName("database_version") val version: String,
    @SerializedName("last_update") val lastUpdate: String
)