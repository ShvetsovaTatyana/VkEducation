package com.github.shvetsovaTatyana.vkEducation.ruStore.data

import com.github.shvetsovaTatyana.vkEducation.R

class ApplicationsApi {
     fun getApplicationsDto(): List<ApplicationsDto> {
        val applicationsDto = listOf(
            ApplicationsDto(
                iconUrl = R.drawable.icons_sberbank.toString(),
                name = "СберБанк Онлайн - с Салютом",
                category = "Финансы",
                description = "Больше чем банк"
            ),
            ApplicationsDto(
                iconUrl = R.drawable.icon_yandex_browser.toString(),
                name = "Яндекс.Браузер - с Алисой",
                category = "Инструменты",
                description = "Быстрый и безопасный браузер"
            ),
            ApplicationsDto(
                iconUrl = R.drawable.icon_mail.toString(),
                name = "Почта Mail.ru",
                category = "Инструменты",
                description = "Почтовый клиент для любых ящиков"
            ),
            ApplicationsDto(
                iconUrl = R.drawable.icon_gps.toString(),
                name = "Яндекс Навигатор",
                category = "Транспорт",
                description = "Парковки и заправки - по пути"
            ),
            ApplicationsDto(
                iconUrl = R.drawable.icons_mts.toString(),
                name = "Мой МТС",
                category = "Инструменты",
                description = "Мой МТС - центр экосистемы МТС"
            ),
            ApplicationsDto(
                iconUrl = R.drawable.icons_yandex_24.toString(),
                name = "Яндекс - с Алисой",
                category = "Инструменты",
                description = "Яндекс - поиск всегда под рукой"
            ),
            ApplicationsDto(
                iconUrl = R.drawable.icons_sberbank.toString(),
                name = "СберБанк Онлайн - с Салютом",
                category = "Финансы",
                description = "Больше чем банк"
            ),
            ApplicationsDto(
                iconUrl = R.drawable.icon_yandex_browser.toString(),
                name = "Яндекс.Браузер - с Алисой",
                category = "Инструменты",
                description = "Быстрый и безопасный браузер"
            ),
            ApplicationsDto(
                iconUrl = R.drawable.icon_mail.toString(),
                name = "Почта Mail.ru",
                category = "Инструменты",
                description = "Почтовый клиент для любых ящиков"
            )
        )
        return applicationsDto
    }
}

