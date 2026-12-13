package com.example

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
fun ProfileScreen(viewModel: CoinLiveViewModel, onBack: () -> Unit) {
    val formatter = NumberFormat.getNumberInstance(Locale("en", "IN"))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF030B19))
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Text("My Profile", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(48.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(Color(0xFFFF35E5)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Person, contentDescription = "Profile", tint = Color.White, modifier = Modifier.size(60.dp))
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("👑", fontSize = 20.sp)
            Spacer(modifier = Modifier.width(6.dp))
            Text("VIP Member", color = Color(0xFFFFD700), fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(6.dp))
        Text("User ID : ${viewModel.userID}", color = Color.White, fontSize = 16.sp)

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ProfileStatCard("Coin Balance", "🪙 ${formatter.format(viewModel.balance)}", Modifier.weight(1f))
            ProfileStatCard("VIP Status", "Active 👑", Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ProfileStatCard("Followers", "1,240", Modifier.weight(1f))
            ProfileStatCard("Following", "350", Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { viewModel.navigateTo(Screen.RECHARGE) },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD700)),
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("RECHARGE COINS NOW", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}

@Composable
fun ProfileStatCard(title: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(Color(0xFF101F38), RoundedCornerShape(12.dp))
            .border(1.dp, Color(0xFF00D9FF), RoundedCornerShape(12.dp))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, color = Color.Gray, fontSize = 13.sp)
        Spacer(modifier = Modifier.height(6.dp))
        Text(value, color = Color(0xFFFFD700), fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun LeaderboardScreen(viewModel: CoinLiveViewModel, onBack: () -> Unit) {
    val topUsers = listOf(
        LeaderboardUser(1, "Riya Queen", 250000, ""),
        LeaderboardUser(2, "Rohit 143", 180000, ""),
        LeaderboardUser(3, "Sonia 💖", 150000, ""),
        LeaderboardUser(4, "Priya Sharma", 95000, ""),
        LeaderboardUser(5, "Aman Verma", 75000, "")
    )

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
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Text("VIP Leaderboard", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Icon(Icons.Default.EmojiEvents, contentDescription = "Trophy", tint = Color(0xFFFFD700))
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.weight(1f)) {
            items(topUsers) { user ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF101F38), RoundedCornerShape(12.dp))
                        .border(1.dp, if (user.rank <= 3) Color(0xFFFFD700) else Color(0xFF00CFFF), RoundedCornerShape(12.dp))
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "#${user.rank}",
                        color = if (user.rank <= 3) Color(0xFFFFD700) else Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        modifier = Modifier.width(36.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color(0xFFFF35E5), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Person, contentDescription = "User", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(user.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text("🪙 ${user.coins} Coins", color = Color(0xFFFFD700), fontSize = 13.sp)
                    }
                    if (user.rank == 1) Text("👑", fontSize = 24.sp)
                }
            }
        }
    }
}

@Composable
fun RewardsScreen(viewModel: CoinLiveViewModel, onBack: () -> Unit) {
    var claimed by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF030B19))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Text("Lucky Rewards", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(48.dp))
        }

        Spacer(modifier = Modifier.height(30.dp))

        Box(
            modifier = Modifier
                .size(200.dp)
                .background(Color(0xFF142B48), CircleShape)
                .border(4.dp, Color(0xFFFFD700), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🎁", fontSize = 50.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Daily VIP Box", color = Color(0xFFFFD700), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("🪙 5,000 Coins", color = Color.White, fontSize = 14.sp)
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                if (!claimed) {
                    viewModel.rechargeCoins(5000L, 0)
                    claimed = true
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = if (claimed) Color.Gray else Color(0xFF20FF55)),
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                if (claimed) "Claimed Successfully! 🎉" else "CLAIM 5,000 FREE COINS",
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}

@Composable
fun VipMembershipScreen(viewModel: CoinLiveViewModel, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF030B19))
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Text("VIP Membership", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(48.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        listOf(Color(0xFF440052), Color(0xFF140020))
                    ),
                    shape = RoundedCornerShape(18.dp)
                )
                .border(2.dp, Color(0xFFFFD700), RoundedCornerShape(18.dp))
                .padding(20.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("👑", fontSize = 40.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text("VIP ELITE PASS", color = Color(0xFFFFD700), fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("• Unlimited Video Calls\n• Exclusive VIP Chat Room Access\n• 50% Bonus Coins on Recharge\n• Special Golden Crown Badge", color = Color.White, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(20.dp))
                Button(
                    onClick = { viewModel.showDialog("VIP Membership Active") },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD700)),
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("ACTIVE VIP MEMBER", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }
    }
}
