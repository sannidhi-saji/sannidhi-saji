package com.nammapride.server.data

object DummyData {

    val events: List<List<Event>> = listOf(
        listOf(
            Event("7:00 AM", "Puja & Inauguration", "Temple Premises", "done", "Religious"),
            Event("10:00 AM", "Rathotsava Procession", "Main Road", "ongoing", "Main Event"),
            Event("12:30 PM", "Wrestling Competition", "Arena Ground", "upcoming", "Sports"),
            Event("3:00 PM", "Cattle Fair", "East Ground", "upcoming", "Trade"),
            Event("7:00 PM", "Folk Music Night", "Stage 2", "upcoming", "Cultural"),
        ),
        listOf(
            Event("9:00 AM", "Cultural Dance Programs", "Main Stage", "upcoming", "Cultural"),
            Event("11:00 AM", "Kabbadi Tournament", "Sports Ground", "upcoming", "Sports"),
            Event("4:00 PM", "Handicrafts Exhibition", "Exhibition Hall", "upcoming", "Trade"),
            Event("8:00 PM", "Drama Performance", "Main Stage", "upcoming", "Cultural"),
        ),
        listOf(
            Event("8:00 AM", "Morning Puja", "Temple", "upcoming", "Religious"),
            Event("2:00 PM", "Food Festival", "Food Court", "upcoming", "Cultural"),
            Event("6:00 PM", "Fireworks Show", "Open Ground", "upcoming", "Main Event"),
        ),
        listOf(
            Event("10:00 AM", "Closing Ceremony", "Main Stage", "upcoming", "Main Event"),
            Event("3:00 PM", "Prize Distribution", "Main Stage", "upcoming", "Main Event"),
        ),
    )

    val alerts: List<Alert> = listOf(
        Alert("emergency", "Crowd Alert — Main Gate", "Heavy crowd near Main Gate. Use North entrance instead.", "10 min ago", "🚨"),
        Alert("schedule", "Schedule Update", "Rathotsava procession delayed by 30 minutes due to route change.", "25 min ago", "🕐"),
        Alert("announcement", "Cultural Show Tonight", "Don't miss the special Yakshagana performance at Main Stage, 8 PM!", "1 hr ago", "🎭"),
        Alert("announcement", "Food Court Open", "All stalls now open in the East Food Court. Free prasad at Temple Gate.", "2 hrs ago", "🍽️"),
        Alert("schedule", "Wrestling Registration", "Last chance to register for the Kushti competition. Closes at 11 AM.", "3 hrs ago", "🤼"),
        Alert("emergency", "Lost Child Found", "A 6-year-old boy named Raju has been found at Help Desk near Temple.", "4 hrs ago", "👶"),
    )

    val lostFound: List<LostFoundPost> = listOf(
        LostFoundPost("lost", "Black leather wallet", "Lost near Food Court around 11 AM. Contains Aadhar & cash.", "9876543210", false, "1 hr ago", "👛"),
        LostFoundPost("found", "Child — girl, ~5 years", "Found near Temple steps, wearing red dress. Crying. At help desk.", "Help Desk", false, "30 min ago", "👧"),
        LostFoundPost("lost", "Blue backpack", "Lost at Arena. Has laptop and water bottle inside. Very important.", "8765432109", false, "2 hrs ago", "🎒"),
        LostFoundPost("lost", "Gold bangle", "One gold bangle lost near the main entrance. Family heirloom.", "7654321098", true, "4 hrs ago", "📿"),
    )

    val cultural: List<CulturalStory> = listOf(
        CulturalStory(
            title = "The Legend of Kempamma",
            category = "Deity History",
            emoji = "🛕",
            summary = "Kempamma is the presiding goddess of this jatre...",
            body = "Kempamma Devi has been worshipped by the farming communities of north Karnataka for over 400 years. Legend holds that she appeared to a shepherd during a drought and blessed the land with rain. The annual jatre commemorates this miracle, drawing thousands from hundreds of villages.",
        ),
        CulturalStory(
            title = "Rathotsava — The Chariot Festival",
            category = "Main Ritual",
            emoji = "🎠",
            summary = "The grand chariot procession is the heart of every Jatre...",
            body = "The wooden chariot (ratha) is hand-crafted each year by traditional carpenters using sacred neem wood. Devotees pull the chariot through the main road in a show of devotion. The procession is accompanied by nadaswara music, drum beats, and folk dances.",
        ),
        CulturalStory(
            title = "Kushti — Traditional Wrestling",
            category = "Folk Sport",
            emoji = "🤼",
            summary = "Mud wrestling is one of the oldest traditions at Jatre...",
            body = "Kushti (traditional wrestling) at village fairs dates back centuries. Wrestlers from multiple villages compete in an earthen pit. The winners receive not just prizes but immense community respect. This sport is now also being documented as part of Karnataka's living heritage.",
        ),
        CulturalStory(
            title = "Yakshagana — Night Performance",
            category = "Classical Art",
            emoji = "🎭",
            summary = "An all-night performance merging dance, music and drama...",
            body = "Yakshagana is a classical theatre form unique to coastal Karnataka. Performers wear elaborate costumes and headdresses, enacting stories from the Mahabharata and Ramayana. A traditional Jatre Yakshagana begins at dusk and ends at dawn.",
        ),
    )

    val parking = ParkingResponse(
        zones = listOf(
            ParkingZone("Zone A", 200, 145, "North Entrance"),
            ParkingZone("Zone B", 150, 148, "South Gate"),
            ParkingZone("Zone C", 300, 80, "East Field"),
        ),
        emergencyContacts = listOf(
            EmergencyContact("Police Control", "100", "👮"),
            EmergencyContact("First Aid / Ambulance", "108", "🚑"),
            EmergencyContact("Fire Service", "101", "🚒"),
            EmergencyContact("Jatre Help Desk", "9900112233", "📞"),
        ),
    )
}
