package com.example

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.WorkspacePremium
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
fun FrameShopScreen(viewModel: CoinLiveViewModel, onBack: () -> Unit) {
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
            Text("Avatar Frames & Entry Effects", color = Color(0xFFFFD700), fontSize = 18.sp, fontWeight = FontWeight.Bold)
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
            "✨ Select or Purchase VIP Avatar Frames & Room Entry Effects (ID: 0786)",
            color = Color.White,
            fontSize = 13.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(viewModel.availableFrames.value) { frame ->
                val isActive = viewModel.activeFrame.value.id == frame.id

                Column(
                    modifier = Modifier
                        .background(Color(0xFF101F38), RoundedCornerShape(16.dp))
                        .border(
                            2.dp,
                            if (isActive) Color(0xFFFFD700) else Color(0xFF00CFFF).copy(alpha = 0.5f),
                            RoundedCornerShape(16.dp)
                        )
                        .padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(70.dp)
                            .clip(CircleShape)
                            .background(Color(android.graphics.Color.parseColor("#${frame.colorHex}"))),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.WorkspacePremium, contentDescription = "Frame", tint = Color.White, modifier = Modifier.size(40.dp))
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(frame.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        if (frame.isUnlocked) "Unlocked" else "🪙 ${frame.priceCoins} Coins",
                        color = if (frame.isUnlocked) Color(0xFF20FF55) else Color(0xFFFFD700),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { viewModel.selectFrame(frame) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isActive) Color(0xFF20FF55) else if (frame.isUnlocked) Color(0xFFFF00D4) else Color(0xFFFFD700)
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            if (isActive) "Active ✓" else if (frame.isUnlocked) "Equip" else "Unlock",
                            color = if (isActive || !frame.isUnlocked) Color.Black else Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }
    }
}
