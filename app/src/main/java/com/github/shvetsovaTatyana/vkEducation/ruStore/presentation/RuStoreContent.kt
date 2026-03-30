package com.github.shvetsovaTatyana.vkEducation.ruStore.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationEntity
import com.github.shvetsovaTatyana.vkEducation.ui.theme.Gray01
import com.github.shvetsovaTatyana.vkEducation.ui.theme.RuStoreBlue
import com.github.shvetsovaTatyana.vkEducation.ui.theme.VkEducationTheme

@Composable
fun RuStoreContent(
    content: StoreUiState.Success,
    onLogoClicked: () -> Unit,
    onItemClick: (String) -> Unit
) {
    val snackBarHostState = remember { SnackbarHostState() }
    Scaffold(
        snackbarHost = { SnackbarHost(snackBarHostState) },
        modifier = Modifier.navigationBarsPadding(),
        topBar = { Header(onLogoClicked = { onLogoClicked }) },
        containerColor = RuStoreBlue
    ) { paddingValues ->
        LazyColumn(
            contentPadding = PaddingValues(8.dp),
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                .background(Color.White),
        ) {
            val applicationsList = content.applicationList
            itemsIndexed(applicationsList)
            { index, item ->
                ApplicationItem(
                    item,
                    //navController = navController,
                    onItemClick = onItemClick
                )
                if (index < applicationsList.lastIndex
                ) {
                    Divider(
                        color = Gray01,
                        thickness = 1.dp,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContentRuStoreScreenPreview() = VkEducationTheme {
    //val navController = rememberNavController()
    RuStoreContent(
        //navController = navController,
        content = StoreUiState.Success(
            listOf(
                ApplicationEntity(
                    id = "",
                    icon = "",
                    name = "СберБанк Онлайн - с Салютом",
                    category = "Финансы",
                    description = "Больше чем банк"
                ),
                ApplicationEntity(
                    id = "",
                    icon = "",
                    name = "Яндекс.Браузер - с Алисой",
                    category = "Инструменты",
                    description = "Быстрый и безопасный браузер"
                ),
                ApplicationEntity(
                    id = "",
                    icon = "",
                    name = "Почта Mail.ru",
                    category = "Инструменты",
                    description = "Почтовый клиент для любых ящиков"
                ),
                ApplicationEntity(
                    id = "",
                    icon = "",
                    name = "Яндекс Навигатор",
                    category = "Транспорт",
                    description = "Парковки и заправки - по пути"
                ),
                ApplicationEntity(
                    id = "",
                    icon = "",
                    name = "Мой МТС",
                    category = "Инструменты",
                    description = "Мой МТС - центр экосистемы МТС"
                ),
                ApplicationEntity(
                    id = "",
                    icon = "",
                    name = "Яндекс - с Алисой",
                    category = "Инструменты",
                    description = "Яндекс - поиск всегда под рукой"
                ),
                ApplicationEntity(
                    id = "",
                    icon = "",
                    name = "СберБанк Онлайн - с Салютом",
                    category = "Финансы",
                    description = "Больше чем банк"
                ),
                ApplicationEntity(
                    id = "",
                    icon = "",
                    name = "Яндекс.Браузер - с Алисой",
                    category = "Инструменты",
                    description = "Быстрый и безопасный браузер"
                ),
                ApplicationEntity(
                    id = "",
                    icon = "",
                    name = "Почта Mail.ru",
                    category = "Инструменты",
                    description = "Почтовый клиент для любых ящиков"
                )
            ),
        ),
        onLogoClicked = {},
        onItemClick = {})
}
