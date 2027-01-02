
package `in`.gajprahari.app

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebChromeClient
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.viewinterop.AndroidView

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
fun MapView(modifier: Modifier = Modifier) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            WebView(context).apply {
                setBackgroundColor(android.graphics.Color.WHITE)

                settings.javaScriptEnabled = true
                settings.domStorageEnabled = true
                settings.loadsImagesAutomatically = true
                settings.useWideViewPort = true
                settings.loadWithOverviewMode = true
                settings.javaScriptCanOpenWindowsAutomatically = true

                webViewClient = WebViewClient()
                webChromeClient = WebChromeClient()

                loadUrl(
                    "https://www.openstreetmap.org/" +
                    "?mlat=23.55&mlon=83.35#map=10/23.55/83.35"
                )
            }
        }
    )
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(16.dp)) {
        Text(
            "🐘 गज प्रहरी",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Forest
        )
        Text("गांव की सुरक्षा, सबकी जिम्मेदारी")
        Spacer(Modifier.height(10.dp))
        Text(
            "भगवानपुर • वाड्रफनगर • बलरामपुर",
            fontWeight = FontWeight.Bold,
            color = Forest
        )
        Spacer(Modifier.height(12.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Pale
            )
        ) {
            Column(Modifier.padding(12.dp)) {
                Text("हाथी की स्थिति", fontWeight = FontWeight.Bold)
                Text("अभी कोई सत्यापित लाइव हाथी अलर्ट उपलब्ध नहीं है।")
            }
        }

        Spacer(Modifier.height(12.dp))
        Text("क्षेत्र का नक्शा", fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))

        MapView(
            Modifier.fillMaxWidth().weight(1f)
        )
    }
}

@Composable
fun ReportScreen(modifier: Modifier = Modifier) {
    var location by remember { mutableStateOf("") }
    var count by remember { mutableStateOf("1") }
    var details by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "हाथी दिखने की रिपोर्ट",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Forest
        )

        Text("हाथी दिखने की जगह का विवरण भरें।")

        MapView(
            Modifier.fillMaxWidth().height(300.dp)
        )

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

        Button(
            onClick = {
                message = if (
                    location.isBlank() ||
                    count.toIntOrNull()?.let { it > 0 } != true
                ) {
                    "सही स्थान और संख्या भरें।"
                } else {
                    "रिपोर्ट तैयार है। ऑनलाइन भेजने की सुविधा अभी बाकी है।"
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
        Text(
            "सुरक्षा निर्देश",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Forest
        )
        Spacer(Modifier.height(12.dp))
        Text("1. हाथी से सुरक्षित दूरी बनाए रखें।")
        Text("2. हाथी को घेरने या भगाने की कोशिश न करें।")
        Text("3. बच्चों को बाहर न जाने दें।")
        Text("4. वन विभाग को सूचना दें।")
    }
}
