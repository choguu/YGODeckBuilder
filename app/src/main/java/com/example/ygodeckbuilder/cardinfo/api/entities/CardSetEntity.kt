package com.example.ygodeckbuilder.cardinfo.api.entities

import com.example.ygodeckbuilder.cardinfo.database.entities.CardSetDbEntity
import com.example.ygodeckbuilder.cardinfo.entities.CardSet
import com.google.gson.annotations.SerializedName

data class CardSetEntity(
    @SerializedName("set_name") val name: String,
    @SerializedName("set_code") val code: String,
    @SerializedName("set_rarity") val rarity: String,
    @SerializedName("set_rarity_code") val rarityCode: String?,
    @SerializedName("set_price") val price: String
)

fun CardSetEntity.toDomainEntity() = CardSet(
    name = name,
    code = code,
    rarity = rarity,
    rarityCode = rarityCode,
    price = price,
)

fun CardSetEntity.toDbEntity(cardId: Long): CardSetDbEntity {
    return CardSetDbEntity(
        cardId = cardId,
        name = this.name,
        code = this.code,
        rarity = this.rarity,
        rarityCode = this.rarityCode,
        price = this.price
    )
}
