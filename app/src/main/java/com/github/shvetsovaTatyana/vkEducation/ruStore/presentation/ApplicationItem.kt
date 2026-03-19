package com.github.shvetsovaTatyana.vkEducation.ruStore.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.github.shvetsovaTatyana.vkEducation.DETAIL_ROUTE
import com.github.shvetsovaTatyana.vkEducation.R
import com.github.shvetsovaTatyana.vkEducation.ruStore.domain.ApplicationEntity
import com.github.shvetsovaTatyana.vkEducation.ui.theme.VkEducationTheme

@Composable
fun ApplicationItem(item: ApplicationEntity, navController: NavController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp)
            .clickable { (navController.navigate(DETAIL_ROUTE)) },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = item.icon),
            contentDescription = null,
            modifier = Modifier
                .padding(start = 16.dp)
                .size(54.dp),
            tint = Color.Unspecified
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = item.description,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = item.category,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ListOfApplicationsPreview() = VkEducationTheme {
    val navController = rememberNavController()
    ApplicationItem(
        item = ApplicationEntity(
            icon = R.drawable.icons_sberbank,
            name = "СберБанк Онлайн - с Салютом",
            category = "Больше чем банк",
            description = "Финансы"
        ), navController
    )
}