package com.example

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MeetScreen(viewModel: CoinLiveViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF030B19))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Meet & VIP Streamers", color = Color(0xFFFFD700), fontSize = 22.sp, fontWeight = FontWeight.Bold)
            IconButton(onClick = { viewModel.navigateTo(Screen.RECHARGE) }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🪙", fontSize = 14.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("${viewModel.balance}", color = Color(0xFFFFD700), fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "👑 Follow / Unfollow (फॉलो / अनफॉलो) & Paid Video Calls",
            color = Color.White,
            fontSize = 13.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(viewModel.streamers.value) { streamer ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF101F38), RoundedCornerShape(15.dp))
                        .border(1.dp, if (streamer.isOnline) Color(0xFF20FF55) else Color(0xFF456789), RoundedCornerShape(15.dp))
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.size(60.dp)) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape)
                                .background(Color(android.graphics.Color.parseColor("#${streamer.avatarColor}"))),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Person, contentDescription = "Profile", tint = Color.White, modifier = Modifier.size(36.dp))
                        }
                        Box(
                            modifier = Modifier
                                .size(14.dp)
                                .background(if (streamer.isOnline) Color(0xFF20FF55) else Color.Gray, CircleShape)
                                .border(2.dp, Color(0xFF101F38), CircleShape)
                                .align(Alignment.BottomEnd)
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(streamer.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("(${streamer.age})", color = Color.Gray, fontSize = 14.sp)
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            if (streamer.isOnline) "🟢 Online • ⭐ ${streamer.rating}" else "🔴 Offline",
                            color = if (streamer.isOnline) Color(0xFF20FF55) else Color.Gray,
                            fontSize = 12.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text("🪙 ${streamer.callRate} Coins / call", color = Color(0xFFFFD700), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }

                    // Follow / Unfollow button ("unfolo kholo")
                    Button(
                        onClick = { viewModel.toggleFollow(streamer.id) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (streamer.isFollowing) Color.Gray else Color(0xFFFF00D4)
                        ),
                        shape = RoundedCornerShape(16.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.height(36.dp)
                    ) {
                        Text(
                            if (streamer.isFollowing) "Following" else "Follow",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Video / Audio Call Buttons
                    IconButton(
                        onClick = { viewModel.startCall(streamer, true) },
                        modifier = Modifier
                            .size(38.dp)
                            .background(Color(0xFF20FF55), CircleShape)
                    ) {
                        Icon(Icons.Default.Videocam, contentDescription = "Call", tint = Color.Black, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }
}
