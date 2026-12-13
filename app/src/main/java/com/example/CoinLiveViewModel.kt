package com.example

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class Screen {
    LOGIN,
    PARTY_TAB,
    MEET_TAB,
    INBOX_TAB,
    ME_TAB,
    PARTY_ROOM,
    RECHARGE,
    VIDEO_CALL,
    AUDIO_CALL,
    CHAT_ROOM,
    CALL_HISTORY,
    PROFILE,
    LEADERBOARD,
    REWARDS,
    VIP_MEMBERSHIP,
    SUPPORT,
    AGENCY_CENTER,
    COIN_SELLER,
    ID_VERIFY,
    HOST_JOINING,
    FRAME_SHOP,
    SPIN_WHEEL,
    HISTORY,
    STREAMERS
}

class CoinLiveViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = application.getSharedPreferences("coin_live_prefs", Context.MODE_PRIVATE)

    var currentScreen by mutableStateOf(
        if (prefs.getBoolean("isLoggedIn", false)) Screen.PARTY_TAB else Screen.LOGIN
    )
        private set

    var mobileNumber by mutableStateOf(prefs.getString("mobileNumber", "") ?: "")
        private set

    var isLoggedIn by mutableStateOf(prefs.getBoolean("isLoggedIn", false))
        private set

    var userGender by mutableStateOf(prefs.getString("userGender", "Male") ?: "Male")
        private set

    var isUserVerified by mutableStateOf(prefs.getBoolean("isUserVerified", true))
        private set

    var balance by mutableStateOf(prefs.getLong("coinBalance", 12500L))
        private set

    var beans by mutableStateOf(prefs.getLong("beansBalance", 20131L))
        private set

    // Super Admin ID: 0786
    var userID by mutableStateOf("0786")
        private set

    var friendsCount by mutableStateOf(256)
        private set

    var followingCount by mutableStateOf(1970)
        private set

    var followersCount by mutableStateOf(534)
        private set

    var visitorsCount by mutableStateOf(216)
        private set

    var activeStreamer by mutableStateOf<StreamerProfile?>(null)
        private set

    var activePartyRoom by mutableStateOf<PartyRoom?>(null)
        private set

    var partyRoomSeats = mutableStateOf<Map<Int, String?>>(emptyMap())
        private set

    var lockedSeats = mutableStateOf<Set<Int>>(emptySet())
        private set

    var roomAdmins = mutableStateOf<Set<Int>>(setOf(1))
        private set

    var activeFrame = mutableStateOf(AvatarFrame("f1", "Golden Crown", "FFD700", 0, true))
        private set

    var availableFrames = mutableStateOf(
        listOf(
            AvatarFrame("f1", "Golden Crown", "FFD700", 0, true),
            AvatarFrame("f2", "Neon Cyber", "00D9FF", 1000, true),
            AvatarFrame("f3", "Ruby VIP", "E51B23", 2500, false),
            AvatarFrame("f4", "Emerald Diamond", "20FF55", 5000, false)
        )
    )

    val availableGifts = listOf(
        GiftItem("g1", "Rose", "🌹", 50),
        GiftItem("g2", "Diamond", "💎", 200),
        GiftItem("g3", "Sports Car", "🏎️", 1000),
        GiftItem("g4", "Yacht", "🛥️", 5000),
        GiftItem("g5", "Magic Castle", "🏰", 10000)
    )

    val streamers = mutableStateOf(
        listOf(
            StreamerProfile("1", "Sonia 💖", 21, "Female", true, 500, 4.9, "FF35E5", true, true),
            StreamerProfile("2", "Riya Queen", 20, "Female", true, 400, 4.8, "E91E63", false, true),
            StreamerProfile("3", "Priya Sharma", 22, "Female", false, 600, 4.7, "9C27B0", true, true),
            StreamerProfile("4", "Anjali Roy", 19, "Female", true, 450, 4.9, "FF9800", false, true),
            StreamerProfile("5", "Rohit 143", 24, "Male", true, 300, 4.5, "00CFFF", false, true),
            StreamerProfile("6", "Aman Verma", 25, "Male", false, 350, 4.6, "4CAF50", false, true)
        )
    )

    val partyRooms = listOf(
        PartyRoom("1", "näãjo 🔪", "✨ 15-Seat VIP Party & Music", "Hot", 10484, "FF35E5", 15),
        PartyRoom("2", "Arman khan", "10-Seat Chill & Chat Room", "Hot", 8120, "00D9FF", 10),
        PartyRoom("3", "Misttu 🥰😘❤️", "5-Seat Cozy Girls Room", "Live", 6964, "FFD700", 5),
        PartyRoom("4", "❤️‍🔥TOXIC 々", "15-Seat Gaming & Voice Room", "Game", 5430, "9C27B0", 15),
        PartyRoom("5", "Fortune Gems", "Daily Jackpots & 10-Seat Party", "Game", 12500, "FF9800", 10),
        PartyRoom("6", "Annual Gala 2026", "15-Seat Celebration Room", "New", 9820, "20FF55", 15)
    )

    var rechargeHistory = mutableStateOf<List<RechargeOrder>>(loadHistory())
        private set

    var callHistory = mutableStateOf<List<CallHistoryItem>>(loadCallHistory())
        private set

    var chatMessages = mutableStateOf(
        listOf(
            ChatMessage("1", "Sonia 💖", "Hello Everyone... 👋 (Super Admin 0786 Room)", "10:24 AM", 5, "All"),
            ChatMessage("2", "Riya Queen", "Welcome to Coin Live VIP 💕💕", "10:20 AM", 2, "Girls"),
            ChatMessage("3", "Rohit 143", "Verified Male User 👍", "10:15 AM", 1, "Boys"),
            ChatMessage("4", "Priya Sharma", "Follow me please ❤️", "10:10 AM", 0, "VIP")
        )
    )
        private set

    var activeDialog by mutableStateOf<String?>(null)
        private set

    fun loginWithMobile(number: String, gender: String) {
        if (number.length >= 10) {
            mobileNumber = number
            userGender = gender
            isLoggedIn = true
            userID = "0786"
            prefs.edit()
                .putString("mobileNumber", number)
                .putString("userGender", gender)
                .putBoolean("isLoggedIn", true)
                .putString("userID", "0786")
                .apply()
            currentScreen = Screen.PARTY_TAB
        }
    }

    fun logout() {
        isLoggedIn = false
        prefs.edit().putBoolean("isLoggedIn", false).apply()
        currentScreen = Screen.LOGIN
    }

    fun navigateTo(screen: Screen) {
        currentScreen = screen
    }

    fun verifyIdentity(gender: String) {
        userGender = gender
        isUserVerified = true
        prefs.edit().putString("userGender", gender).putBoolean("isUserVerified", true).apply()
        showDialog("ID Verification Successful! ✓\nSuper Admin ID 0786 Verified (${gender}).")
    }

    fun sendGift(gift: GiftItem, recipientName: String) {
        if (balance >= gift.coinPrice) {
            balance -= gift.coinPrice
            beans += (gift.coinPrice / 10) // Convert some to beans
            prefs.edit().putLong("coinBalance", balance).putLong("beansBalance", beans).apply()
            showDialog("🎁 Gift Sent Successfully!\nYou sent ${gift.iconEmoji} ${gift.name} to $recipientName for 🪙 ${gift.coinPrice} coins.")
        } else {
            showDialog("Insufficient Coins! ❌\nYou need ${gift.coinPrice} coins to send ${gift.name}.\nPlease recharge.")
        }
    }

    fun selectFrame(frame: AvatarFrame) {
        if (frame.isUnlocked) {
            activeFrame.value = frame
            showDialog("Avatar Frame Changed! ✨\nSuper Admin (ID: 0786) frame entry effect active for '${frame.name}'.")
        } else {
            if (balance >= frame.priceCoins) {
                balance -= frame.priceCoins
                prefs.edit().putLong("coinBalance", balance).apply()
                
                availableFrames.value = availableFrames.value.map {
                    if (it.id == frame.id) it.copy(isUnlocked = true) else it
                }
                activeFrame.value = frame.copy(isUnlocked = true)
                showDialog("Frame Unlocked & Equipped! 🎉\n${frame.name} frame entry effect is now active.")
            } else {
                showDialog("Insufficient Coins! ❌\nYou need ${frame.priceCoins} coins to unlock '${frame.name}'.")
            }
        }
    }

    fun toggleLockSeat(seatNum: Int) {
        val set = lockedSeats.value.toMutableSet()
        if (set.contains(seatNum)) {
            set.remove(seatNum)
            showDialog("Seat $seatNum Unlocked 🔓")
        } else {
            set.add(seatNum)
            showDialog("Seat $seatNum Locked 🔒")
        }
        lockedSeats.value = set
    }

    fun kickUserFromSeat(seatNum: Int) {
        val map = partyRoomSeats.value.toMutableMap()
        map[seatNum] = null
        partyRoomSeats.value = map
        showDialog("User kicked from Seat $seatNum 🥾")
    }

    fun makeAdminSeat(seatNum: Int) {
        val set = roomAdmins.value.toMutableSet()
        set.add(seatNum)
        roomAdmins.value = set
        showDialog("Super Admin rights granted to Seat $seatNum 👑")
    }

    fun shareRoomLink() {
        showDialog("🔗 Room Link Copied & Shared!\nLink: https://coinlivevip.app/room/0786\nShare this link to friends and other rooms instantly.")
    }

    fun spinLuckyWheel() {
        val rewardCoins = listOf(500, 1000, 2500, 5000, 10000).random()
        balance += rewardCoins
        prefs.edit().putLong("coinBalance", balance).apply()
        showDialog("🎡 Super Admin Spin Result!\nCongratulations! You won 🪙 ${rewardCoins} Free Coins!")
    }

    fun toggleFollow(streamerId: String) {
        val list = streamers.value.map {
            if (it.id == streamerId) {
                val newState = !it.isFollowing
                if (newState) followingCount++ else followingCount--
                it.copy(isFollowing = newState)
            } else it
        }
        streamers.value = list
    }

    fun enterPartyRoom(room: PartyRoom) {
        activePartyRoom = room
        val seatsMap = mutableMapOf<Int, String?>()
        for (i in 1..room.seatCount) {
            seatsMap[i] = if (i == 1) "Super Admin (0786)" else null
        }
        partyRoomSeats.value = seatsMap
        lockedSeats.value = emptySet()
        roomAdmins.value = setOf(1)
        currentScreen = Screen.PARTY_ROOM
    }

    fun takeSeat(seatNum: Int) {
        if (lockedSeats.value.contains(seatNum)) {
            showDialog("Seat $seatNum is Locked 🔒")
            return
        }
        val map = partyRoomSeats.value.toMutableMap()
        if (map[seatNum] == null) {
            map[seatNum] = "Super Admin (0786)"
            partyRoomSeats.value = map
        } else if (map[seatNum] == "Super Admin (0786)") {
            map[seatNum] = null
            partyRoomSeats.value = map
        } else {
            showDialog("Seat $seatNum is occupied by ${map[seatNum]}")
        }
    }

    fun startCall(streamer: StreamerProfile, isVideo: Boolean): Boolean {
        if (balance < streamer.callRate) {
            showDialog("Insufficient Coins! ❌\nNo free calls allowed. You need at least ${streamer.callRate} coins to call ${streamer.name}.\nPlease recharge your coin balance.")
            return false
        }

        balance -= streamer.callRate
        prefs.edit().putLong("coinBalance", balance).apply()

        activeStreamer = streamer
        val callType = if (isVideo) "Video Call" else "Audio Call"
        
        val dateFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        val callItem = CallHistoryItem(
            id = "CALL-${System.currentTimeMillis()}",
            streamerName = streamer.name,
            callType = callType,
            duration = "2 mins",
            coinsDeducted = streamer.callRate,
            date = dateFormat.format(Date())
        )

        val updated = listOf(callItem) + callHistory.value
        callHistory.value = updated
        saveCallHistory(updated)

        currentScreen = if (isVideo) Screen.VIDEO_CALL else Screen.AUDIO_CALL
        return true
    }

    fun showDialog(title: String) {
        activeDialog = title
    }

    fun dismissDialog() {
        activeDialog = null
    }

    fun rechargeCoins(coins: Long, price: Int) {
        balance += coins
        prefs.edit().putLong("coinBalance", balance).apply()

        val dateFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        val dateStr = dateFormat.format(Date())

        val order = RechargeOrder(
            id = "ORD-${System.currentTimeMillis()}",
            coins = coins.toInt(),
            price = price,
            date = dateStr,
            status = "SUCCESS (GPay/PhonePe)"
        )

        val updated = listOf(order) + rechargeHistory.value
        rechargeHistory.value = updated
        saveHistory(updated)
    }

    fun sendChatMessage(senderName: String, text: String, category: String = "All") {
        val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
        val msg = ChatMessage(
            id = System.currentTimeMillis().toString(),
            senderName = senderName,
            message = text,
            time = timeFormat.format(Date()),
            unreadCount = 0,
            category = category
        )
        chatMessages.value = listOf(msg) + chatMessages.value
    }

    private fun saveHistory(list: List<RechargeOrder>) {
        val sb = StringBuilder()
        for (item in list) {
            sb.append("${item.id}|${item.coins}|${item.price}|${item.date}|${item.status}\n")
        }
        prefs.edit().putString("historyDataStr", sb.toString()).apply()
    }

    private fun loadHistory(): List<RechargeOrder> {
        val str = prefs.getString("historyDataStr", null) ?: return emptyList()
        val list = mutableListOf<RechargeOrder>()
        val lines = str.split("\n")
        for (line in lines) {
            if (line.isBlank()) continue
            val parts = line.split("|")
            if (parts.size >= 5) {
                list.add(RechargeOrder(parts[0], parts[1].toInt(), parts[2].toInt(), parts[3], parts[4]))
            }
        }
        return list
    }

    private fun saveCallHistory(list: List<CallHistoryItem>) {
        val sb = StringBuilder()
        for (item in list) {
            sb.append("${item.id}|${item.streamerName}|${item.callType}|${item.duration}|${item.coinsDeducted}|${item.date}\n")
        }
        prefs.edit().putString("callHistoryStr", sb.toString()).apply()
    }

    private fun loadCallHistory(): List<CallHistoryItem> {
        val str = prefs.getString("callHistoryStr", null) ?: return emptyList()
        val list = mutableListOf<CallHistoryItem>()
        val lines = str.split("\n")
        for (line in lines) {
            if (line.isBlank()) continue
            val parts = line.split("|")
            if (parts.size >= 6) {
                list.add(CallHistoryItem(parts[0], parts[1], parts[2], parts[3], parts[4].toInt(), parts[5]))
            }
        }
        return list
    }
}
