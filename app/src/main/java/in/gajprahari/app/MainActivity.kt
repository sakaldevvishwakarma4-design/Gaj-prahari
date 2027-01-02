package `in`.gajprahari.app

import android.os.Bundle
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

private val Forest = Color(0xFF174B35)
private val Pale = Color(0xFFEAF3EC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GajPrahariApp() }
    }
}

@Composable
fun GajPrahariApp() {
    var tab by remember { mutableIntStateOf(0) }

    MaterialTheme(colorScheme = lightColorScheme(primary = Forest)) {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = tab == 0,
                        onClick = { tab = 0 },
                        icon = { Icon(Icons.Default.Home, null) },
                        label = { Text("होम") }
                    )
                    NavigationBarItem(
                        selected = tab == 1,
                        onClick = { tab = 1 },
                        icon = { Icon(Icons.Default.Report, null) },
                        label = { Text("रिपोर्ट") }
                    )
                    NavigationBarItem(
                        selected = tab == 2,
                        onClick = { tab = 2 },
                        icon = { Icon(Icons.Default.Shield, null) },
                        label = { Text("सुरक्षा") }
                    )
                }
            }
        ) { padding ->
            when (tab) {
                0 -> HomeScreen(Modifier.padding(padding))
                1 -> ReportScreen(Modifier.padding(padding))
                else -> SafetyScreen(Modifier.padding(padding))
            }
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(16.dp)) {
        Text("🐘 गज प्रहरी", fontSize = 28.sp,
            fontWeight = FontWeight.Bold, color = Forest)
        Text("गांव की सुरक्षा, सबकी जिम्मेदारी")
        Spacer(Modifier.height(12.dp))
        Text("भगवानपुर • वाड्रफनगर • बलरामपुर",
            fontWeight = FontWeight.Bold, color = Forest)
        Spacer(Modifier.height(12.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Pale)) {
            Column(Modifier.padding(12.dp)) {
                Text("हाथी की स्थिति")
                Text("अभी कोई सत्यापित लाइव हाथी अलर्ट उपलब्ध नहीं है।")
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("क्षेत्र का नक्शा", fontWeight = FontWeight.Bold,
            fontSize = 20.sp)
        Spacer(Modifier.height(8.dp))
        OpenStreetMap(Modifier.fillMaxWidth().weight(1f))
    }
}

@Composable
fun OpenStreetMap(modifier: Modifier = Modifier) {
    Text("नक्शा जल्द उपलब्ध होगा।",
        modifier = modifier.padding(16.dp), fontSize = 18.sp)
}

@Composable
fun ReportScreen(modifier: Modifier = Modifier) {
    var location by remember { mutableStateOf("") }
    var count by remember { mutableStateOf("1") }
    var details by remember { mutableStateOf("") }
    var photo by remember { mutableStateOf<Uri?>(null) }
    var message by remember { mutableStateOf("") }

    val photoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri -> photo = uri }

    Column(
        modifier.fillMaxSize().padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("हाथी दिखने की रिपोर्ट",
            fontSize = 24.sp, fontWeight = FontWeight.Bold,
            color = Forest)

        Text("सुरक्षित दूरी से जानकारी भरें।")

        OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            label = { Text("हाथी कहाँ देखा गया?") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = count,
            onValueChange = { count = it },
            label = { Text("कितने हाथी देखे गए?") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = details,
            onValueChange = { details = it },
            label = { Text("अन्य जानकारी") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2
        )

        OutlinedButton(
            onClick = { photoPicker.launch("image/*") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.AddPhotoAlternate, null)
            Spacer(Modifier.width(8.dp))
            Text(if (photo == null) "हाथी की फोटो चुनें"
                else "फोटो चुनी गई है")
        }

        Button(
            onClick = {
                message = if (location.isBlank() ||
                    count.toIntOrNull()?.let { it < 1 } != false) {
                    "कृपया सही स्थान और हाथियों की संख्या भरें।"
                } else {
                    "रिपोर्ट तैयार है। भेजने की ऑनलाइन सुविधा अभी नहीं जुड़ी है।"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Send, null)
            Spacer(Modifier.width(8.dp))
            Text("रिपोर्ट भेजें")
        }

        if (message.isNotEmpty()) {
            Text(message, color = Forest)
        }
    }
}

@Composable
fun SafetyScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(18.dp)) {
        Text("सुरक्षा निर्देश", fontSize = 24.sp,
            fontWeight = FontWeight.Bold, color = Forest)
        Spacer(Modifier.height(12.dp))
        Text("1. हाथी से सुरक्षित दूरी बनाए रखें।")
        Text("2. हाथी को घेरने या भगाने की कोशिश न करें।")
        Text("3. बच्चों को बाहर न जाने दें।")
        Text("4. वन विभाग को सूचना दें।")
    }
}
