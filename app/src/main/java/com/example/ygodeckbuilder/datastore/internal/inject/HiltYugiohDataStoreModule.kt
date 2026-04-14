package com.example.ygodeckbuilder.datastore.internal.inject

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.ygodeckbuilder.datastore.YugiohPreferencesDataStore
import com.example.ygodeckbuilder.datastore.internal.YugiohPreferencesDataStoreImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltGenerationDataStoreModule {

    @Binds
    abstract fun bindDataStoreImpl(
        dataStoreImpl: YugiohPreferencesDataStoreImpl
    ): YugiohPreferencesDataStore

    companion object {

        private const val DATASTORE_NAME = "yugioh_datastore"

        @YugiohDataStore
        @Provides
        @Singleton
        fun provideDatastorePreferences(
            @ApplicationContext context: Context,
        ): DataStore<Preferences> = preferencesDataStore(
            name = DATASTORE_NAME,
            corruptionHandler = ReplaceFileCorruptionHandler(
                // Use an empty preferences in case of file corruption
                produceNewData = { emptyPreferences() }
            )
        ).getValue(
            context,
            DataStore<Preferences>::javaClass,
        )
    }
}

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class YugiohDataStore
