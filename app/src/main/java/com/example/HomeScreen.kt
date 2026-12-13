package com.example

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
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
fun HomeScreen(viewModel: CoinLiveViewModel) {
    val formatter = NumberFormat.getNumberInstance(Locale("en", "IN"))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF030B19))
            .padding(12.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        listOf(Color(0xFF003C18), Color(0xFF001B10))
                    ),
                    shape = RoundedCornerShape(18.dp)
                )
                .border(2.dp, Color(0xFF20FF55), RoundedCornerShape(18.dp))
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("👑", fontSize = 24.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "COIN LIVE VIP",
                            color = Color(0xFFFFE000),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        "मोबाईल नं: +91 ${viewModel.mobileNumber} • Paid Calls",
                        color = Color.White,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                IconButton(onClick = { viewModel.logout() }) {
                    Icon(Icons.Default.Logout, contentDescription = "Logout", tint = Color.Red)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Profile & Balance Card
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF101F38), RoundedCornerShape(15.dp))
                .border(2.dp, Color(0xFF00D9FF), RoundedCornerShape(15.dp))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.size(64.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                        .background(Color(0xFFFF35E5)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Person, contentDescription = "Avatar", tint = Color.White, modifier = Modifier.size(40.dp))
                }
                Box(
                    modifier = Modifier
                        .size(14.dp)
                        .background(Color(0xFF20FF55), CircleShape)
                        .border(2.dp, Color(0xFF101F38), CircleShape)
                        .align(Alignment.BottomEnd)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "User ID : ${viewModel.userID}",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 2.dp)
                ) {
                    Text("🔴", fontSize = 10.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        "Online Status Active",
                        color = Color(0xFF20FF55),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Coin Balance Box
            Column(
                horizontalAlignment = Alignment.End,
                modifier = Modifier
                    .background(Color(0xFF071426), RoundedCornerShape(10.dp))
                    .border(1.dp, Color(0xFFFFD700), RoundedCornerShape(10.dp))
                    .padding(8.dp)
                    .clickable { viewModel.navigateTo(Screen.RECHARGE) }
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🪙", fontSize = 14.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        "Coin Balance",
                        color = Color(0xFF00D9FF),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    "🪙 ${formatter.format(viewModel.balance)}",
                    color = Color(0xFFFFD700),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Menu Grid (including Girls Profiles, Video/Audio Call, Call History, Recharge)
        val menuItems = listOf(
            Triple("लड़कियों की प्रोफाइल", Icons.Default.People, Screen.STREAMERS),
            Triple("वीडियो / ऑडियो कॉल", Icons.Default.Videocam, Screen.STREAMERS),
            Triple("कॉल हिस्ट्री", Icons.Default.PhoneCallback, Screen.CALL_HISTORY),
            Triple("कॉइन रिचार्ज", Icons.Default.MonetizationOn, Screen.RECHARGE),
            Triple("Chat Room", Icons.Default.Chat, Screen.CHAT_ROOM),
            Triple("Lucky Rewards", Icons.Default.CardGiftcard, Screen.REWARDS),
            Triple("Leaderboard", Icons.Default.EmojiEvents, Screen.LEADERBOARD),
            Triple("My Profile", Icons.Default.AccountCircle, Screen.PROFILE)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.height(180.dp)
        ) {
            items(menuItems) { item ->
                Column(
                    modifier = Modifier
                        .background(
                            brush = Brush.verticalGradient(
                                listOf(Color(0xFF142B48), Color(0xFF071426))
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .border(1.dp, Color(0xFF00CFFF), RoundedCornerShape(12.dp))
                        .clickable { viewModel.navigateTo(item.third) }
                        .padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        item.second,
                        contentDescription = item.first,
                        tint = Color(0xFFFFD700),
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        item.first,
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // No Free Calls Notice Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        listOf(Color(0xFF5A0014), Color(0xFF200008))
                    ),
                    shape = RoundedCornerShape(15.dp)
                )
                .border(2.dp, Color(0xFFE51B23), RoundedCornerShape(15.dp))
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "⚠️ कोई फ्री वीडियो कॉल नहीं (No Free Calls)",
                    color = Color(0xFFFFE000),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "सभी वीडियो और ऑडियो कॉल पैड (Paid) हैं। कॉल करने के लिए पर्याप्त कॉइन होना अनिवार्य है।",
                    color = Color.White,
                    fontSize = 12.sp,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}
