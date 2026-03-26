package com.github.shvetsovaTatyana.vkEducation.appDetails.di

import com.github.shvetsovaTatyana.vkEducation.appDetails.data.AppDetailsApi
import com.github.shvetsovaTatyana.vkEducation.appDetails.data.AppDetailsMapper
import com.github.shvetsovaTatyana.vkEducation.appDetails.data.AppDetailsRepositoryImpl
import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppRepository
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface AppDetailsModule {
    @Binds
    fun bindAppsRepository(impl: AppDetailsRepositoryImpl): AppRepository

    companion object {
        @Provides
        fun provideMapper(): AppDetailsMapper {
            return AppDetailsMapper()
        }

        @Provides
        fun provideApi(retrofit: Retrofit): AppDetailsApi {
            return retrofit.create(AppDetailsApi::class.java)
        }

        @Provides
        @Singleton
        fun provideRetrofit(): Retrofit {
            return Retrofit.Builder()
                .baseUrl("http://185.103.109.134")
                .addConverterFactory(Json {
                    ignoreUnknownKeys = true
                }.asConverterFactory("application/json".toMediaType()))
                .build()
        }
    }
}
