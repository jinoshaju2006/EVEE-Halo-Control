package com.evo.eveehalocontrol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Ink
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Spacer(Modifier.height(10.dp))
                Text("EVEE", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                Text("HALO CONTROL", color = Purple, fontSize = 29.sp, fontWeight = FontWeight.ExtraBold)
                Text("Your lighting companion", color = Muted, fontSize = 14.sp)

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Panel)
                ) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("DEVICE STATUS", color = Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.weight(1f))
                            Text("PROTOTYPE", color = Purple, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                        Text("Infinix Note 50s 5G", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                        Text("Model X6870 · Android 16", color = Muted, fontSize = 13.sp)
                        Text(
                            "Hardware connection not verified yet",
                            color = Color(0xFFFFD27A),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            "The phone includes Active Halo Lighting, but this prototype does not yet have a confirmed system interface to operate the physical LEDs.",
                            color = Muted,
                            fontSize = 13.sp
                        )
                    }
                }

                Text("LIGHTING MODES", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                ModeCard("Manual control", "On / off and custom colour", "Waiting for hardware driver")
                ModeCard("Music mode", "React to audio playback", "Not available yet")
                ModeCard("Video mode", "Lighting while recording", "Not available yet")
                ModeCard("Gaming mode", "Game-aware lighting rules", "Not available yet")

                Spacer(Modifier.weight(1f))
                Text(
                    "EVEE · Developed by EVO/Jino",
                    color = Muted,
                    fontSize = 11.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}

@Composable
private fun ModeCard(title: String, subtitle: String, status: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Panel)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                Text(subtitle, color = Muted, fontSize = 12.sp)
                Text(status, color = Purple, fontSize = 11.sp)
            }
            Text("•••", color = Muted, fontWeight = FontWeight.Bold)
        }
    }
}
