package com.example

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.HeadsetMic
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat
import java.util.Locale

@Composable
fun RechargeScreen(viewModel: CoinLiveViewModel, onBack: () -> Unit) {
    val formatter = NumberFormat.getNumberInstance(Locale("en", "IN"))
    var showSuccessDialog by remember { mutableStateOf<String?>(null) }
    var selectedPaymentMethod by remember { mutableStateOf("Google Pay / PhonePe (UPI)") }

    val paymentMethods = listOf(
        "Google Pay / PhonePe (UPI)",
        "Paytm UPI",
        "Net Banking",
        "Credit / Debit Card"
    )

    val packs = listOf(
        Pair(10000, 115),
        Pair(20000, 230),
        Pair(30000, 345),
        Pair(40000, 460),
        Pair(50000, 575),
        Pair(60000, 690),
        Pair(70000, 805),
        Pair(80000, 920),
        Pair(90000, 1035),
        Pair(100000, 1150)
    )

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
            Text("Coin Recharge (Super Admin: 0786)", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            IconButton(onClick = { viewModel.showDialog("Recharge Support Active") }) {
                Icon(Icons.Default.HeadsetMic, contentDescription = "Support", tint = Color(0xFF00FF55))
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Header Banner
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
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🪙 💳 🪙", fontSize = 28.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    "INSTANT COIN RECHARGE",
                    color = Color(0xFFFFE000),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "Google Pay, PhonePe, Paytm, UPI & Cards Active",
                    color = Color.White,
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Payment Method Selector
        Text("💳 Select Payment Method", color = Color(0xFFFFD700), fontSize = 15.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            paymentMethods.forEach { method ->
                val isSelected = selectedPaymentMethod == method
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (isSelected) Color(0xFF142B48) else Color(0xFF101F38), RoundedCornerShape(10.dp))
                        .border(1.dp, if (isSelected) Color(0xFF20FF55) else Color(0xFF456789), RoundedCornerShape(10.dp))
                        .clickable { selectedPaymentMethod = method }
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Payment, contentDescription = method, tint = if (isSelected) Color(0xFF20FF55) else Color.Gray)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(method, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                    RadioButton(
                        selected = isSelected,
                        onClick = { selectedPaymentMethod = method },
                        colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF20FF55))
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Packages Grid
        Text(
            "💰 COIN RECHARGE PACKAGES",
            color = Color(0xFFFFD700),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            packs.chunked(2).forEach { rowPacks ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowPacks.forEach { pack ->
                        val coinVal = pack.first
                        val priceVal = pack.second
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .background(
                                    brush = Brush.linearGradient(
                                        listOf(Color(0xFF142B48), Color(0xFF071426))
                                    ),
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .border(1.dp, Color(0xFF00CFFF), RoundedCornerShape(14.dp)),
                            colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    "🪙 ${coinVal / 1000}K Coin",
                                    color = Color(0xFFFFD700),
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    "₹ ${formatter.format(priceVal)}",
                                    color = Color.White,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = {
                                        viewModel.rechargeCoins(coinVal.toLong(), priceVal)
                                        showSuccessDialog = "Successfully recharged ${formatter.format(coinVal)} Coins for ₹${formatter.format(priceVal)} via $selectedPaymentMethod!"
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE51B23)),
                                    shape = RoundedCornerShape(9.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Pay Now", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                }
                            }
                        }
                    }
                    if (rowPacks.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }

    if (showSuccessDialog != null) {
        AlertDialog(
            onDismissRequest = { showSuccessDialog = null },
            title = { Text("🎉 Payment Successful!", color = Color(0xFFFFD700)) },
            text = { Text(showSuccessDialog!!, color = Color.White) },
            confirmButton = {
                Button(
                    onClick = { showSuccessDialog = null },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00FF55))
                ) {
                    Text("OK", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            containerColor = Color(0xFF101F38)
        )
    }
}
