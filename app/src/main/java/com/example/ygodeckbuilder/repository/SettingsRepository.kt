package com.example.ygodeckbuilder.repository

interface SettingsRepository {

    suspend fun setUsername(username: String)

    suspend fun getUsername(): String
}
