package com.github.shvetsovaTatyana.vkEducation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.shvetsovaTatyana.vkEducation.ui.theme.DarkSoftBlue
import com.github.shvetsovaTatyana.vkEducation.ui.theme.LightSoftBlue

@Composable
fun RuStoreScreen() {
    CustomHeader()
}

@Composable
fun CustomHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .background(DarkSoftBlue)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(Color.White, shape = RoundedCornerShape(12.dp))
            ) {

                Icon(
                    modifier = Modifier.size(36.dp),
                    painter = painterResource(id = R.drawable.rustore_sign_logo),
                    contentDescription = "Логотип",
                    tint = DarkSoftBlue
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "RuStore",
                color = Color.White,
                fontSize = 20.sp
            )
        }
        Box(
            modifier = Modifier
                .size(38.dp)
                .background(LightSoftBlue, shape = RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                modifier = Modifier.size(24.dp),
                painter = painterResource(id = R.drawable.free_icon_font_apps_3917618),
                contentDescription = "Настройки",
                tint = Color.White,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RuStoreScreenPreview() {
    RuStoreScreen()
}