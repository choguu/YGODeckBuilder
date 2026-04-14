package com.example.ygodeckbuilder.repository.internal

import android.util.Log
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.ygodeckbuilder.datastore.YugiohPreferencesDataStore
import com.example.ygodeckbuilder.repository.SettingsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    private val dataStore: YugiohPreferencesDataStore,
) : SettingsRepository {

    override suspend fun setUsername(username: String) {
        withContext(Dispatchers.IO) {
            try {
                dataStore.save(
                    USERNAME_SETTING_KEY,
                    username
                )
            } catch (e: Throwable) {
                Log.e(
                    "DOGU",
                    "[SettingsRepositoryImpl] setUsername failed for username=$username.",
                    e
                )
            }
        }
    }
    override suspend fun getUsername(): String = withContext(Dispatchers.IO) {
        return@withContext try {
            dataStore.load(USERNAME_SETTING_KEY) ?: ""
        } catch (e: Throwable) {
            Log.e("DOGU", "[SettingsRepositoryImpl] getUsername failed.", e)
            ""
        }
    }

    companion object {
        private const val USERNAME_SETTING_KEY_NAME = "username_setting"

        val USERNAME_SETTING_KEY = stringPreferencesKey(USERNAME_SETTING_KEY_NAME)
    }
}