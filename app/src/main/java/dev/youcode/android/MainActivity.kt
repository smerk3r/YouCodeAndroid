package dev.youcode.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF252238)
private val Muted = Color(0xFF89869B)
private val Purple = Color(0xFF8067E8)
private val Lilac = Color(0xFFEDE8FF)
private val Page = Color(0xFFFCFBFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        window.statusBarColor = android.graphics.Color.TRANSPARENT
        window.navigationBarColor = android.graphics.Color.TRANSPARENT
        window.decorView.systemUiVisibility =
            android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or
            android.view.View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
        setContent { YouCodeApp() }
    }
}

@Composable
private fun YouCodeApp() {
    var prompt by remember { mutableStateOf("") }
    var selectedModel by remember { mutableStateOf("Claude Code") }
    var pickerOpen by remember { mutableStateOf(false) }
    var drawerOpen by remember { mutableStateOf(false) }
    var messages by remember { mutableStateOf(listOf<Pair<String, Boolean>>()) }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Purple,
            background = Page,
            surface = Color.White,
            onBackground = Ink,
            onSurface = Ink
        )
    ) {
        Box(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Color(0xFFFFFFFF), Color(0xFFF8F5FF), Page))
            )
        ) {
            Column(
                Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()
                    .padding(horizontal = 18.dp)
            ) {
                Row(
                    Modifier.fillMaxWidth().height(62.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { drawerOpen = !drawerOpen }) {
                            Icon(Icons.Default.Menu, contentDescription = "Меню", tint = Ink)
                        }
                        Spacer(Modifier.width(4.dp))
                        Text("You", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Ink)
                        Text("Code", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Purple)
                    }
                    Surface(
                        shape = CircleShape,
                        color = Color.White.copy(alpha = .9f),
                        shadowElevation = 5.dp
                    ) {
                        Row(
                            Modifier.clickable { pickerOpen = true }.padding(horizontal = 13.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.SmartToy, null, tint = Purple, modifier = Modifier.size(17.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(selectedModel, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            Icon(Icons.Default.ExpandMore, null, tint = Muted, modifier = Modifier.size(17.dp))
                        }
                    }
                }

                if (messages.isEmpty()) {
                    Spacer(Modifier.weight(1f))
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                Modifier.size(76.dp).background(
                                    Brush.linearGradient(listOf(Color(0xFFBBA9FF), Purple)),
                                    RoundedCornerShape(26.dp)
                                ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Code, null, tint = Color.White, modifier = Modifier.size(38.dp))
                            }
                            Spacer(Modifier.height(22.dp))
                            Text("Чем займёмся?", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Ink)
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Спроси, напиши код или разбери проект",
                                fontSize = 14.sp, color = Muted
                            )
                        }
                    }
                    Spacer(Modifier.weight(1f))
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        contentPadding = PaddingValues(vertical = 18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        items(messages) { (body, fromUser) ->
                            Row(Modifier.fillMaxWidth(), horizontalArrangement =
                                if (fromUser) Arrangement.End else Arrangement.Start) {
                                Surface(
                                    shape = RoundedCornerShape(20.dp),
                                    color = if (fromUser) Lilac else Color.White,
                                    shadowElevation = if (fromUser) 0.dp else 2.dp
                                ) {
                                    Text(body, Modifier.widthIn(max = 300.dp).padding(14.dp), color = Ink)
                                }
                            }
                        }
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                    shape = RoundedCornerShape(27.dp),
                    color = Color.White,
                    shadowElevation = 9.dp,
                    tonalElevation = 1.dp
                ) {
                    Column(Modifier.padding(13.dp)) {
                        BasicTextField(
                            value = prompt,
                            onValueChange = { prompt = it },
                            modifier = Modifier.fillMaxWidth().heightIn(min = 54.dp, max = 130.dp)
                                .padding(horizontal = 5.dp, vertical = 8.dp),
                            textStyle = LocalTextStyle.current.copy(color = Ink, fontSize = 15.sp),
                            decorationBox = { inner ->
                                Box {
                                    if (prompt.isEmpty()) Text("Напиши сообщение...", color = Muted, fontSize = 15.sp)
                                    inner()
                                }
                            }
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { /* File picker is added with attachment support. */ }) {
                                Icon(Icons.Default.AttachFile, "Прикрепить файл", tint = Muted)
                            }
                            Text("Файлы", color = Muted, fontSize = 12.sp)
                            Spacer(Modifier.weight(1f))
                            FilledIconButton(
                                onClick = {
                                    val value = prompt.trim()
                                    if (value.isNotEmpty()) {
                                        messages = messages + (value to true)
                                        prompt = ""
                                    }
                                },
                                enabled = prompt.isNotBlank(),
                                colors = IconButtonDefaults.filledIconButtonColors(
                                    containerColor = Purple,
                                    disabledContainerColor = Lilac
                                )
                            ) {
                                Icon(Icons.AutoMirrored.Filled.Send, "Отправить")
                            }
                        }
                    }
                }
            }

            AnimatedVisibility(
                visible = pickerOpen,
                enter = fadeIn() + slideInVertically { it / 5 },
                exit = fadeOut() + slideOutVertically { it / 5 },
                modifier = Modifier.align(Alignment.TopCenter).padding(top = 76.dp)
            ) {
                Surface(
                    Modifier.padding(horizontal = 22.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White,
                    shadowElevation = 18.dp
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Выбрать модель", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                        Spacer(Modifier.height(8.dp))
                        listOf("Claude Code", "ChatGPT", "OpenCode").forEach { model ->
                            Row(
                                Modifier.fillMaxWidth().clickable {
                                    selectedModel = model
                                    pickerOpen = false
                                }.padding(vertical = 13.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(model, Modifier.weight(1f), color = Ink)
                                Text(
                                    if (model == "Claude Code") "По умолчанию" else "Нужен провайдер",
                                    color = Muted, fontSize = 11.sp
                                )
                            }
                        }
                        Text(
                            "Модели подключаются через сервер. Выбор здесь пока меняет только интерфейс.",
                            color = Muted, fontSize = 11.sp, lineHeight = 16.sp
                        )
                    }
                }
            }

            AnimatedVisibility(
                visible = drawerOpen,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Row(Modifier.fillMaxSize().background(Color(0x550F0C1C))) {
                    Surface(
                        Modifier.fillMaxHeight().fillMaxWidth(.82f),
                        color = Color.White,
                        shadowElevation = 12.dp,
                        shape = RoundedCornerShape(topEnd = 26.dp, bottomEnd = 26.dp)
                    ) {
                        Column(Modifier.padding(22.dp)) {
                            Text("YouCode", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Purple)
                            Spacer(Modifier.height(28.dp))
                            Text("Новый чат", Modifier.fillMaxWidth().clickable {
                                messages = emptyList(); drawerOpen = false
                            }.padding(vertical = 14.dp), color = Ink)
                            Text("История чатов", color = Muted, fontSize = 13.sp)
                            Spacer(Modifier.height(12.dp))
                            Text("Настройки", color = Ink, modifier = Modifier.clickable { drawerOpen = false }.padding(vertical = 14.dp))
                            Text("Войти через VK ID", color = Purple, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.weight(1f))
                            Text("Версия 0.1.0 • Android", color = Muted, fontSize = 11.sp)
                        }
                    }
                    Spacer(Modifier.fillMaxSize().clickable { drawerOpen = false })
                }
            }
        }
    }
}
