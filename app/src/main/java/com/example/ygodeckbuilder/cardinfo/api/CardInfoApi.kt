package com.example.ygodeckbuilder.cardinfo.api

import com.example.ygodeckbuilder.cardinfo.api.entities.CardInfoDatabaseVersionResponseEntity
import com.example.ygodeckbuilder.cardinfo.api.entities.CardInfoResponseEntity
import retrofit2.http.GET
import retrofit2.http.Query

interface CardInfoApi {

    @GET("cardinfo.php")
    suspend fun getAllCardsInfo(): CardInfoResponseEntity

    @GET("cardinfo.php")
    suspend fun getCardInfo(@Query("id") cardId: Long): CardInfoResponseEntity

    @GET("cardinfo.php")
    suspend fun getCardInfo(@Query("name") cardName: String): CardInfoResponseEntity

    @GET("checkDBVer.php")
    suspend fun getDatabaseVersion(): List<CardInfoDatabaseVersionResponseEntity>
}