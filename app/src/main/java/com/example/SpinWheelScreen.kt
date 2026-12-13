package com.example

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SpinWheelScreen(viewModel: CoinLiveViewModel, onBack: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    listOf(Color(0xFF142B48), Color(0xFF030B19), Color(0xFF200020))
                )
            )
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
                Text("🎡 Lucky Spin Wheel", color = Color(0xFFFFD700), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                IconButton(onClick = { viewModel.navigateTo(Screen.RECHARGE) }) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("🪙", fontSize = 14.sp)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("${viewModel.balance}", color = Color(0xFFFFD700), fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Wheel Graphic representation
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(240.dp)
                        .background(
                            brush = Brush.radialGradient(
                                listOf(Color(0xFFFF35E5), Color(0xFF7B1FA2), Color(0xFF071426))
                            ),
                            shape = CircleShape
                        )
                        .border(4.dp, Color(0xFFFFD700), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Casino, contentDescription = "Spin", tint = Color(0xFFFFD700), modifier = Modifier.size(70.dp))
                        Spacer(modifier = Modifier.height(10.dp))
                        Text("WIN UP TO", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text("10,000 COINS", color = Color(0xFFFFD700), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    "स्पिन घुमाएं और मुफ्त कॉइन्स जीतें!\n(ID: 0786 - Lucky Rewards Active)",
                    color = Color.White,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )
            }

            // Spin Button
            Button(
                onClick = { viewModel.spinLuckyWheel() },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF20FF55)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    "SPIN NOW (FREE / BONUS)",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }
    }
}
