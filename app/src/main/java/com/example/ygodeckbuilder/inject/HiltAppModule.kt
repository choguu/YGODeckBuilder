package com.example.ygodeckbuilder.inject

import android.content.ContentResolver
import android.content.Context
import androidx.room.Room
import com.example.ygodeckbuilder.ai.api.OpenAIApi
import com.example.ygodeckbuilder.cardinfo.api.CardInfoApi
import com.example.ygodeckbuilder.cardinfo.database.CardDao
import com.example.ygodeckbuilder.cardinfo.database.CardInfoDatabase
import com.example.ygodeckbuilder.deckinfo.database.DeckDao
import com.example.ygodeckbuilder.deckinfo.database.DeckInfoDatabase
import com.example.ygodeckbuilder.matchinfo.database.MatchDao
import com.example.ygodeckbuilder.matchinfo.database.MatchInfoDatabase
import com.example.ygodeckbuilder.navigation.NavigationManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object HiltAppModule {

    @Provides
    @Singleton
    fun provideNavigationManager(): NavigationManager {
        return NavigationManager()
    }

    @Provides
    @Singleton
    fun provideContentResolver(@ApplicationContext context: Context): ContentResolver {
        return context.contentResolver
    }

    @Provides
    @Singleton
    @Named("CardInfoRetrofit")
    fun provideCardInfoRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://db.ygoprodeck.com/api/v7/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideCardInfoApi(@Named("CardInfoRetrofit") retrofit: Retrofit): CardInfoApi {
        return retrofit.create(CardInfoApi::class.java)
    }

    @Provides
    @Singleton
    @Named("OpenAIRetrofit")
    fun provideOpenAIRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.openai.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideOpenAIApi(@Named("OpenAIRetrofit") retrofit: Retrofit): OpenAIApi {
        return retrofit.create(OpenAIApi::class.java)
    }

    @Provides
    @Singleton
    fun provideCardInfoDatabase(@ApplicationContext context: Context): CardInfoDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            CardInfoDatabase::class.java,
            "card_info_database"
        ).build()
    }

    @Provides
    fun provideCardDao(database: CardInfoDatabase): CardDao {
        return database.cardDao()
    }

    @Provides
    @Singleton
    fun provideDeckInfoDatabase(@ApplicationContext context: Context): DeckInfoDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            DeckInfoDatabase::class.java,
            "deck_database"
        ).build()
    }

    @Provides
    fun provideDeckDao(database: DeckInfoDatabase): DeckDao {
        return database.deckDao()
    }

    @Provides
    @Singleton
    fun provideMatchInfoDatabase(@ApplicationContext context: Context): MatchInfoDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            MatchInfoDatabase::class.java,
            "match_database"
        ).build()
    }

    @Provides
    fun provideMatchDao(database: MatchInfoDatabase): MatchDao {
        return database.matchDao()
    }
}
