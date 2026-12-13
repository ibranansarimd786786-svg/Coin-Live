package com.example

data class RechargePackage(
    val coin: Int,
    val price: Int,
    val label: String
)

data class RechargeOrder(
    val id: String,
    val coins: Int,
    val price: Int,
    val date: String,
    val status: String
)

data class CallHistoryItem(
    val id: String,
    val streamerName: String,
    val callType: String,
    val duration: String,
    val coinsDeducted: Int,
    val date: String
)

data class StreamerProfile(
    val id: String,
    val name: String,
    val age: Int,
    val gender: String,
    val isOnline: Boolean,
    val callRate: Int,
    val rating: Double,
    val avatarColor: String,
    var isFollowing: Boolean = false,
    var isVerified: Boolean = true
)

data class PartyRoom(
    val id: String,
    val hostName: String,
    val title: String,
    val category: String,
    val listenerCount: Int,
    val avatarColor: String,
    val seatCount: Int
)

data class AvatarFrame(
    val id: String,
    val name: String,
    val colorHex: String,
    val priceCoins: Int,
    val isUnlocked: Boolean
)

data class GiftItem(
    val id: String,
    val name: String,
    val iconEmoji: String,
    val coinPrice: Int
)

data class ChatMessage(
    val id: String,
    val senderName: String,
    val message: String,
    val time: String,
    val unreadCount: Int = 0,
    val category: String = "All"
)

data class LeaderboardUser(
    val rank: Int,
    val name: String,
    val coins: Int,
    val avatarUrl: String
)
