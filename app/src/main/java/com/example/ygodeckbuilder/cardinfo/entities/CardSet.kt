package com.example.ygodeckbuilder.cardinfo.entities

data class CardSet(
    val name: String,
    val code: String,
    val rarity: String,
    val rarityCode: String?,
    val price: String
)
