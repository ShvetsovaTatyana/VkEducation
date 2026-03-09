package com.github.shvetsovaTatyana.vkEducation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.github.shvetsovaTatyana.vkEducation.ui.theme.SecondScreen

class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val text = intent.getStringExtra("text")
        setContent {
            SecondScreen(string = text.orEmpty())
        }
    }
}