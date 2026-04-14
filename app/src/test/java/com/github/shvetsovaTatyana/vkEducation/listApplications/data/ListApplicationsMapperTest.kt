package com.github.shvetsovaTatyana.vkEducation.listApplications.data

import com.google.common.truth.Truth
import org.junit.jupiter.api.Test

class ListApplicationsMapperTest {
    private val mapper = ApplicationsMapper()

    @Test
    fun `mapDtoToDomain EXPECT all fields mapped correctly`() {
        val dto = ApplicationsDto(
            id = "123",
            iconUrl = "123",
            name = "Galary",
            description = "Галерея",
            category = "Фото"
        )
        val domain = mapper.toDomain(dto)

        Truth.assertThat(domain.id).isEqualTo(dto.id)
        Truth.assertThat(domain.icon).isEqualTo(dto.iconUrl)
        Truth.assertThat(domain.name).isEqualTo(dto.name)
        Truth.assertThat(domain.description).isEqualTo(dto.description)
        Truth.assertThat(domain.category).isEqualTo(dto.category)
    }
}