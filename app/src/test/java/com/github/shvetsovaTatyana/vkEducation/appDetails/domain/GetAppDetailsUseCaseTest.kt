package com.github.shvetsovaTatyana.vkEducation.appDetails.domain

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.mockito.kotlin.mock
import org.junit.jupiter.api.Test
import org.mockito.kotlin.whenever
import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.assertThrows

class GetAppDetailsUseCaseTest {
    private val repository: AppDetailsRepository = mock()
    private val useCase = GetAppDetailsUseCase(repository)

    @Test
    fun `invoke EXPECT repository returns correct flow data`() = runTest {
        val id = "app_1"
        val expectedApp = AppDetails(
            id = id,
            name = "Test App",
            developer = "Dev",
            category = "Tools",
            ageRating = 3,
            size = 100f,
            iconUrl = "",
            screenshotUrlList = emptyList(),
            description = "Description",
            isInWishlist = false
        )
        whenever(repository.getAppDetails(id)).thenReturn(flowOf(expectedApp))
        val resultFlow = useCase(id)
        val actualApp = resultFlow.first()

        assertThat(actualApp).isEqualTo(expectedApp)
        assertThat(actualApp.id).isEqualTo(id)
    }

    @Test
    fun `invoke EXPECT repository throws error`() = runTest {
        val id = "app_error"
        whenever(repository.getAppDetails(id)).thenThrow(IllegalStateException("Database error"))
        assertThrows<IllegalStateException> {
            useCase(id)
        }
    }
}