package com.github.shvetsovaTatyana.vkEducation

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri

@Composable
fun FirstScreen() {
    var text by remember { mutableStateOf("") }
    val context = LocalContext.current

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            TextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("Введите текст") }
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { openSecondActivity(text = text, context = context) }
            ) {
                Text("Открыть вторую Activity")
            }
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { callFriend(text = text, context = context) }
            ) {
                Text("Позвонить другу")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { sendText(text = text, context = context) }
            ) {
                Text("Поделиться текстом")
            }
        }
    }
}

private fun openSecondActivity(text: String, context: Context) {
    if (text != "") {
        val intent = Intent(
            context,
            SecondActivity::class.java
        ).apply {
            putExtra("text", text)
        }
        context.startActivity(intent)
    } else
        Toast.makeText(
            context, "Введите текст",
            Toast.LENGTH_SHORT
        ).show()
}

private fun callFriend(text: String, context: Context) {
    if (text != "" && text.matches("^[+\\d\\s\\-()]*$".toRegex())) {
        val dialIntent = Intent(Intent.ACTION_DIAL).apply {
            data = "tel:$text".toUri()
        }
        context.startActivity(dialIntent)
    } else
        Toast.makeText(
            context, "Введите корректный номер телефона",
            Toast.LENGTH_SHORT
        ).show()
}

private fun sendText(text: String, context: Context) {
    if (text != "") {
        val dialIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(
            Intent.createChooser(
                dialIntent,
                "Поделиться через..."
            )
        )
    } else
        Toast.makeText(
            context, "Введите текст",
            Toast.LENGTH_SHORT
        ).show()
}

@Preview(showBackground = true)
@Composable
fun FirstScreenPreview() {
    FirstScreen()
}