package in.gajprahari.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Forest = Color(0xFF174B35)
private val Leaf = Color(0xFF2E7D52)
private val Pale = Color(0xFFEAF3EC)
private val Amber = Color(0xFFFFC857)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GajPrahariApp(
            onCallForest = { startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:7587301686"))) }
        ) }
    }
}

@Composable
fun GajPrahariApp(onCallForest: () -> Unit) {
    var tab by remember { mutableStateOf(0) }
    var reportText by remember { mutableStateOf("") }
    var reportSent by remember { mutableStateOf(false) }
    MaterialTheme(colorScheme = lightColorScheme(primary = Forest, secondary = Leaf, background = Color(0xFFF7FAF7))) {
        Scaffold(
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    NavigationBarItem(selected = tab == 0, onClick = { tab = 0 }, icon = { Icon(Icons.Default.Home, null) }, label = { Text("होम") })
                    NavigationBarItem(selected = tab == 1, onClick = { tab = 1 }, icon = { Icon(Icons.Default.Campaign, null) }, label = { Text("रिपोर्ट") })
                    NavigationBarItem(selected = tab == 2, onClick = { tab = 2 }, icon = { Icon(Icons.Default.Shield, null) }, label = { Text("सुरक्षा") })
                }
            }
        ) { padding ->
            when (tab) {
                0 -> HomeScreen(Modifier.padding(padding), onCallForest)
                1 -> ReportScreen(Modifier.padding(padding), reportText, { reportText = it }, reportSent, { reportSent = true })
                else -> SafetyScreen(Modifier.padding(padding), onCallForest)
            }
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier, onCallForest: () -> Unit) {
    LazyColumn(modifier.fillMaxSize().padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("गज प्रहरी", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Forest)
                    Text("गांव की सुरक्षा, सबकी जिम्मेदारी", color = Color.Gray)
                }
                Text("🐘", fontSize = 42.sp)
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Pale), shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.padding(18.dp)) {
                    Text("आपका क्षेत्र", color = Leaf, fontWeight = FontWeight.SemiBold)
                    Text("भगवानपुर • वाड्रफनगर • बलरामपुर", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Forest)
                    Spacer(Modifier.height(8.dp))
                    Text("अभी कोई सत्यापित लाइव हाथी अलर्ट उपलब्ध नहीं है।", color = Color(0xFF6B4E16))
                    Text("यह ऐप शुरुआती डेमो है; यहां दिखाई गई स्थिति लाइव डेटा नहीं है।", fontSize = 12.sp, color = Color.DarkGray)
                }
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3D8)), shape = RoundedCornerShape(18.dp)) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Warning, contentDescription = null, tint = Color(0xFF9A6200), modifier = Modifier.size(30.dp))
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("रात में विशेष सावधानी", fontWeight = FontWeight.Bold, color = Color(0xFF704600))
                        Text("हाथी दिखे तो दूरी बनाए रखें। पास न जाएँ और उसे भगाने की कोशिश न करें।", color = Color(0xFF704600))
                    }
                }
            }
        }
        item {
            Text("त्वरित सहायता", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Forest)
            Button(onClick = onCallForest, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)) {
                Icon(Icons.Default.Call, null); Spacer(Modifier.width(8.dp)); Text("वन विभाग को कॉल करें")
            }
            Text("कॉल करने से पहले नंबर की पुष्टि स्थानीय वन विभाग से कर लें।", fontSize = 12.sp, color = Color.Gray)
        }
        item { Text("हाल की गतिविधि", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Forest) }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Info, null, tint = Leaf)
                    Spacer(Modifier.width(10.dp))
                    Text("अभी कोई सत्यापित रिपोर्ट दर्ज नहीं है। गांव के जिम्मेदार व्यक्ति या वन विभाग की पुष्टि के बाद ही सूचना साझा करें।")
                }
            }
        }
        item { Spacer(Modifier.height(12.dp)) }
    }
}

@Composable
fun ReportScreen(modifier: Modifier, reportText: String, onText: (String) -> Unit, sent: Boolean, onSend: () -> Unit) {
    Column(modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("हाथी दिखने की सूचना", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Forest)
        Text("सुरक्षित दूरी से ही रिपोर्ट करें। हाथी के पास जाकर फोटो या वीडियो न लें।")
        OutlinedTextField(value = reportText, onValueChange = onText, modifier = Modifier.fillMaxWidth(), label = { Text("स्थान और क्या देखा (विवरण)") }, minLines = 4)
        Button(onClick = onSend, enabled = reportText.isNotBlank(), modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Send, null); Spacer(Modifier.width(8.dp)); Text("डेमो रिपोर्ट तैयार करें") }
        if (sent) {
            Card(colors = CardDefaults.cardColors(containerColor = Pale)) {
                Text("यह केवल आपके फोन पर डेमो पुष्टि है। रिपोर्ट वन विभाग को नहीं भेजी गई है। वास्तविक भेजने के लिए सुरक्षित सर्वर/वन विभाग एकीकरण जरूरी है।", Modifier.padding(16.dp), color = Forest)
            }
        }
    }
}

@Composable
fun SafetyScreen(modifier: Modifier, onCallForest: () -> Unit) {
    LazyColumn(modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { Text("सुरक्षा निर्देश", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Forest) }
        val tips = listOf(
            "हाथी दिखे तो तुरंत सुरक्षित दूरी बनाएँ और घर/पक्की इमारत में रहें।",
            "हाथी को घेरें नहीं, रास्ता न रोकें और भगाने के लिए पटाखे या तेज शोर न करें।",
            "बच्चों और पालतू पशुओं को बाहर न जाने दें।",
            "हाथी की फोटो लेने के लिए नजदीक न जाएँ।",
            "स्थानीय वनरक्षक/वन विभाग को सुरक्षित जगह से सूचना दें।"
        )
        items(tips.size) { i ->
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                    Text("•", color = Leaf, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(10.dp))
                    Text(tips[i])
                }
            }
        }
        item {
            OutlinedButton(onClick = onCallForest, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Default.Call, null); Spacer(Modifier.width(8.dp)); Text("वन विभाग को कॉल करें")
            }
        }
    }
}
