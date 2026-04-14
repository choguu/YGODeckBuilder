package com.example.ygodeckbuilder.cardinfo.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.example.ygodeckbuilder.cardinfo.entities.CardSet

@Entity(foreignKeys = [ForeignKey(entity = CardDataDbEntity::class, parentColumns = ["id"], childColumns = ["cardId"])])
data class CardSetDbEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(index = true) val cardId: Long,
    val name: String,
    val code: String,
    val rarity: String,
    val rarityCode: String?,
    val price: String
)

fun CardSetDbEntity.toDomain() = CardSet(
    name = name,
    code = code,
    rarity = rarity,
    rarityCode = rarityCode,
    price = price
)

fun CardSet.toDbEntity(cardId: Long) = CardSetDbEntity(
    cardId = cardId,
    name = name,
    code = code,
    rarity = rarity,
    rarityCode = rarityCode,
    price = price
)
