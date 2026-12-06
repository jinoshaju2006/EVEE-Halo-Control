package com.evo.eveehalocontrol

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF090810)
private val Panel = Color(0xFF171421)
private val Purple = Color(0xFF9B6CFF)
private val Muted = Color(0xFFB8B2C8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HaloHome() }
    }
}

@Composable
private fun HaloHome() {
    val context = LocalContext.current

    fun openPhoneSettings(feature: String) {
        Toast.makeText(context, "In Settings, search for Active Halo Lighting. Find: $feature", Toast.LENGTH_LONG).show()
        runCatching {
            context.startActivity(Intent(Settings.ACTION_SETTINGS))
        }.onFailure {
            Toast.makeText(context, "Could not open Android Settings", Toast.LENGTH_SHORT).show()
        }
    }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Ink) {
            Column(
                modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Spacer(Modifier.height(6.dp))
                Text("EVEE", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                Text("HALO CONTROL", color = Purple, fontSize = 29.sp, fontWeight = FontWeight.ExtraBold)
                Text("Quick access for your Infinix Active Halo", color = Muted, fontSize = 14.sp)

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Panel)
                ) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("CONNECTED DEVICE", color = Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("Infinix Note 50s 5G", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                        Text("X6870 · Android 16 / XOS 16", color = Muted, fontSize = 13.sp)
                        Text("Halo is enabled on your phone. Direct third-party LED control is not yet verified.", color = Color(0xFFFFD27A), fontSize = 13.sp)
                        Button(
                            onClick = { openPhoneSettings("the Halo options you want") },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Purple)
                        ) {
                            Text("OPEN PHONE SETTINGS", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Text("When Settings opens, search for Active Halo Lighting.", color = Muted, fontSize = 12.sp)
                    }
                }

                Text("QUICK ACCESS", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                ModeCard("Manual Halo settings", "Open the system Halo master switch", "Open Settings") { openPhoneSettings("the Active Halo master switch") }
                ModeCard("Music / audio", "Check available audio and notification lighting options", "Open Settings") { openPhoneSettings("audio or notification lighting options") }
                ModeCard("Video recording", "Check camera lighting options provided by XOS", "Open Settings") { openPhoneSettings("camera or recording lighting options") }
                ModeCard("Gaming", "Manage the Start of Games Halo trigger", "Open Settings") { openPhoneSettings("Start of Games") }
                ModeCard("Light duration", "Change the duration supported by XOS", "Open Settings") { openPhoneSettings("Light Effect Duration") }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Panel)
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("IMPORTANT", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text(
                            "XOS currently owns the Halo controls. Android has no standard public API for this Infinix hardware. These buttons open the real phone settings; they do not claim to switch the LED themselves.",
                            color = Muted, fontSize = 12.sp
                        )
                    }
                }
                Text("EVEE · Developed by EVO/Jino", color = Muted, fontSize = 11.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun ModeCard(title: String, subtitle: String, action: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Panel)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                Text(subtitle, color = Muted, fontSize = 12.sp)
            }
            Text(action, color = Purple, fontWeight = FontWeight.Bold, fontSize = 11.sp)
        }
    }
}