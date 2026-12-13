package com.example

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AudioCallScreen(viewModel: CoinLiveViewModel, onEndCall: () -> Unit) {
    var isMuted by remember { mutableStateOf(false) }
    var isSpeaker by remember { mutableStateOf(true) }
    val streamer = viewModel.activeStreamer

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    listOf(Color(0xFF070F1E), Color(0xFF142B48), Color(0xFF030B19))
                )
            )
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top Bar
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(top = 20.dp)) {
                Text("AUDIO CALL (VIP PAID)", color = Color(0xFFFFD700), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(10.dp).background(Color(0xFF20FF55), CircleShape))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Connected • 00:01:45", color = Color.White, fontSize = 13.sp)
                }
            }

            // Streamer Avatar & Name
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(140.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE91E63)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Person, contentDescription = "Streamer", tint = Color.White, modifier = Modifier.size(90.dp))
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    streamer?.name ?: "Sonia 💖",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "Coins Deducted: 🪙 ${streamer?.callRate ?: 500}",
                    color = Color(0xFFFFD700),
                    fontSize = 15.sp
                )
            }

            // Bottom Audio Controls
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 40.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CallControlButton(
                    icon = if (isMuted) Icons.Default.MicOff else Icons.Default.Mic,
                    label = "Mic",
                    isActive = isMuted
                ) { isMuted = !isMuted }

                CallControlButton(
                    icon = if (isSpeaker) Icons.Default.VolumeUp else Icons.Default.VolumeOff,
                    label = "Speaker",
                    isActive = isSpeaker
                ) { isSpeaker = !isSpeaker }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    IconButton(
                        onClick = onEndCall,
                        modifier = Modifier
                            .size(64.dp)
                            .background(Color(0xFFE51B23), CircleShape)
                    ) {
                        Icon(Icons.Default.CallEnd, contentDescription = "End", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("End", color = Color.White, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun CallControlButton(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, isActive: Boolean, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        IconButton(
            onClick = onClick,
            modifier = Modifier
                .size(48.dp)
                .background(if (isActive) Color(0xFF00FF55) else Color(0xFF1B2A4A), CircleShape)
        ) {
            Icon(icon, contentDescription = label, tint = if (isActive) Color.Black else Color.White)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, color = Color.White, fontSize = 12.sp)
    }
}
