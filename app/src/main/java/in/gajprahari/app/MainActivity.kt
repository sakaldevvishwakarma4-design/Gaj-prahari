
package `in`.gajprahari.app

import android.os.Bundle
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

private val Forest = Color(0xFF174B35)
private val Gold = Color(0xFFFFC857)
private val Pale = Color(0xFFEAF3EC)

class MainActivity : ComponentActivity() {

    var osmMap: MapView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Configuration.getInstance().userAgentValue = packageName

        setContent {
            GajPrahariApp()
        }
    }

    override fun onResume() {
        super.onResume()
        osmMap?.onResume()
    }

    override fun onPause() {
        osmMap?.onPause()
        super.onPause()
    }

    override fun onDestroy() {
        osmMap?.onDetach()
        osmMap = null
        super.onDestroy()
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
fun ElephantMap(modifier: Modifier = Modifier) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            MapView(context).apply {
                (context as? MainActivity)?.osmMap = this

                setTileSource(TileSourceFactory.MAPNIK)
                setMultiTouchControls(true)
                setBuiltInZoomControls(true)

                controller.setZoom(9.5)
                controller.setCenter(GeoPoint(23.63, 83.43))

                val places = listOf(
                    Triple("भगवानपुर", 23.631292, 83.262989),
                    Triple("वाड्रफनगर", 23.7377, 83.2229),
                    Triple("बलरामपुर", 23.605, 83.617)
                )

                places.forEach { place ->
                    val marker = Marker(this)
                    marker.position = GeoPoint(place.second, place.third)
                    marker.title = place.first
                    marker.setAnchor(
                        Marker.ANCHOR_CENTER,
                        Marker.ANCHOR_BOTTOM
                    )
                    overlays.add(marker)
                }

                invalidate()
            }
        }
    )
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Column(
        modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = Forest
            )
        ) {
            Column(
                Modifier.fillMaxWidth().padding(20.dp)
            ) {
                Text("🐘", fontSize = 48.sp)
                Text(
                    "गज प्रहरी",
                    color = Gold,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "गांव की सुरक्षा, सबकी जिम्मेदारी",
                    color = Color.White
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            "छत्तीसगढ़ • बलरामपुर जिला",
            color = Forest,
            fontWeight = FontWeight.Bold
        )

        Text("भगवानपुर • वाड्रफनगर • आसपास के गाँव")

        Spacer(Modifier.height(14.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Pale
            )
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    "🚨 हाथी अलर्ट",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "अभी कोई सत्यापित लाइव हाथी अलर्ट उपलब्ध नहीं है।"
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            "🗺️ बलरामपुर जिले का नक्शा",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Forest
        )

        Spacer(Modifier.height(8.dp))

        Card {
            ElephantMap(
                Modifier.fillMaxWidth().height(350.dp)
            )
        }

        Spacer(Modifier.height(10.dp))
        Text("नक्शे पर स्थान देखने के लिए मार्कर दबाएँ।")
        Text("नक्शा चलाने के लिए इंटरनेट चालू रखें।")
    }
}

@Composable
fun ReportScreen(modifier: Modifier = Modifier) {
    var location by remember { mutableStateOf("") }
    var count by remember { mutableStateOf("1") }
    var details by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier
            .fillMaxSize()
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
            minLines = 3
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

        Text(message, color = Forest)
    }
}

@Composable
fun SafetyScreen(modifier: Modifier = Modifier) {
    Column(
        modifier.fillMaxSize().padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            "सुरक्षा निर्देश",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Forest
        )

        Text("1. हाथी से सुरक्षित दूरी बनाए रखें।")
        Text("2. हाथी को घेरने या भगाने की कोशिश न करें।")
        Text("3. बच्चों को बाहर न जाने दें।")
        Text("4. वन विभाग को सूचना दें।")
        Text("5. हाथी के पास जाकर फोटो न बनाएं।")
    }
}
