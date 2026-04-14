package com.example.ygodeckbuilder.cardinfo.api.entities

import com.example.ygodeckbuilder.cardinfo.database.entities.CardImageDbEntity
import com.example.ygodeckbuilder.cardinfo.entities.CardImage
import com.google.gson.annotations.SerializedName

data class CardImageEntity(
    @SerializedName("id") val id: Long,
    @SerializedName("image_url") val url: String,
    @SerializedName("image_url_small") val smallUrl: String,
    @SerializedName("image_url_cropped") val croppedUrl: String
)

fun CardImageEntity.toDomainEntity() = CardImage(
    id = id,
    url = url,
    smallUrl = smallUrl,
    croppedUrl = croppedUrl,
)

fun CardImageEntity.toDbEntity(cardId: Long): CardImageDbEntity {
    return CardImageDbEntity(
        id = this.id,
        cardId = cardId,
        url = this.url,
        smallUrl = this.smallUrl,
        croppedUrl = this.croppedUrl
    )
}
