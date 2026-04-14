package com.example.ygodeckbuilder.deckinfo.usecases.internal

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import com.example.ygodeckbuilder.deckinfo.DeckCodeSerializer
import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import com.example.ygodeckbuilder.deckinfo.usecases.ExportDeckUseCase
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class ExportDeckUseCaseImpl @Inject constructor(
    @ApplicationContext private val context: Context,
) : ExportDeckUseCase {

    override fun invoke(deck: DeckBasicData): String {
        val code = DeckCodeSerializer.encode(deck)

        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("Deck Code", code)
        clipboard.setPrimaryClip(clip)

        return code
    }
}
