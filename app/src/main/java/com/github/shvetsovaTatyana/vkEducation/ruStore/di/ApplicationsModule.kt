package com.github.shvetsovaTatyana.vkEducation.ruStore.di

import com.github.shvetsovaTatyana.vkEducation.ruStore.data.ApplicationsApi
import com.github.shvetsovaTatyana.vkEducation.ruStore.data.ApplicationsMapper
import com.github.shvetsovaTatyana.vkEducation.ruStore.data.ApplicationsRepositoryImpl
import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationsRepository
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import javax.inject.Singleton
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
interface ApplicationsModule {
    @Binds
    fun bindAppsRepository(impl: ApplicationsRepositoryImpl): ApplicationsRepository

    companion object {
        @Provides
        fun provideMapper(): ApplicationsMapper {
            return ApplicationsMapper()
        }

        @Provides
        fun provideApi(retrofit: Retrofit): ApplicationsApi {
            return retrofit.create(ApplicationsApi::class.java)
        }

        /*@Provides
        @Singleton
        fun provideRetrofit(): Retrofit {
            return Retrofit.Builder()
                .baseUrl("http://185.103.109.134")
                .addConverterFactory(Json {
                    ignoreUnknownKeys = true
                }.asConverterFactory("application/json".toMediaType()))
                .build()
        }*/
    }
}