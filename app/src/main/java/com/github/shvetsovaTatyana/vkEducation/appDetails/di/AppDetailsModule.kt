package com.github.shvetsovaTatyana.vkEducation.appDetails.di

import com.github.shvetsovaTatyana.vkEducation.appDetails.data.AppDetailsApi
import com.github.shvetsovaTatyana.vkEducation.appDetails.data.AppDetailsMapper
import com.github.shvetsovaTatyana.vkEducation.appDetails.data.AppDetailsRepositoryImpl
import com.github.shvetsovaTatyana.vkEducation.appDetails.domain.AppDetailsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
interface AppDetailsModule {
    @Binds
    fun bindAppDetailsRepository(impl: AppDetailsRepositoryImpl): AppDetailsRepository

    companion object {
        @Provides
        fun provideAppDetailsMapper(): AppDetailsMapper {
            return AppDetailsMapper()
        }

        @Provides
        fun provideAppDetailsApi(retrofit: Retrofit): AppDetailsApi {
            return retrofit.create(AppDetailsApi::class.java)
        }
    }
}
