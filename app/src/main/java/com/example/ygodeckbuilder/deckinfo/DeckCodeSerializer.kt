package com.example.ygodeckbuilder.deckinfo

import android.util.Base64
import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import java.nio.ByteBuffer

object DeckCodeSerializer {
    private const val VERSION = 1

    fun encode(deck: DeckBasicData): String {
        val fullMain = deck.mainDeckCardIds + deck.recommendedMainDeckCardIds
        val fullExtra = deck.extraDeckCardIds + deck.recommendedExtraDeckCardIds
        val side = deck.sideDeckCardIds

        val totalCards = fullMain.size + fullExtra.size + side.size

        val buffer = ByteBuffer.allocate(1 + 12 + (totalCards * 4))

        buffer.put(VERSION.toByte())
        buffer.putInt(fullMain.size)
        buffer.putInt(fullExtra.size)
        buffer.putInt(side.size)

        fullMain.forEach  { buffer.putInt(it.toInt()) }
        fullExtra.forEach { buffer.putInt(it.toInt()) }
        side.forEach      { buffer.putInt(it.toInt()) }

        return Base64.encodeToString(buffer.array(), Base64.NO_WRAP or Base64.NO_PADDING)
    }

    fun decode(code: String): DeckBasicData? {
        return try {
            val bytes = Base64.decode(code, Base64.DEFAULT)
            val buffer = ByteBuffer.wrap(bytes)

            if (buffer.get().toInt() != VERSION) return null

            val mainCount  = buffer.getInt()
            val extraCount = buffer.getInt()
            val sideCount  = buffer.getInt()

            DeckBasicData(
                id = 0,
                name = "Imported Deck",
                coverImage = null,
                mainDeckCardIds = List(mainCount)  { buffer.getInt().toLong() },
                recommendedMainDeckCardIds = emptyList(),
                extraDeckCardIds = List(extraCount) { buffer.getInt().toLong() },
                recommendedExtraDeckCardIds = emptyList(),
                sideDeckCardIds = List(sideCount)  { buffer.getInt().toLong() },
                isOpponentDeck = false,
            )
        } catch (_: Exception) {
            null
        }
    }
}
