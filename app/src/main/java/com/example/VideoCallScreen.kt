package com.example

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
fun VideoCallScreen(viewModel: CoinLiveViewModel, onEndCall: () -> Unit) {
    var isMuted by remember { mutableStateOf(false) }
    var isSpeaker by remember { mutableStateOf(true) }
    var isCameraOn by remember { mutableStateOf(true) }
    val streamer = viewModel.activeStreamer

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF070F1E))
    ) {
        // Main Video Background (Streamer Video Feed)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        listOf(Color(0xFF8B1E41), Color(0xFF230712), Color(0xFF030B19))
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(160.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE91E63)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = "Streamer",
                        tint = Color.White,
                        modifier = Modifier.size(110.dp)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    streamer?.name ?: "Sonia Live VIP",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Paid Video Call • 🪙 ${streamer?.callRate ?: 500} Coins",
                    color = Color(0xFFFFD700),
                    fontSize = 14.sp
                )
            }
        }

        // Top Bar: Online status, Timer
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .align(Alignment.TopCenter),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier
                    .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .background(Color(0xFF20FF55), CircleShape)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Online", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }

            Row(
                modifier = Modifier
                    .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Timer, contentDescription = "Timer", tint = Color.White, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("00:02:15", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Floating Self Camera View (Top Right)
        Box(
            modifier = Modifier
                .padding(top = 70.dp, end = 16.dp)
                .size(width = 90.dp, height = 120.dp)
                .background(Color.DarkGray, RoundedCornerShape(12.dp))
                .border(2.dp, Color(0xFFFFD700), RoundedCornerShape(12.dp))
                .align(Alignment.TopEnd),
            contentAlignment = Alignment.Center
        ) {
            if (isCameraOn) {
                Icon(Icons.Default.Person, contentDescription = "Self", tint = Color.White, modifier = Modifier.size(50.dp))
            } else {
                Text("Camera OFF", color = Color.Red, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.7f))
                    .padding(2.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("You", color = Color(0xFFFFD700), fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Bottom Controls Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(Color.Black.copy(alpha = 0.8f))
                .padding(vertical = 20.dp, horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Mute / Mic
            CallControlButton(
                icon = if (isMuted) Icons.Default.MicOff else Icons.Default.Mic,
                label = "Mic",
                isActive = isMuted
            ) { isMuted = !isMuted }

            // Speaker
            CallControlButton(
                icon = if (isSpeaker) Icons.Default.VolumeUp else Icons.Default.VolumeOff,
                label = "Speaker",
                isActive = isSpeaker
            ) { isSpeaker = !isSpeaker }

            // End Call
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                IconButton(
                    onClick = onEndCall,
                    modifier = Modifier
                        .size(56.dp)
                        .background(Color(0xFFE51B23), CircleShape)
                ) {
                    Icon(Icons.Default.CallEnd, contentDescription = "End", tint = Color.White)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text("End", color = Color.White, fontSize = 12.sp)
            }

            // Camera ON/OFF
            CallControlButton(
                icon = if (isCameraOn) Icons.Default.Videocam else Icons.Default.VideocamOff,
                label = "Camera",
                isActive = !isCameraOn
            ) { isCameraOn = !isCameraOn }

            // Gift
            CallControlButton(
                icon = Icons.Default.CardGiftcard,
                label = "Gift",
                isActive = false
            ) {
                viewModel.showDialog("Send Gift to Streamer")
            }
        }
    }
}
