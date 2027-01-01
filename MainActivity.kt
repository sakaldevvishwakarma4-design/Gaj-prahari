
package in.gajprahari.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView

private val Forest = Color(0xFF174B35)
private val Pale = Color(0xFFEAF3EC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Configuration.getInstance().userAgentValue = packageName

        setContent {
            GajPrahariApp()
        }
    }
}

@Composable
fun GajPrahariApp() {
    var tab by remember { mutableIntStateOf(0) }

    MaterialTheme(
        colorScheme = lightColorScheme(primary = Forest)
    ) {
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
    Column(
        modifier.fillMaxSize().padding(16.dp)
    ) {
        Text(
            "🐘 गज प्रहरी",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Forest
        )

        Text("गांव की सुरक्षा, सबकी जिम्मेदारी")

        Spacer(Modifier.height(12.dp))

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
                Text("हाथी की स्थिति")
                Text("अभी कोई सत्यापित लाइव अलर्ट उपलब्ध नहीं है।")
            }
        }

        Spacer(Modifier.height(12.dp))

        Text(
            "क्षेत्र का नक्शा",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )

        Spacer(Modifier.height(8.dp))

        OpenStreetMap(
            Modifier.fillMaxWidth().weight(1f)
        )
    }
}

@Composable
fun OpenStreetMap(modifier: Modifier = Modifier) {
    val mapView = rememberval context = androidx.compose.ui.platform.LocalContext.current
val mapView = remember {
    MapView(context).apply { {
        MapView(androidx.compose.ui.platform.LocalContext.current).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(12.0)
            controller.setCenter(GeoPoint(23.45, 83.00))
        }
    }

    AndroidView(
        factory = { mapView },
        modifier = modifier
    )

    DisposableEffect(mapView) {
        mapView.onResume()
        onDispose {
            mapView.onPause()
        }
    }
}

@Composable
fun ReportScreen(modifier: Modifier = Modifier) {
    Column(
        modifier.fillMaxSize().padding(18.dp)
    ) {
        Text(
            "हाथी दिखने की रिपोर्ट",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Forest
        )
        Text("सुरक्षित दूरी से हाथी की सूचना दर्ज करें।")
        Spacer(Modifier.height(12.dp))
        Text("रिपोर्ट भेजने की सुविधा अगले चरण में जोड़ी जाएगी।")
    }
}

@Composable
fun SafetyScreen(modifier: Modifier = Modifier) {
    Column(
        modifier.fillMaxSize().padding(18.dp)
    ) {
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
