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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PartyRoomScreen(viewModel: CoinLiveViewModel, onBack: () -> Unit) {
    val room = viewModel.activePartyRoom
    var showAnnouncement by remember { mutableStateOf(true) }
    var selectedSeatForAction by remember { mutableStateOf<Int?>(null) }
    var showGiftingDialog by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF070F1E))
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    androidx.compose.ui.graphics.Brush.verticalGradient(
                        listOf(Color(0xFF142B48), Color(0xFF070F1E), Color(0xFF030B19))
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {
            // Top Bar: Room Title, Super Admin ID (0786), Share Room Link, Close
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFF35E5)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Person, contentDescription = "Host", tint = Color.White, modifier = Modifier.size(16.dp))
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Column {
                        Text(room?.hostName ?: "Shiva Seller", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("Super Admin ID: 0786 • (${room?.seatCount ?: 10} Seats)", color = Color(0xFFFFD700), fontSize = 10.sp)
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { viewModel.shareRoomLink() },
                        modifier = Modifier
                            .size(32.dp)
                            .background(Color(0xFF00CFFF).copy(alpha = 0.3f), CircleShape)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = "Share Link", tint = Color(0xFF00CFFF), modifier = Modifier.size(16.dp))
                    }

                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(32.dp)
                            .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Top Badges
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    BadgeButton("Frame: ${viewModel.activeFrame.value.name}", Icons.Default.WorkspacePremium) {
                        viewModel.navigateTo(Screen.FRAME_SHOP)
                    }
                    BadgeButton("Lucky Spin", Icons.Default.Casino) {
                        viewModel.navigateTo(Screen.SPIN_WHEEL)
                    }
                }
                BadgeButton("Up to 1M 🪙", Icons.Default.CardGiftcard) {
                    viewModel.navigateTo(Screen.RECHARGE)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Dynamic Seats Grid
            val totalSeats = room?.seatCount ?: 10
            val seats = (1..totalSeats).toList()

            LazyVerticalGrid(
                columns = GridCells.Fixed(5),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(seats) { seatNum ->
                    val occupant = viewModel.partyRoomSeats.value[seatNum]
                    val isLocked = viewModel.lockedSeats.value.contains(seatNum)
                    val isAdmin = viewModel.roomAdmins.value.contains(seatNum)
                    val isOccupied = occupant != null

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable {
                            selectedSeatForAction = seatNum
                        }
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .background(
                                    if (isOccupied) Color(0xFFFF35E5).copy(alpha = 0.3f) else Color(0xFF101F38).copy(alpha = 0.8f),
                                    CircleShape
                                )
                                .border(
                                    2.dp,
                                    if (isLocked) Color(0xFFE51B23) else if (isOccupied) Color(0xFFFFD700) else Color(0xFF00D9FF).copy(alpha = 0.6f),
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isLocked) {
                                Icon(Icons.Default.Lock, contentDescription = "Locked", tint = Color(0xFFE51B23), modifier = Modifier.size(24.dp))
                            } else if (isOccupied) {
                                Icon(Icons.Default.Person, contentDescription = "User", tint = Color.White, modifier = Modifier.size(28.dp))
                                if (isAdmin) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .background(Color(0xFFFFD700), CircleShape)
                                            .size(14.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text("👑", fontSize = 8.sp)
                                    }
                                }
                            } else {
                                Icon(Icons.Default.MicNone, contentDescription = "Empty Seat", tint = Color(0xFF00CFFF), modifier = Modifier.size(22.dp))
                            }
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            if (isLocked) "Locked" else if (isOccupied) occupant!! else "No.$seatNum",
                            color = if (isLocked) Color(0xFFE51B23) else if (isOccupied) Color(0xFFFFD700) else Color.LightGray,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                    }
                }
            }

            // Announcement Box
            if (showAnnouncement) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Black.copy(alpha = 0.75f), RoundedCornerShape(14.dp))
                        .border(1.dp, Color(0xFFFFD700), RoundedCornerShape(14.dp))
                        .padding(10.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Super Admin ID: 0786 • Live Room Controls", color = Color(0xFFFFD700), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            IconButton(onClick = { showAnnouncement = false }, modifier = Modifier.size(18.dp)) {
                                Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White, modifier = Modifier.size(12.dp))
                            }
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text("• Gifting & Google Pay / PhonePe Recharge active\n• Tap seats for Admin / Lock / Kick controls", color = Color.White, fontSize = 11.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Bottom Audio Room Control Bar (Mic, Gift, Spin, Frames, Share)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF071426), RoundedCornerShape(30.dp))
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { viewModel.showDialog("Mic Toggled") }) {
                    Icon(Icons.Default.Mic, contentDescription = "Mic", tint = Color(0xFF20FF55))
                }
                // Gifting Button
                IconButton(onClick = { showGiftingDialog = true }) {
                    Icon(Icons.Default.CardGiftcard, contentDescription = "Gifting", tint = Color(0xFFFF35E5))
                }
                IconButton(onClick = { viewModel.navigateTo(Screen.SPIN_WHEEL) }) {
                    Icon(Icons.Default.Casino, contentDescription = "Spin Wheel", tint = Color(0xFFFFD700))
                }
                IconButton(onClick = { viewModel.navigateTo(Screen.FRAME_SHOP) }) {
                    Icon(Icons.Default.WorkspacePremium, contentDescription = "Frames", tint = Color(0xFF00CFFF))
                }
                IconButton(onClick = { viewModel.shareRoomLink() }) {
                    Icon(Icons.Default.Share, contentDescription = "Share", tint = Color.White)
                }
            }
        }
    }

    // Gifting Dialog
    if (showGiftingDialog) {
        AlertDialog(
            onDismissRequest = { showGiftingDialog = false },
            title = { Text("🎁 Send Gift (Super Admin: 0786)", color = Color(0xFFFFD700)) },
            text = {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.height(220.dp)
                ) {
                    items(viewModel.availableGifts) { gift ->
                        Column(
                            modifier = Modifier
                                .background(Color(0xFF101F38), RoundedCornerShape(12.dp))
                                .border(1.dp, Color(0xFFFF35E5), RoundedCornerShape(12.dp))
                                .clickable {
                                    viewModel.sendGift(gift, room?.hostName ?: "Host")
                                    showGiftingDialog = false
                                }
                                .padding(10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(gift.iconEmoji, fontSize = 28.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(gift.name, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Text("🪙 ${gift.coinPrice}", color = Color(0xFFFFD700), fontSize = 10.sp)
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { showGiftingDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF456789))
                ) {
                    Text("Close", color = Color.White)
                }
            },
            containerColor = Color(0xFF101F38)
        )
    }

    // Seat Action Dialog
    if (selectedSeatForAction != null) {
        val seatNum = selectedSeatForAction!!
        val isLocked = viewModel.lockedSeats.value.contains(seatNum)
        val occupant = viewModel.partyRoomSeats.value[seatNum]

        AlertDialog(
            onDismissRequest = { selectedSeatForAction = null },
            title = { Text("Seat No. $seatNum Controls", color = Color(0xFFFFD700)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Status: ${if (isLocked) "Locked 🔒" else if (occupant != null) "Occupied by $occupant" else "Empty 🟢"}", color = Color.White)
                    Spacer(modifier = Modifier.height(4.dp))
                    Button(
                        onClick = {
                            viewModel.takeSeat(seatNum)
                            selectedSeatForAction = null
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00FF55)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (occupant == null) "Take Seat / Join Mic" else "Leave Seat", color = Color.Black, fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = {
                            viewModel.toggleLockSeat(seatNum)
                            selectedSeatForAction = null
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (isLocked) "Unlock Seat 🔓" else "Lock Seat 🔒", color = Color.White, fontWeight = FontWeight.Bold)
                    }

                    if (occupant != null && occupant != "Super Admin (0786)") {
                        Button(
                            onClick = {
                                viewModel.kickUserFromSeat(seatNum)
                                selectedSeatForAction = null
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE51B23)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Kick User 🥾", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }

                    Button(
                        onClick = {
                            viewModel.makeAdminSeat(seatNum)
                            selectedSeatForAction = null
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD700)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Make Super Admin 👑", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { selectedSeatForAction = null },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF456789))
                ) {
                    Text("Close", color = Color.White)
                }
            },
            containerColor = Color(0xFF101F38)
        )
    }
}

@Composable
fun BadgeButton(text: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
            .border(1.dp, Color(0xFFFFD700).copy(alpha = 0.6f), RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = text, tint = Color(0xFFFFD700), modifier = Modifier.size(14.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text(text, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}
