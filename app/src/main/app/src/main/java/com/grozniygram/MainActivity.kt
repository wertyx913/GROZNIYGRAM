package com.grozniygram

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GrozniyGramApp()
        }
    }
}

@Composable
fun GrozniyGramApp() {
    val chats = listOf(
        "GROZNIYGRAM" to "Добро пожаловать!",
        "Друзья" to "Привет! Как дела?",
        "Избранное" to "Сохранённые сообщения",
        "Новости" to "Последние новости"
    )

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFFE53935),
            background = Color(0xFF101010),
            surface = Color(0xFF191919)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF101010))
        ) {
            Text(
                text = "GROZNIYGRAM",
                fontSize = 27.sp,
                color = Color(0xFFE53935),
                modifier = Modifier.padding(20.dp)
            )

            Text(
                text = "Сообщения",
                fontSize = 20.sp,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            LazyColumn {
                items(chats) { chat ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .background(
                                    Color(0xFFB71C1C),
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("G", color = Color.White, fontSize = 23.sp)
                        }

                        Column(
                            modifier = Modifier.padding(start = 14.dp)
                        ) {
                            Text(chat.first, color = Color.White, fontSize = 17.sp)
                            Text(chat.second, color = Color.Gray, fontSize = 14.sp)
                        }
                    }
                    HorizontalDivider(color = Color.DarkGray)
                }
            }
        }
    }
}
