package com.example.ygodeckbuilder.cardinfo.api.entities

import com.google.gson.annotations.SerializedName

data class CardInfoResponseEntity(
    @SerializedName("data") val data: List<CardDataEntity>
)
