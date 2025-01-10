package `in`.iotkiit.nexterdayevents.data.list

import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.data.model.EventDetails

val eventDetailList = listOf(
    EventDetails(
        id = 0,
        title = "Innovance 3.0",
        posterImage = R.drawable.poster1,
        description = "After two game-changing events, Innovance is back—bigger, bolder, and more groundbreaking! Our previous Innovance events set the bar high, with none other than Striver (Raj Vikramaditya) headlining Innovance 2.0.\nInnovance 3.0 is here to raise it even higher, bringing top-notch insights, hands-on projects, and career-shaping strategies—courtesy of IoT Lab, KIIT! Network with like-minded peers, learn from industry experts, gain hands-on experience, and boost your career prospects! Striver set the bar high last year, and this year, we’re taking it to new heights.",
        venue = "Campus 6 Auditorium",
        address = "6, Campus 15 Rd, Chandaka Industrial Estate, KIIT University, Patia, Bhubaneswar, Odisha, 751024",
        date = "Sun, 15 Dec, 2024",
        time = "10 AM onwards",
        duration = "6 hours",
        organizer = "IoT Lab",
        ticketPrice = 200,
        categories = listOf("Technology", "Innovation", "Networking"),
        contactInfo = "iot.lab@kiit.ac.in",
        isFavorite = false,
        language = "Hindi, English",
        guidelines = "1. Carry your college ID card for verification.\n" +
                "2. Entry is restricted to registered participants and authorized personnel.\n" +
                "3. Respect the event timings; late entries may not be entertained.\n" +
                "4. Pre-registration is mandatory; on-spot registration depends on availability.\n" +
                "5. Provide accurate details during registration.\n" +
                "6. Registration fees (if applicable) are non-refundable.\n" +
                "7. Maintain decorum and discipline throughout the event.\n" +
                "8. Avoid any disruptive behavior or misconduct.\n" +
                "9. Follow instructions from event coordinators and volunteers.\n" +
                "10. Adhere to the schedule provided by the organizers."
    ),
    EventDetails(
        id = 1,
        title = "Hackathon 2024",
        posterImage = R.drawable.poster2,
        description = "Join us for Hackathon 2024, a premier event for coders, creators, and innovators! Showcase your skills, solve real-world problems, and compete for exciting prizes. Learn from experts, network with peers, and bring your ideas to life.",
        venue = "Campus 5 Auditorium",
        address = "KIIT University, Patia, Bhubaneswar, Odisha, 751024",
        date = "Sat, 16 Dec, 2024",
        time = "9 AM onwards",
        duration = "8 hours",
        organizer = "KIIT Coding Club",
        ticketPrice = 150,
        categories = listOf("Coding", "Problem Solving", "Innovation"),
        contactInfo = "codingclub@kiit.ac.in",
        isFavorite = false,
        language = "English",
        guidelines = "1. Form teams of up to 4 members.\n" +
                "2. Bring your own laptop and necessary software.\n" +
                "3. Respect the time limits for each challenge.\n" +
                "4. Maintain professionalism and respect towards others.\n" +
                "5. Adhere to the rules set by the organizers."
    ),
    EventDetails(
        id = 2,
        title = "IoT Workshop",
        posterImage = R.drawable.poster3,
        description = "Dive into the fascinating world of the Internet of Things! Learn about IoT applications, build real-time projects, and gain hands-on experience with industry-standard tools. This workshop is perfect for students passionate about technology and innovation.",
        venue = "Campus 7 Seminar Hall",
        address = "KIIT University, Patia, Bhubaneswar, Odisha, 751024",
        date = "Mon, 17 Dec, 2024",
        time = "11 AM onwards",
        duration = "5 hours",
        organizer = "IoT Lab",
        ticketPrice = 100,
        categories = listOf("IoT", "Technology", "Hands-On Learning"),
        contactInfo = "iot.lab@kiit.ac.in",
        isFavorite = false,
        language = "Hindi, English",
        guidelines = "1. Bring your laptop and charger.\n" +
                "2. Pre-install software as instructed before the event.\n" +
                "3. Follow the hands-on exercises carefully.\n" +
                "4. Respect the event timings.\n" +
                "5. Ask questions and interact with trainers for better learning."
    ),
    EventDetails(
        id = 3,
        title = "AI Bootcamp",
        posterImage = R.drawable.poster4,
        description = "Unlock the potential of Artificial Intelligence! Join us for an intensive bootcamp to learn about AI fundamentals, machine learning, and neural networks. Get hands-on with projects and industry-relevant tools to kickstart your AI journey.",
        venue = "Campus 8 Innovation Lab",
        address = "KIIT University, Patia, Bhubaneswar, Odisha, 751024",
        date = "Fri, 20 Dec, 2024",
        time = "10 AM to 5 PM",
        duration = "7 hours",
        organizer = "AI Club",
        ticketPrice = 250,
        categories = listOf("Artificial Intelligence", "Machine Learning", "Innovation"),
        contactInfo = "aiclub@kiit.ac.in",
        isFavorite = false,
        language = "English",
        guidelines = "1. Bring a laptop with Python installed.\n" +
                "2. Follow all safety protocols in the lab.\n" +
                "3. Engage actively in discussions and exercises.\n" +
                "4. Respect the opinions and ideas of others.\n" +
                "5. Ask questions and collaborate with peers."
    ),
    EventDetails(
        id = 4,
        title = "Blockchain Seminar",
        posterImage = R.drawable.poster5,
        description = "Explore the future of technology with our Blockchain Seminar! Learn about decentralized systems, cryptocurrencies, and their real-world applications. This is your chance to interact with industry leaders and gain insights into the blockchain revolution.",
        venue = "Campus 4 Auditorium",
        address = "KIIT University, Patia, Bhubaneswar, Odisha, 751024",
        date = "Wed, 18 Dec, 2024",
        time = "2 PM to 6 PM",
        duration = "4 hours",
        organizer = "Blockchain Club",
        ticketPrice = 200,
        categories = listOf("Blockchain", "Cryptocurrency", "Technology"),
        contactInfo = "blockchainclub@kiit.ac.in",
        isFavorite = false,
        language = "English",
        guidelines = "1. Pre-registration is mandatory.\n" +
                "2. Bring your ID for entry.\n" +
                "3. Engage with speakers during the Q&A sessions.\n" +
                "4. Network respectfully with peers and professionals.\n" +
                "5. Follow the schedule shared by the organizers."
    )
)
