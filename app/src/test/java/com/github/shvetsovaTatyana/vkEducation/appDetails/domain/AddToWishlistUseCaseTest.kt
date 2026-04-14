package com.github.shvetsovaTatyana.vkEducation.appDetails.domain

import kotlinx.coroutines.test.runTest
import org.mockito.Mockito.mock
import org.junit.jupiter.api.Test
import org.mockito.Mockito.times
import org.mockito.kotlin.verify

class AddToWishlistUseCaseTest {
    val repository: AppDetailsRepository = mock()
    val useCase = ToggleWishlistUseCase(repository)

    @Test
    fun `invoke EXPECT repository calls toggleWishlist with correct id`() = runTest {
        val id = "app_123"
        useCase(id)
        verify(repository).toggleWishlist(id)
    }

    @Test
    fun `invoke EXPECT repository calls toggleWishlist exactly once`() = runTest {
        val id = "app_123"
        useCase(id)
        verify(repository, times(1)).toggleWishlist(id)
    }
}