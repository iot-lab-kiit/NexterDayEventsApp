//package `in`.iotkiit.nexterdayevents.data.list
//
//import `in`.iotkiit.nexterdayevents.R
//import `in`.iotkiit.nexterdayevents.data.model.EventDetails
//
//val pastEventsList = listOf(
//    EventDetails(
//        id = 5,
//        title = "Startup Pitch Fest",
//        posterImage = R.drawable.poster1,
//        description = "An exciting event for budding entrepreneurs! Showcase your innovative ideas and compete to win funding opportunities. Learn from industry veterans, network with like-minded individuals, and gain invaluable mentorship to kickstart your startup journey.",
//        venue = "Campus 3 Auditorium",
//        address = "KIIT University, Patia, Bhubaneswar, Odisha, 751024",
//        date = "Fri, 22 Nov, 2024",
//        time = "10 AM to 4 PM",
//        duration = "6 hours",
//        organizer = "Entrepreneurship Cell",
//        ticketPrice = 300,
//        categories = listOf("Entrepreneurship", "Innovation", "Networking"),
//        contactInfo = "e-cell@kiit.ac.in",
//        isFavorite = false,
//        language = "English",
//        guidelines = "1. Presentations must be submitted 24 hours before the event.\n" +
//                "2. Each team will have a 10-minute pitch slot.\n" +
//                "3. Maintain decorum and respect other participants.\n" +
//                "4. Follow instructions from the judges and organizers.\n" +
//                "5. Engage actively during networking sessions."
//    ),
//    EventDetails(
//        id = 6,
//        title = "Cultural Fest 2024",
//        posterImage = R.drawable.poster1,
//        description = "A celebration of art, music, and dance! Cultural Fest 2024 brought together performers from all over the country, showcasing diverse traditions and modern expressions. Relive the magic of live performances, food stalls, and unforgettable moments.",
//        venue = "Central Grounds",
//        address = "KIIT University, Patia, Bhubaneswar, Odisha, 751024",
//        date = "Sat, 2 Nov, 2024",
//        time = "5 PM onwards",
//        duration = "7 hours",
//        organizer = "Cultural Committee",
//        ticketPrice = 100,
//        categories = listOf("Music", "Dance", "Art"),
//        contactInfo = "cultural@kiit.ac.in",
//        isFavorite = false,
//        language = "Multilingual",
//        guidelines = "1. Carry your event pass for entry.\n" +
//                "2. Follow safety guidelines on the campus.\n" +
//                "3. Enjoy responsibly and respect others.\n" +
//                "4. No outside food or drinks allowed.\n" +
//                "5. Adhere to event schedules shared by organizers."
//    ),
//    EventDetails(
//        id = 7,
//        title = "Data Science Symposium",
//        posterImage = R.drawable.poster1,
//        description = "An enlightening symposium that brought data enthusiasts together to explore cutting-edge trends in data science and analytics. Industry experts delivered insightful talks, while hands-on workshops offered practical experience.",
//        venue = "Campus 10 Seminar Hall",
//        address = "KIIT University, Patia, Bhubaneswar, Odisha, 751024",
//        date = "Thu, 24 Oct, 2024",
//        time = "9 AM to 3 PM",
//        duration = "6 hours",
//        organizer = "Data Science Club",
//        ticketPrice = 200,
//        categories = listOf("Data Science", "Technology", "Workshops"),
//        contactInfo = "datascience@kiit.ac.in",
//        isFavorite = false,
//        language = "English",
//        guidelines = "1. Bring a laptop with Python and Jupyter Notebook installed.\n" +
//                "2. Engage actively in hands-on sessions.\n" +
//                "3. Respect the opinions and ideas of other participants.\n" +
//                "4. Follow the event schedule strictly.\n" +
//                "5. Maintain decorum during the sessions."
//    ),
//    EventDetails(
//        id = 8,
//        title = "Cybersecurity Awareness Camp",
//        posterImage = R.drawable.poster1,
//        description = "A camp dedicated to raising awareness about cybersecurity in the digital age. Participants learned about data protection, online threats, and strategies to safeguard themselves in the ever-evolving cyber landscape.",
//        venue = "Campus 1 Auditorium",
//        address = "KIIT University, Patia, Bhubaneswar, Odisha, 751024",
//        date = "Mon, 16 Sep, 2024",
//        time = "10 AM to 5 PM",
//        duration = "7 hours",
//        organizer = "Cyber Club",
//        ticketPrice = 150,
//        categories = listOf("Cybersecurity", "Technology", "Awareness"),
//        contactInfo = "cyberclub@kiit.ac.in",
//        isFavorite = false,
//        language = "English",
//        guidelines = "1. Bring a notebook for taking notes.\n" +
//                "2. Follow the instructions given by the trainers.\n" +
//                "3. Avoid any disruptive behavior during the sessions.\n" +
//                "4. Ensure active participation in Q&A rounds.\n" +
//                "5. Respect the event timings and guidelines."
//    ),
//    EventDetails(
//        id = 9,
//        title = "Green Tech Expo",
//        posterImage = R.drawable.poster1,
//        description = "An event showcasing sustainable technologies and green innovations. From solar energy to eco-friendly startups, the Green Tech Expo inspired participants to embrace a greener future.",
//        venue = "Campus 12 Exhibition Hall",
//        address = "KIIT University, Patia, Bhubaneswar, Odisha, 751024",
//        date = "Fri, 6 Sep, 2024",
//        time = "10 AM to 6 PM",
//        duration = "8 hours",
//        organizer = "Green Earth Society",
//        ticketPrice = 200,
//        categories = listOf("Sustainability", "Technology", "Innovation"),
//        contactInfo = "greenearth@kiit.ac.in",
//        isFavorite = false,
//        language = "Hindi, English",
//        guidelines = "1. Follow the safety instructions at all stalls.\n" +
//                "2. Respect the innovators and their work.\n" +
//                "3. Engage in discussions with an open mind.\n" +
//                "4. Avoid littering the venue.\n" +
//                "5. Adhere to the schedule provided by the organizers."
//    ),
//    EventDetails(
//        id = 10,
//        title = "Photography Walk",
//        posterImage = R.drawable.poster1,
//        description = "A delightful walk around the picturesque KIIT campus, capturing its beauty through the lens. Photography Walk allowed enthusiasts to learn tips and tricks from professionals while exploring creative perspectives.",
//        venue = "Starting Point: Campus 2 Lawn",
//        address = "KIIT University, Patia, Bhubaneswar, Odisha, 751024",
//        date = "Sun, 20 Aug, 2024",
//        time = "8 AM to 12 PM",
//        duration = "4 hours",
//        organizer = "Photography Club",
//        ticketPrice = 50,
//        categories = listOf("Photography", "Art", "Exploration"),
//        contactInfo = "photographyclub@kiit.ac.in",
//        isFavorite = false,
//        language = "Multilingual",
//        guidelines = "1. Bring your camera or smartphone for photography.\n" +
//                "2. Arrive at the starting point on time.\n" +
//                "3. Respect nature and avoid littering.\n" +
//                "4. Maintain a positive attitude towards peers and instructors.\n" +
//                "5. Follow the route and schedule provided by the organizers."
//    )
//)
