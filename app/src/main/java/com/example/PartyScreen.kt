package com.example

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import java.text.NumberFormat
import java.util.Locale

@Composable
fun PartyScreen(viewModel: CoinLiveViewModel) {
    val formatter = NumberFormat.getNumberInstance(Locale("en", "IN"))
    var selectedCategory by remember { mutableStateOf("Hot") }
    val categories = listOf("New", "Hot", "Live", "Chat", "Game")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF030B19))
            .padding(12.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Top Bar: Party / Mine toggle & Country flag & Search
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("Party", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("Mine", color = Color.Gray, fontSize = 18.sp, fontWeight = FontWeight.Medium, modifier = Modifier.clickable { viewModel.navigateTo(Screen.ME_TAB) })
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("🇮🇳", fontSize = 20.sp)
                IconButton(onClick = { viewModel.showDialog("Search Party Rooms") }) {
                    Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.White)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Banner: 2026 Annual Celebration
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp)
                .background(
                    brush = Brush.linearGradient(
                        listOf(Color(0xFF4A3500), Color(0xFF140D00), Color(0xFF000000))
                    ),
                    shape = RoundedCornerShape(16.dp)
                )
                .border(2.dp, Color(0xFFFFD700), RoundedCornerShape(16.dp))
                .clickable { viewModel.navigateTo(Screen.RECHARGE) }
                .padding(16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Column {
                Text("2026", color = Color(0xFFFFD700), fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Text("ANNUAL CELEBRATION", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))
                Text("Tap to Recharge & Win Big Rewards 🏆", color = Color(0xFF20FF55), fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Quick Feature Cards Row (Creators, Event Center, Fortune Gems, etc.)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            QuickFeatureCard("Creators", "Ranking", Icons.Default.EmojiEvents, Color(0xFFFF35E5), Modifier.weight(1f)) {
                viewModel.navigateTo(Screen.LEADERBOARD)
            }
            QuickFeatureCard("Event Center", "Reward", Icons.Default.CardGiftcard, Color(0xFFFFD700), Modifier.weight(1f)) {
                viewModel.navigateTo(Screen.REWARDS)
            }
            QuickFeatureCard("Fortune Gems", "🎮 2701", Icons.Default.Casino, Color(0xFF00CFFF), Modifier.weight(1f)) {
                viewModel.showDialog("Fortune Gems Gaming Room")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Category Tabs (New, Hot, Live, Chat, Game)
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { cat ->
                val isSelected = selectedCategory == cat
                Button(
                    onClick = { selectedCategory = cat },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSelected) Color(0xFFFF00D4) else Color(0xFF101F38)
                    ),
                    shape = RoundedCornerShape(20.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp)
                ) {
                    Text(
                        if (cat == "Hot") "🔥 Hot" else cat,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Party Rooms List
        val filteredRooms = if (selectedCategory == "Hot") viewModel.partyRooms else viewModel.partyRooms.filter { it.category == selectedCategory || selectedCategory == "Hot" }

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            filteredRooms.forEach { room ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF101F38), RoundedCornerShape(16.dp))
                        .border(1.dp, Color(0xFF00D9FF).copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                        .clickable { viewModel.enterPartyRoom(room) }
                        .padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Room Host Avatar
                        Box(
                            modifier = Modifier
                                .size(70.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(android.graphics.Color.parseColor("#${room.avatarColor}"))),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Person, contentDescription = "Host", tint = Color.White, modifier = Modifier.size(45.dp))
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("🇮🇳", fontSize = 14.sp)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(room.hostName, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(room.title, color = Color.LightGray, fontSize = 13.sp, maxLines = 1)
                            Spacer(modifier = Modifier.height(6.dp))
                            
                            // Audio seat mini icons preview
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                repeat(3) {
                                    Box(
                                        modifier = Modifier
                                            .size(24.dp)
                                            .background(Color(0xFF071426), CircleShape)
                                            .border(1.dp, Color(0xFFFFD700), CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(Icons.Default.Mic, contentDescription = "Mic", tint = Color(0xFFFFD700), modifier = Modifier.size(12.dp))
                                    }
                                }
                            }
                        }

                        // Listeners count badge
                        Box(
                            modifier = Modifier
                                .background(Color(0xFF00CFFF).copy(alpha = 0.2f), RoundedCornerShape(20.dp))
                                .border(1.dp, Color(0xFF00CFFF), RoundedCornerShape(20.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Mic, contentDescription = "Listeners", tint = Color(0xFF00CFFF), modifier = Modifier.size(12.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(formatter.format(room.listenerCount), color = Color(0xFF00CFFF), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun QuickFeatureCard(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(
        modifier = modifier
            .background(Color(0xFF101F38), RoundedCornerShape(14.dp))
            .border(1.dp, color.copy(alpha = 0.6f), RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icon, contentDescription = title, tint = color, modifier = Modifier.size(28.dp))
        Spacer(modifier = Modifier.height(4.dp))
        Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp, maxLines = 1)
        Text(subtitle, color = Color.Gray, fontSize = 10.sp)
    }
}
