package com.github.shvetsovaTatyana.vkEducation.ruStore.di

import com.github.shvetsovaTatyana.vkEducation.ruStore.data.ApplicationsApi
import com.github.shvetsovaTatyana.vkEducation.ruStore.data.ApplicationsMapper
import com.github.shvetsovaTatyana.vkEducation.ruStore.data.ApplicationsRepositoryImpl
import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
interface ApplicationsModule {
    @Binds
    fun bindApplicationsRepository(impl: ApplicationsRepositoryImpl): ApplicationsRepository

    companion object {
        @Provides
        fun provideApplicationsMapper(): ApplicationsMapper {
            return ApplicationsMapper()
        }

        @Provides
        fun provideApplicationsApi(retrofit: Retrofit): ApplicationsApi {
            return retrofit.create(ApplicationsApi::class.java)
        }
    }
}