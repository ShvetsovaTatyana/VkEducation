package com.github.shvetsovaTatyana.vkEducation.ruStoreScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.shvetsovaTatyana.vkEducation.R
import com.github.shvetsovaTatyana.vkEducation.ui.theme.LightSoftBlue
import com.github.shvetsovaTatyana.vkEducation.ui.theme.RuStoreBlue
import com.github.shvetsovaTatyana.vkEducation.ui.theme.VkEducationTheme

@Composable
fun Header() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .systemBarsPadding()
            .height(90.dp)
            .background(RuStoreBlue)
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
                    contentDescription = stringResource(R.string.logo),
                    tint = RuStoreBlue
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = stringResource(R.string.ru_store),
                color = Color.White,
                fontSize = 20.sp
            )
        }
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(LightSoftBlue, shape = RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                modifier = Modifier.size(24.dp),
                painter = painterResource(id = R.drawable.free_icon_font_apps_3917618),
                contentDescription = stringResource(R.string.menu),
                tint = Color.White,
            )
        }
    }
}


@Composable
fun ClickableHeader(
    onLogoClicked: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onLogoClicked() }
            .background(RuStoreBlue)
    ) {
        Header()
    }
}

@Preview(showBackground = true)
@Composable
fun HeaderPreview() = VkEducationTheme {
    Header()
}