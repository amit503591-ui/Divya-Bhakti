package com.example.data.content

import com.example.data.model.TempleLiveDarshan

object LiveDarshanCatalog {

    val temples: List<TempleLiveDarshan> = listOf(
        TempleLiveDarshan(
            id = "kashi_vishwanath",
            nameHi = "श्री काशी विश्वनाथ मंदिर",
            nameEn = "Shri Kashi Vishwanath Temple",
            locationHi = "वाराणसी, उत्तर प्रदेश",
            locationEn = "Varanasi, Uttar Pradesh",
            deityNameHi = "बाबा विश्वनाथ (द्वादश ज्योतिर्लिंग)",
            deityNameEn = "Baba Vishwanath (Jyotirlinga)",
            embedUrl = "https://www.youtube-nocookie.com/embed/live_stream?channel=UC9gT5-jN2J7q-qE5Q6N7L2g&rel=0",
            externalUrl = "https://shrikashivishwanath.org/online/live_darshan",
            aartiTimingsHi = listOf("मंगला आरती: 03:00 AM – 04:00 AM", "भोग आरती: 11:15 AM – 12:20 PM", "सप्तऋषि आरती: 07:00 PM – 08:15 PM", "शयन आरती: 10:30 PM – 11:00 PM"),
            aartiTimingsEn = listOf("Mangala Aarti: 03:00 AM – 04:00 AM", "Bhog Aarti: 11:15 AM – 12:20 PM", "Saptarishi Aarti: 07:00 PM – 08:15 PM", "Shayan Aarti: 10:30 PM – 11:00 PM"),
            significanceHi = "पवित्र गंगा तट पर स्थित प्रमुख ज्योतिर्लिंग, जहाँ दर्शन मात्र से मोक्ष की प्राप्ति मानी जाती है।",
            significanceEn = "One of the holiest Jyotirlingas on the banks of the Ganga, revered as the spiritual heart of Sanatana Dharma.",
            accentHex = 0xFF1565C0
        ),
        TempleLiveDarshan(
            id = "mahakaleshwar",
            nameHi = "श्री महाकालेश्वर ज्योतिर्लिंग",
            nameEn = "Shri Mahakaleshwar Jyotirlinga",
            locationHi = "उज्जैन, मध्य प्रदेश",
            locationEn = "Ujjain, Madhya Pradesh",
            deityNameHi = "बाबा महाकाल (दक्षिणामुखी ज्योतिर्लिंग)",
            deityNameEn = "Baba Mahakal (Dakshinamukhi)",
            embedUrl = "https://www.youtube-nocookie.com/embed/live_stream?channel=UC7C1F4fW8k-qX9m3l0jS8Yw&rel=0",
            externalUrl = "https://shrimahakaleshwar.com/live-darshan",
            aartiTimingsHi = listOf("भस्म आरती: 04:00 AM – 06:00 AM", "दद्योदक आरती: 07:30 AM – 08:15 AM", "संध्या आरती: 06:30 PM – 07:15 PM", "शयन आरती: 10:30 PM"),
            aartiTimingsEn = listOf("Bhasma Aarti: 04:00 AM – 06:00 AM", "Dadyodak Aarti: 07:30 AM – 08:15 AM", "Sandhya Aarti: 06:30 PM – 07:15 PM", "Shayan Aarti: 10:30 PM"),
            significanceHi = "एकमात्र दक्षिणमुखी स्वयंभू ज्योतिर्लिंग, विश्व प्रसिद्ध प्रातःकालीन भस्म आरती का पावन स्थान।",
            significanceEn = "The sole south-facing Swayambhu Jyotirlinga, renowned worldwide for its sacred pre-dawn Bhasma Aarti.",
            accentHex = 0xFFD84315
        ),
        TempleLiveDarshan(
            id = "siddhivinayak",
            nameHi = "श्री सिद्धिविनायक मंदिर",
            nameEn = "Shri Siddhivinayak Temple",
            locationHi = "प्रभादेवी, मुंबई, महाराष्ट्र",
            locationEn = "Prabhadevi, Mumbai, Maharashtra",
            deityNameHi = "श्री सिद्धिविनायक गणपति",
            deityNameEn = "Lord Siddhivinayak Ganesha",
            embedUrl = "https://www.youtube-nocookie.com/embed/live_stream?channel=UCw6_wP_8v8P8Q8y7m4_r5oA&rel=0",
            externalUrl = "https://www.siddhivinayak.org/live-darshan/",
            aartiTimingsHi = listOf("काकड़ आरती: 05:30 AM – 06:00 AM", "धूप आरती: 07:00 PM – 07:30 PM", "शेज आरती: 09:50 PM"),
            aartiTimingsEn = listOf("Kakad Aarti: 05:30 AM – 06:00 AM", "Dhoop Aarti: 07:00 PM – 07:30 PM", "Shej Aarti: 09:50 PM"),
            significanceHi = "दायीं ओर मुड़ी हुई सूंड वाले सिद्धिविनायक गणपति जो भक्तों के सभी मनोरथ शीघ्र पूर्ण करते हैं।",
            significanceEn = "Revered Mumbai shrine of right-trunked Ganesha, worshipped as the swift fulfiller of sincere prayers.",
            accentHex = 0xFFE65100
        ),
        TempleLiveDarshan(
            id = "somnath",
            nameHi = "श्री सोमनाथ ज्योतिर्लिंग",
            nameEn = "Shri Somnath Jyotirlinga",
            locationHi = "प्रभास पाटन, गुजरात",
            locationEn = "Prabhas Patan, Gujarat",
            deityNameHi = "प्रथम ज्योतिर्लिंग श्री सोमनाथ",
            deityNameEn = "First Jyotirlinga Lord Somnath",
            embedUrl = "https://www.youtube-nocookie.com/embed/live_stream?channel=UCd9x8Y8m6K4vQ1X2n7_s9zA&rel=0",
            externalUrl = "https://somnath.org/Live-Darshan",
            aartiTimingsHi = listOf("प्रातः आरती: 07:00 AM", "मध्याह्न आरती: 12:00 PM", "संध्या आरती: 07:00 PM"),
            aartiTimingsEn = listOf("Morning Aarti: 07:00 AM", "Midday Aarti: 12:00 PM", "Evening Aarti: 07:00 PM"),
            significanceHi = "अरब सागर के तट पर विराजमान द्वादश ज्योतिर्लिंगों में प्रथम ज्योतिर्लिंग, अखंड श्रद्धा का प्रतीक।",
            significanceEn = "The first of the twelve Jyotirlingas standing majestically beside the Arabian Sea.",
            accentHex = 0xFF00796B
        ),
        TempleLiveDarshan(
            id = "ram_mandir",
            nameHi = "श्री राम जन्मभूमि मंदिर",
            nameEn = "Shri Ram Janmabhoomi Mandir",
            locationHi = "अयोध्या धाम, उत्तर प्रदेश",
            locationEn = "Ayodhya Dham, Uttar Pradesh",
            deityNameHi = "प्रभु श्री रामलला",
            deityNameEn = "Prabhu Shri Ramlalla",
            embedUrl = "https://www.youtube-nocookie.com/embed/live_stream?channel=UC2y8g2_d9n4c9P8q7R6s5tA&rel=0",
            externalUrl = "https://srjbtkshetra.org/",
            aartiTimingsHi = listOf("मंगला आरती: 04:30 AM", "श्रृंगार आरती: 06:30 AM", "संध्या आरती: 07:00 PM", "शयन आरती: 09:30 PM"),
            aartiTimingsEn = listOf("Mangala Aarti: 04:30 AM", "Shringar Aarti: 06:30 AM", "Sandhya Aarti: 07:00 PM", "Shayan Aarti: 09:30 PM"),
            significanceHi = "सरयू तट पर स्थित मर्यादा पुरुषोत्तम प्रभु श्री राम का भव्य जन्मभूमि मंदिर।",
            significanceEn = "The grand temple at Ayodhya Dham dedicated to Shri Ramlalla beside the sacred Sarayu River.",
            accentHex = 0xFFC62828
        ),
        TempleLiveDarshan(
            id = "tirupati_balaji",
            nameHi = "श्री तिरुमला तिरुपति बालाजी",
            nameEn = "Shri Tirumala Tirupati Balaji",
            locationHi = "तिरुमला, आंध्र प्रदेश",
            locationEn = "Tirumala, Andhra Pradesh",
            deityNameHi = "भगवान श्री वेंकटेश्वर",
            deityNameEn = "Lord Venkateswara Swami",
            embedUrl = "https://www.youtube-nocookie.com/embed/live_stream?channel=UC5m7_L5m3t9V2c6r9N1w8aQ&rel=0",
            externalUrl = "https://ttdevasthanams.ap.gov.in/",
            aartiTimingsHi = listOf("सुप्रभातम्: 03:00 AM", "थोमाला एवं अर्चना: 04:00 AM", "एकांत सेवा: 11:30 PM"),
            aartiTimingsEn = listOf("Suprabhatam: 03:00 AM", "Thomala & Archana: 04:00 AM", "Ekanta Seva: 11:30 PM"),
            significanceHi = "सप्तगिरि पर्वतों पर स्थित विश्व प्रसिद्ध श्री वेंकटेश्वर धाम (SVBC भक्ति प्रसारण)।",
            significanceEn = "World-renowned Seven Hills abode of Lord Venkateswara with continuous devotional broadcasts.",
            accentHex = 0xFFAD1457
        ),
        TempleLiveDarshan(
            id = "khatu_shyam_temple",
            nameHi = "श्री खाटू श्याम जी मंदिर",
            nameEn = "Shri Khatu Shyam Ji Temple",
            locationHi = "खाटू, सीकर, राजस्थान",
            locationEn = "Khatu, Sikar, Rajasthan",
            deityNameHi = "बाबा खाटू श्याम जी",
            deityNameEn = "Baba Khatu Shyam Ji",
            embedUrl = "https://www.youtube-nocookie.com/embed/live_stream?channel=UC8k9Q2r5T7v4N1m3p6W8x2A&rel=0",
            externalUrl = "https://shrishyamdarshan.in/",
            aartiTimingsHi = listOf("मंगला आरती: 05:00 AM", "श्रृंगार आरती: 07:30 AM", "संध्या आरती: 06:30 PM", "शयन आरती: 09:30 PM"),
            aartiTimingsEn = listOf("Mangala Aarti: 05:00 AM", "Shringar Aarti: 07:30 AM", "Sandhya Aarti: 06:30 PM", "Shayan Aarti: 09:30 PM"),
            significanceHi = "हारे के सहारे बाबा खाटू श्याम जी का दिव्य धाम जहाँ प्रतिदिन हजारों भक्त दर्शन करते हैं।",
            significanceEn = "Sacred Rajasthan shrine of Baba Khatu Shyam Ji, celebrated for Ekadashi and Phagun festivals.",
            accentHex = 0xFFB84A14
        )
    )
}
