//package `in`.iotkiit.nexterdayevents.data.list
//
//import `in`.iotkiit.nexterdayevents.data.model.*
//
//val eventList = listOf(
//    Event(
//        id = "1",
//        paid = true,
//        name = "Innovance 3.0",
//        societyId = "iot_lab_001",
//        about = "After two game-changing events, Innovance is back—bigger, bolder, and more groundbreaking! Our previous Innovance events set the bar high, with none other than Striver (Raj Vikramaditya) headlining Innovance 2.0.\nInnovance 3.0 is here to raise it even higher, bringing top-notch insights, hands-on projects, and career-shaping strategies—courtesy of IoT Lab, KIIT!",
//        websiteUrl = null,
//        emails = listOf("iot.lab@kiit.ac.in"),
//        guidelines = listOf(
//            "Carry your college ID card for verification",
//            "Entry is restricted to registered participants and authorized personnel",
//            "Respect the event timings; late entries may not be entertained",
//            "Pre-registration is mandatory; on-spot registration depends on availability",
//            "Provide accurate details during registration"
//        ),
//        phoneNumbers = listOf("+91-9876543210"),
//        registrationUrl = "https://innovance.iotkiit.in",
//        price = 200.0,
//        from = "2024-12-15T10:00:00Z",
//        to = "2024-12-15T16:00:00Z",
//        participationCount = 0,
//        createdAt = "2024-01-14T00:00:00Z",
//        updatedAt = "2024-01-14T00:00:00Z",
//        society = Society(
//            id = "iot_lab_001",
//            name = "IoT Lab",
//            email = "iot.lab@kiit.ac.in",
//            phoneNumber = "+91-9876543210",
//            websiteUrl = "https://iotkiit.in",
//            createdAt = "2024-01-14T00:00:00Z",
//            updatedAt = "2024-01-14T00:00:00Z"
//        ),
//        details = listOf(
//            EventDetail(
//                id = "1_1",
//                name = "Main Event",
//                from = "2024-12-15T10:00:00Z",
//                to = "2024-12-15T16:00:00Z",
//                type = "CONFERENCE",
//                venueId = "campus6_001",
//                eventId = "1",
//                about = "Main conference session of Innovance 3.0",
//                createdAt = "2024-01-14T00:00:00Z",
//                updatedAt = "2024-01-14T00:00:00Z",
//                venue = Venue(
//                    id = "campus6_001",
//                    mapUrl = "https://maps.google.com/?q=KIIT+Campus+6",
//                    name = "Campus 6 Auditorium"
//                )
//            )
//        ),
//        images = listOf(
//            Image(
//                url = "https://storage.example.com/events/innovance.jpg",
//                key = "events/innovance.jpg",
//                eventId = "1"
//            )
//        )
//    ),
//
//    Event(
//        id = "2",
//        paid = true,
//        name = "Hackathon 2024",
//        societyId = "coding_club_001",
//        about = "Join us for Hackathon 2024, a premier event for coders, creators, and innovators! Showcase your skills, solve real-world problems, and compete for exciting prizes.",
//        websiteUrl = "https://hackathon.kiit.ac.in",
//        emails = listOf("codingclub@kiit.ac.in"),
//        guidelines = listOf(
//            "Form teams of up to 4 members",
//            "Bring your own laptop and necessary software",
//            "Respect the time limits for each challenge"
//        ),
//        phoneNumbers = listOf("+91-9876543211"),
//        registrationUrl = "https://hackathon.kiit.ac.in/register",
//        price = 150.0,
//        from = "2024-12-16T09:00:00Z",
//        to = "2024-12-16T17:00:00Z",
//        participationCount = 0,
//        createdAt = "2024-01-14T00:00:00Z",
//        updatedAt = "2024-01-14T00:00:00Z",
//        society = Society(
//            id = "coding_club_001",
//            name = "KIIT Coding Club",
//            email = "codingclub@kiit.ac.in",
//            phoneNumber = "+91-9876543211",
//            websiteUrl = "https://codingclub.kiit.ac.in",
//            createdAt = "2024-01-14T00:00:00Z",
//            updatedAt = "2024-01-14T00:00:00Z"
//        ),
//        details = listOf(
//            EventDetail(
//                id = "2_1",
//                name = "Main Hackathon",
//                from = "2024-12-16T09:00:00Z",
//                to = "2024-12-16T17:00:00Z",
//                type = "HACKATHON",
//                venueId = "campus5_001",
//                eventId = "2",
//                about = "Main hackathon event",
//                createdAt = "2024-01-14T00:00:00Z",
//                updatedAt = "2024-01-14T00:00:00Z",
//                venue = Venue(
//                    id = "campus5_001",
//                    mapUrl = "https://maps.google.com/?q=KIIT+Campus+5",
//                    name = "Campus 5 Auditorium"
//                )
//            )
//        ),
//        images = listOf(
//            Image(
//                url = "https://storage.example.com/events/hackathon.jpg",
//                key = "events/hackathon.jpg",
//                eventId = "2"
//            )
//        )
//    ),
//
//    Event(
//        id = "3",
//        paid = true,
//        name = "IoT Workshop",
//        societyId = "iot_lab_001",
//        about = "Dive into the fascinating world of the Internet of Things! Learn about IoT applications, build real-time projects, and gain hands-on experience with industry-standard tools.",
//        websiteUrl = "https://iotkiit.in/workshop",
//        emails = listOf("iot.lab@kiit.ac.in"),
//        guidelines = listOf(
//            "Bring your laptop and charger",
//            "Pre-install software as instructed",
//            "Follow the hands-on exercises carefully"
//        ),
//        phoneNumbers = listOf("+91-9876543210"),
//        registrationUrl = "https://iotkiit.in/workshop/register",
//        price = 100.0,
//        from = "2024-12-17T11:00:00Z",
//        to = "2024-12-17T16:00:00Z",
//        participationCount = 0,
//        createdAt = "2024-01-14T00:00:00Z",
//        updatedAt = "2024-01-14T00:00:00Z",
//        society = Society(
//            id = "iot_lab_001",
//            name = "IoT Lab",
//            email = "iot.lab@kiit.ac.in",
//            phoneNumber = "+91-9876543210",
//            websiteUrl = "https://iotkiit.in",
//            createdAt = "2024-01-14T00:00:00Z",
//            updatedAt = "2024-01-14T00:00:00Z"
//        ),
//        details = listOf(
//            EventDetail(
//                id = "3_1",
//                name = "IoT Workshop Session",
//                from = "2024-12-17T11:00:00Z",
//                to = "2024-12-17T16:00:00Z",
//                type = "WORKSHOP",
//                venueId = "campus7_001",
//                eventId = "3",
//                about = "Hands-on IoT workshop with practical projects",
//                createdAt = "2024-01-14T00:00:00Z",
//                updatedAt = "2024-01-14T00:00:00Z",
//                venue = Venue(
//                    id = "campus7_001",
//                    mapUrl = "https://maps.google.com/?q=KIIT+Campus+7",
//                    name = "Campus 7 Seminar Hall"
//                )
//            )
//        ),
//        images = listOf(
//            Image(
//                url = "https://storage.example.com/events/iot-workshop.jpg",
//                key = "events/iot-workshop.jpg",
//                eventId = "3"
//            )
//        )
//    ),
//
//    Event(
//        id = "4",
//        paid = true,
//        name = "AI Bootcamp",
//        societyId = "ai_club_001",
//        about = "Unlock the potential of Artificial Intelligence! Join us for an intensive bootcamp to learn about AI fundamentals, machine learning, and neural networks.",
//        websiteUrl = "https://aiclub.kiit.ac.in/bootcamp",
//        emails = listOf("aiclub@kiit.ac.in"),
//        guidelines = listOf(
//            "Bring a laptop with Python installed",
//            "Follow all safety protocols in the lab",
//            "Engage actively in discussions"
//        ),
//        phoneNumbers = listOf("+91-9876543213"),
//        registrationUrl = "https://aiclub.kiit.ac.in/bootcamp/register",
//        price = 250.0,
//        from = "2024-12-20T10:00:00Z",
//        to = "2024-12-20T17:00:00Z",
//        participationCount = 0,
//        createdAt = "2024-01-14T00:00:00Z",
//        updatedAt = "2024-01-14T00:00:00Z",
//        society = Society(
//            id = "ai_club_001",
//            name = "AI Club",
//            email = "aiclub@kiit.ac.in",
//            phoneNumber = "+91-9876543213",
//            websiteUrl = "https://aiclub.kiit.ac.in",
//            createdAt = "2024-01-14T00:00:00Z",
//            updatedAt = "2024-01-14T00:00:00Z"
//        ),
//        details = listOf(
//            EventDetail(
//                id = "4_1",
//                name = "AI Bootcamp Session",
//                from = "2024-12-20T10:00:00Z",
//                to = "2024-12-20T17:00:00Z",
//                type = "BOOTCAMP",
//                venueId = "campus8_001",
//                eventId = "4",
//                about = "Intensive AI training session",
//                createdAt = "2024-01-14T00:00:00Z",
//                updatedAt = "2024-01-14T00:00:00Z",
//                venue = Venue(
//                    id = "campus8_001",
//                    mapUrl = "https://maps.google.com/?q=KIIT+Campus+8",
//                    name = "Campus 8 Innovation Lab"
//                )
//            )
//        ),
//        images = listOf(
//            Image(
//                url = "https://storage.example.com/events/ai-bootcamp.jpg",
//                key = "events/ai-bootcamp.jpg",
//                eventId = "4"
//            )
//        )
//    )
//)