package dev.aether.os

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF0B0B12)
private val Surface = Color(0xFF171722)
private val Accent = Color(0xFF9B8CFF)
private val Muted = Color(0xFF9694A8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AetherApp() }
    }
}

@Composable
private fun AetherApp() {
    var page by remember { mutableStateOf("home") }
    var wifi by remember { mutableStateOf(true) }
    var bluetooth by remember { mutableStateOf(false) }
    var airplane by remember { mutableStateOf(false) }
    var dnd by remember { mutableStateOf(false) }
    var brightness by remember { mutableFloatStateOf(0.7f) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Background, surface = Surface, primary = Accent,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Background) {
            when (page) {
                "controls" -> ControlCenter(wifi, { wifi = it }, bluetooth, { bluetooth = it },
                    airplane, { airplane = it }, dnd, { dnd = it }, brightness,
                    { brightness = it }, { page = "home" })
                "settings" -> SettingsPage { page = "home" }
                else -> HomePage({ page = "controls" }, { page = "settings" })
            }
        }
    }
}

@Composable
private fun HomePage(onControls: () -> Unit, onSettings: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.SpaceBetween) {
        Column {
            Text("AETHER", color = Accent, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 4.sp)
            Spacer(Modifier.height(30.dp))
            Text("Добро пожаловать.", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.SemiBold)
            Text("Твой Android. Твои правила.", color = Muted, fontSize = 15.sp)
            Spacer(Modifier.height(34.dp))
            Card(colors = CardDefaults.cardColors(containerColor = Surface),
                shape = RoundedCornerShape(28.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(22.dp)) {
                    Text("СИСТЕМА", color = Muted, fontSize = 11.sp, letterSpacing = 2.sp)
                    Spacer(Modifier.height(10.dp))
                    Text("Aether Core", fontSize = 23.sp, fontWeight = FontWeight.Medium)
                    Text("Версия 0.1.0 • ранняя сборка", color = Muted, fontSize = 13.sp)
                    Spacer(Modifier.height(18.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(8.dp).background(Color(0xFF67D6A3), RoundedCornerShape(50)))
                        Spacer(Modifier.width(8.dp))
                        Text("Интерфейс запущен", color = Color(0xFF67D6A3), fontSize = 12.sp)
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            ActionCard(Icons.Default.Tune, "Центр управления", "Быстрые настройки и яркость", onControls)
            Spacer(Modifier.height(12.dp))
            ActionCard(Icons.Default.Settings, "Настройки Aether", "Внешний вид и поведение оболочки", onSettings)
        }
        Text("AETHER OS  •  BUILT FOR ANDROID", color = Muted, fontSize = 10.sp, letterSpacing = 1.5.sp)
    }
}

@Composable
private fun ActionCard(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Surface), shape = RoundedCornerShape(22.dp)) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = Accent, modifier = Modifier.size(26.dp))
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Medium, fontSize = 16.sp)
                Text(subtitle, color = Muted, fontSize = 12.sp)
            }
            Icon(Icons.Default.ChevronRight, null, tint = Muted)
        }
    }
}

@Composable
private fun ControlCenter(
    wifi: Boolean, onWifi: (Boolean) -> Unit, bluetooth: Boolean, onBluetooth: (Boolean) -> Unit,
    airplane: Boolean, onAirplane: (Boolean) -> Unit, dnd: Boolean, onDnd: (Boolean) -> Unit,
    brightness: Float, onBrightness: (Float) -> Unit, onBack: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(22.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Назад") }
            Spacer(Modifier.width(8.dp))
            Text("Центр управления", fontSize = 23.sp, fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(24.dp))
        Text("ПОДКЛЮЧЕНИЯ", color = Muted, fontSize = 11.sp, letterSpacing = 2.sp)
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ToggleTile("Wi-Fi", Icons.Default.Wifi, wifi, onWifi, Modifier.weight(1f))
            ToggleTile("Bluetooth", Icons.Default.Bluetooth, bluetooth, onBluetooth, Modifier.weight(1f))
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ToggleTile("Авиарежим", Icons.Default.Flight, airplane, onAirplane, Modifier.weight(1f))
            ToggleTile("Не беспокоить", Icons.Default.DoNotDisturb, dnd, onDnd, Modifier.weight(1f))
        }
        Spacer(Modifier.height(26.dp))
        Text("ЭКРАН", color = Muted, fontSize = 11.sp, letterSpacing = 2.sp)
        Card(Modifier.fillMaxWidth().padding(top = 12.dp),
            colors = CardDefaults.cardColors(containerColor = Surface), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Brightness6, null, tint = Accent)
                    Spacer(Modifier.width(12.dp))
                    Text("Яркость", fontWeight = FontWeight.Medium)
                    Spacer(Modifier.weight(1f))
                    Text((brightness * 100).toInt().toString() + "%", color = Muted)
                }
                Slider(value = brightness, onValueChange = onBrightness)
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("Пока это демонстрационные переключатели. Подключение к системным настройкам Android добавим отдельно.",
            color = Muted, fontSize = 12.sp)
    }
}

@Composable
private fun ToggleTile(title: String, icon: ImageVector, enabled: Boolean,
    onToggle: (Boolean) -> Unit, modifier: Modifier = Modifier) {
    Card(modifier = modifier.height(112.dp).clickable { onToggle(!enabled) },
        colors = CardDefaults.cardColors(containerColor = if (enabled) Color(0xFF302B50) else Surface),
        shape = RoundedCornerShape(22.dp)) {
        Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Icon(icon, null, tint = if (enabled) Accent else Muted, modifier = Modifier.size(25.dp))
            Column {
                Text(title, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                Text(if (enabled) "Включено" else "Выключено", color = Muted, fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun SettingsPage(onBack: () -> Unit) {
    val sections = listOf(
        Triple(Icons.Default.Palette, "Внешний вид", "Тема, цвета и эффекты"),
        Triple(Icons.Default.Tune, "Центр управления", "Плитки и расположение"),
        Triple(Icons.Default.Brightness6, "Экран и яркость", "Анимации и отображение"),
        Triple(Icons.Default.Notifications, "Уведомления", "Стиль и поведение"),
        Triple(Icons.Default.VolumeUp, "Звук и вибрация", "Системные звуки"),
        Triple(Icons.Default.Security, "Конфиденциальность", "Разрешения и доступ"),
        Triple(Icons.Default.Info, "О системе", "Версия и информация")
    )
    Column(Modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 18.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Назад") }
            Text("Настройки", fontSize = 25.sp, fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(18.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(sections.size) { index ->
                val item = sections[index]
                Card(colors = CardDefaults.cardColors(containerColor = Surface),
                    shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth().clickable { }) {
                    Row(Modifier.padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(item.first, null, tint = Accent, modifier = Modifier.size(24.dp))
                        Spacer(Modifier.width(15.dp))
                        Column(Modifier.weight(1f)) {
                            Text(item.second, fontWeight = FontWeight.Medium)
                            Text(item.third, color = Muted, fontSize = 12.sp)
                        }
                        Icon(Icons.Default.ChevronRight, null, tint = Muted)
                    }
                }
            }
        }
    }
}
