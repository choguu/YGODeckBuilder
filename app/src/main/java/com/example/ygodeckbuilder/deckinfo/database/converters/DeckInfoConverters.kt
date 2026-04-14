package com.example.ygodeckbuilder.deckinfo.database.converters

import android.net.Uri
import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class DeckInfoConverters {
    @TypeConverter
    fun fromUri(uri: Uri?): String? {
        return uri?.toString()
    }

    @TypeConverter
    fun toUri(uriString: String?): Uri? {
        return uriString?.let { Uri.parse(it) }
    }

    @TypeConverter
    fun fromList(list: List<Long>): String {
        return Gson().toJson(list)
    }

    @TypeConverter
    fun toList(json: String): List<Long> {
        return Gson().fromJson(json, object : TypeToken<List<Long>>() {}.type)
    }
}
