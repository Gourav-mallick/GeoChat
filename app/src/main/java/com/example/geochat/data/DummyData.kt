package com.example.geochat.data

// ---------------------------
// MODELS
// ---------------------------

data class User(
    val id: String = "",
    val name: String = "",
    val username: String = "",
    val avatar: String = "",
    val bio: String = "",
    val location: String = "",
    val isOnline: Boolean = false,
    val lastSeen: String = "",
    val distance: String? = null,
    val mutualConnections: Int? = null
)

data class Connection(
    val id: String = "",
    val lastMessage: String = "",
    val lastMessageTime: String = "",
    val unreadCount: Int = 0,
    val isPinned: Boolean = false,
    val user: User = User()
)

data class NearbyUser(
    val user: User,
    val isKnown: Boolean,
    val requestSent: Boolean? = null
)

data class Group(
    val id: String,
    val name: String,
    val avatar: String,
    val description: String,
    val membersCount: Int,
    val lastMessage: String,
    val lastMessageTime: String,
    val unreadCount: Int,
    val isPublic: Boolean,
    val radius: String
)

enum class MessageType {
    USER,
    SYSTEM,
    ME,
    OTHER
}

data class Message(
    val id: String,
    val userId: String,
    val username: String,
    val message: String,
    val timestamp: String,
    val type: MessageType,
    val isRead: Boolean? = null,
    val avatar: String? = null
)

data class MessageRequest(
    val user: User,
    val requestMessage: String,
    val requestTime: String
)

data class BlockedUser(
    val id: String,
    val name: String,
    val username: String
)

// ---------------------------
// DUMMY OBJECT
// ---------------------------

object DummyData {

    // Current User
    val currentUser = User(
        id = "me",
        name = "Akash Patil",
        username = "@akash_patil",
        avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Akash",
        bio = "Tech enthusiast | Coffee lover ☕ | Pune",
        location = "Chinchwad, Pune",
        isOnline = true,
        lastSeen = "now"
    )

    // Sample Connections (Shortened Example)
    val connections = listOf(

        Connection(
            lastMessage = "See you at the meetup! 😊",
            lastMessageTime = "2m",
            unreadCount = 2,
            isPinned = true,
            user = User(
                id = "1",
                name = "Priya Sharma",
                username = "@priya_s",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Priya",
                bio = "Designer",
                location = "Pune",
                isOnline = true,
                lastSeen = "now"
            )
        ),

        Connection(
            lastMessage = "Did you finish the project?",
            lastMessageTime = "10m",
            unreadCount = 0,
            isPinned = false,
            user = User(
                id = "2",
                name = "Rahul Kumar",
                username = "@rahul_k",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Rahul",
                bio = "Android Developer",
                location = "Pune",
                isOnline = true,
                lastSeen = "now"
            )
        ),

        Connection(
            lastMessage = "Let's catch up tomorrow",
            lastMessageTime = "1h",
            unreadCount = 3,
            isPinned = false,
            user = User(
                id = "3",
                name = "Sneha Desai",
                username = "@sneha_d",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Sneha",
                bio = "Photographer",
                location = "Pune",
                isOnline = false,
                lastSeen = "1h ago"
            )
        ),

        Connection(
            lastMessage = "New startup idea 💡",
            lastMessageTime = "3h",
            unreadCount = 1,
            isPinned = false,
            user = User(
                id = "4",
                name = "Rohit Patel",
                username = "@rohit_p",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Rohit",
                bio = "Entrepreneur",
                location = "Pune",
                isOnline = true,
                lastSeen = "now"
            )
        ),
        Connection(
            lastMessage = "New startup idea 💡",
            lastMessageTime = "3h",
            unreadCount = 1,
            isPinned = false,
            user = User(
                id = "5",
                name = "rahul Patel",
                username = "@rohit_p",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Rohit",
                bio = "Entrepreneur",
                location = "Pune",
                isOnline = true,
                lastSeen = "now"
            )
        ),

        Connection(
            lastMessage = "Thanks for the help!",
            lastMessageTime = "1d",
            unreadCount = 0,
            isPinned = false,
            user = User(
                id = "6",
                name = "Anita Joshi",
                username = "@anita_j",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Anita",
                bio = "Travel Blogger",
                location = "Pune",
                isOnline = false,
                lastSeen = "1d ago"
            )
        ),
        Connection(
            lastMessage = "New startup idea 💡",
            lastMessageTime = "3h",
            unreadCount = 1,
            isPinned = false,
            user = User(
                id = "7",
                name = "rahul Patel",
                username = "@rohit_p",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Rohit",
                bio = "Entrepreneur",
                location = "Pune",
                isOnline = true,
                lastSeen = "now"
            )
        ),
        Connection(
            lastMessage = "New startup idea 💡",
            lastMessageTime = "3h",
            unreadCount = 1,
            isPinned = false,
            user = User(
                id = "8",
                name = "ganesh Patel",
                username = "@rohit_p",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Rohit",
                bio = "Entrepreneur",
                location = "Pune",
                isOnline = true,
                lastSeen = "now"
            )
        ),
    )

    // Groups (Short Example)
    val groups = listOf(
        Group(
            id = "g1",
            name = "IT Park Developers",
            avatar = "https://api.dicebear.com/7.x/identicon/svg?seed=ITpark",
            description = "Connect with developers in IT Park",
            membersCount = 54,
            lastMessage = "Anyone attending the tech conference?",
            lastMessageTime = "5m",
            unreadCount = 3,
            isPublic = true,
            radius = "5 km"
        )
    )

    // Blocked Users
    val blockedUsers = listOf(
        BlockedUser("b1", "Spam User 1", "@spammer1"),
        BlockedUser("b2", "Spam User 2", "@spammer2")
    )

    // ---------------------------
    // Generate Chat Messages
    // ---------------------------

    fun generateChatMessages(userId: String): List<Message> {

        return listOf(
            Message(
                id = "1",
                userId = userId,
                username = "User",
                message = "Hey! How are you?",
                timestamp = "10:00 AM",
                type = MessageType.USER,
                isRead = true
            ),
            Message(
                id = "2",
                userId = "me",
                username = "Me",
                message = "I'm doing great!",
                timestamp = "10:02 AM",
                type = MessageType.ME,
                isRead = true
            )
        )
    }

    // ---------------------------
    // Generate Group Messages
    // ---------------------------

    fun generateGroupMessages(groupId: String): List<Message> {

        return listOf(
            Message(
                id = "1",
                userId = "system",
                username = "System",
                message = "User joined the group",
                timestamp = "9:00 AM",
                type = MessageType.SYSTEM
            ),
            Message(
                id = "2",
                userId = "2",
                username = "Rahul Kumar",
                message = "Welcome 👋",
                timestamp = "9:05 AM",
                type = MessageType.USER
            )
        )
    }


    val messageRequests = listOf(
        MessageRequest(
            user = User(
                id = "r1",
                name = "Deepak Sinha",
                username = "@deepak_s",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Deepak",
                bio = "Investment Banker",
                location = "Chinchwad",
                isOnline = false,
                lastSeen = "1 hour ago",
                distance = "0.8 km",
                mutualConnections = 3
            ),
            requestMessage = "Hi! I noticed we have mutual connections",
            requestTime = "2h ago"
        ),
        MessageRequest(
            user = User(
                id = "r2",
                name = "Ritika Saxena",
                username = "@ritika_s",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Ritika",
                bio = "Event Manager",
                location = "Chinchwad",
                isOnline = true,
                lastSeen = "now",
                distance = "1.2 km",
                mutualConnections = 5
            ),
            requestMessage = "Hey! Want to collaborate on an event?",
            requestTime = "5h ago"
        )
    )


    val nearbyUsers = listOf(

        NearbyUser(
            user = User(
                id = "101",
                name = "Ravi Malhotra",
                username = "@ravi_m",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Ravi",
                bio = "Software Engineer",
                location = "Chinchwad",
                isOnline = true,
                lastSeen = "now",
                distance = "0.3 km",
                mutualConnections = 5
            ),
            isKnown = true
        ),

        NearbyUser(
            user = User(
                id = "102",
                name = "Sanjana Gupta",
                username = "@sanjana_g",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Sanjana",
                bio = "Product Manager",
                location = "Chinchwad",
                isOnline = true,
                lastSeen = "now",
                distance = "0.5 km",
                mutualConnections = 3
            ),
            isKnown = false
        ),

        NearbyUser(
            user = User(
                id = "103",
                name = "Manish Verma",
                username = "@manish_v",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Manish",
                bio = "Data Analyst",
                location = "Chinchwad",
                isOnline = false,
                lastSeen = "10 minutes ago",
                distance = "0.7 km",
                mutualConnections = 2
            ),
            isKnown = true
        ),

        NearbyUser(
            user = User(
                id = "104",
                name = "Isha Agarwal",
                username = "@isha_a",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Isha",
                bio = "UX Designer",
                location = "Chinchwad",
                isOnline = false,
                lastSeen = "30 minutes ago",
                distance = "0.9 km",
                mutualConnections = 7
            ),
            isKnown = false
        ),

        NearbyUser(
            user = User(
                id = "105",
                name = "Kunal Shah",
                username = "@kunal_s",
                avatar = "https://api.dicebear.com/7.x/avataaars/svg?seed=Kunal",
                bio = "Business Analyst",
                location = "Chinchwad",
                isOnline = true,
                lastSeen = "now",
                distance = "1.1 km",
                mutualConnections = 4
            ),
            isKnown = true
        )
    )
}