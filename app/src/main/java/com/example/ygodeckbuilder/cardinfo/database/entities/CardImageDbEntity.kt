package com.example.ygodeckbuilder.cardinfo.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.example.ygodeckbuilder.cardinfo.entities.CardImage

@Entity(foreignKeys = [ForeignKey(entity = CardDataDbEntity::class, parentColumns = ["id"], childColumns = ["cardId"])])
data class CardImageDbEntity(
    @PrimaryKey val id: Long,
    @ColumnInfo(index = true) val cardId: Long,
    val url: String,
    val smallUrl: String,
    val croppedUrl: String
)

fun CardImageDbEntity.toDomain() = CardImage(
    id = id,
    url = url,
    smallUrl = smallUrl,
    croppedUrl = croppedUrl
)

fun CardImage.toDbEntity(cardId: Long) = CardImageDbEntity(
    id = id,
    cardId = cardId,
    url = url,
    smallUrl = smallUrl,
    croppedUrl = croppedUrl
)
