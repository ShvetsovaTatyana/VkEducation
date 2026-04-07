package com.github.shvetsovaTatyana.vkEducation.appDetails.data

import com.github.shvetsovaTatyana.vkEducation.appDetails.data.local.AppDetailsEntity
import com.google.common.truth.Truth
import org.junit.jupiter.api.Test

class AppDetailsMapperTest {
    private val mapper = AppDetailsMapper()

    @Test
    fun `mapDtoToEntity EXPECT wishlistIsFalseByDefault`() {
        val dto = AppDetailsDto(
            id = "",
            name = "",
            developer = "",
            category = "",
            ageRating = 1,
            size = 1.0F,
            iconUrl = "",
            screenshotUrlList = listOf(""),
            description = ""
        )
        val entity = mapper.toEntity(dto)
        assert(!entity.isInWishlist)
    }

    @Test
    fun `mapDtoToEntity EXPECT allFieldsCorrect`() {
        val dto = AppDetailsDto(
            id = "123",
            name = "VK",
            developer = "Mark",
            category = "Game",
            ageRating = 1,
            size = 1.0F,
            iconUrl = "123",
            screenshotUrlList = listOf(""),
            description = "Игры"
        )
        val entity = mapper.toEntity(dto)

        Truth.assertThat(entity.id).isEqualTo(dto.id)
        Truth.assertThat(entity.name).isEqualTo(dto.name)
        Truth.assertThat(entity.developer).isEqualTo(dto.developer)
        Truth.assertThat(entity.category).isEqualTo(dto.category)
        Truth.assertThat(entity.ageRating).isEqualTo(dto.ageRating)
        Truth.assertThat(entity.size).isEqualTo(dto.size)
        Truth.assertThat(entity.iconUrl).isEqualTo(dto.iconUrl)
        Truth.assertThat(entity.screenshotUrlList).isEqualTo("")
        Truth.assertThat(entity.description).isEqualTo(dto.description)
    }

    @Test
    fun `mapEntityToDomain EXPECT allFieldsCorrect`() {
        val entity = AppDetailsEntity(
            id = "123",
            name = "VK",
            developer = "Mark",
            category = "Game",
            ageRating = 1,
            size = 1.0F,
            iconUrl = "123",
            screenshotUrlList = "",
            description = "Игры",
        )
        val domain = mapper.toDomain(entity)

        Truth.assertThat(domain.id).isEqualTo(entity.id)
        Truth.assertThat(domain.name).isEqualTo(entity.name)
        Truth.assertThat(domain.developer).isEqualTo(entity.developer)
        Truth.assertThat(domain.category).isEqualTo(entity.category)
        Truth.assertThat(domain.ageRating).isEqualTo(entity.ageRating)
        Truth.assertThat(domain.size).isEqualTo(entity.size)
        Truth.assertThat(domain.iconUrl).isEqualTo(entity.iconUrl)
        Truth.assertThat(domain.screenshotUrlList).isEqualTo(listOf<String>())
        Truth.assertThat(domain.description).isEqualTo(entity.description)
    }

    @Test
    fun `mapDtoWithMultipleScreenshots EXPECT joinedStringInEntity`() {
        val entity = AppDetailsEntity(
            id = "123",
            name = "VK",
            developer = "Mark",
            category = "Game",
            ageRating = 1,
            size = 1.0F,
            iconUrl = "123",
            screenshotUrlList = "s1,s2",
            description = "Игры",
        )
        val domain = mapper.toDomain(entity)

        Truth.assertThat(domain.screenshotUrlList).containsExactly("s1", "s2")
    }

    @Test
    fun `mapEntityWithWishlistTrue EXPECT wishlistIsTrueInDomain`() {


        val entity = AppDetailsEntity(
            id = "123",
            name = "VK",
            developer = "Mark",
            category = "Game",
            ageRating = 1,
            size = 1.0F,
            iconUrl = "123",
            screenshotUrlList = "s1,s2",
            description = "Игры",
            isInWishlist = true
        )
        val domain = mapper.toDomain(entity)

        Truth.assertThat(domain.isInWishlist).isEqualTo(entity.isInWishlist)
    }
}