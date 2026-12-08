package com.example.data.content

import com.example.data.model.DailyMantra
import com.example.data.model.Deity
import com.example.data.model.DeityCategory
import com.example.data.model.SacredText
import com.example.data.model.VerseLine

object RegionalDeitiesData {

    val murugan = Deity(
        id = "murugan",
        nameHi = "भगवान मुरुगन (कार्तिकेय)",
        nameEn = "Lord Murugan (Kartikeya)",
        epithetHi = "वेल मुरुगन • स्कन्द स्वामी",
        epithetEn = "Vel Murugan • Tamil Guardian Deity",
        regionHi = "तमिलनाडु एवं दक्षिण भारत",
        regionEn = "Tamil Nadu & South India",
        category = DeityCategory.REGIONAL_INDIAN,
        sacredDayHi = "मंगलवार एवं षष्ठी",
        sacredDayEn = "Tuesday & Sashti",
        symbolGlyph = "वेल",
        primaryColorHex = 0xFFBF360C,
        secondaryColorHex = 0xFF00897B,
        chalisa = SacredText(
            id = "murugan_chalisa",
            titleHi = "श्री मुरुगन (कार्तिकेय) स्तुति चालीसा",
            titleEn = "Shri Murugan (Kanda) Stuti & Chalisa",
            subtitleHi = "कन्द षष्ठी कवचम् सार एवं चालीसा",
            subtitleEn = "Essence of Kanda Sashti Kavacham & Praise",
            estimatedMinutes = 4,
            benefitsHi = "अदम्य साहस, शत्रु एवं रोग रक्षा, तीव्र बुद्धि, तथा कठिन परीक्षाओं में विजय प्रदान करता है।",
            benefitsEn = "Grants radiant courage, spiritual armor against negativity, sharp wisdom, and victory over obstacles.",
            verses = listOf(
                VerseLine("जय षडानन मयूर वाहिना। शक्ति वेल कर दैत्य विनाशना॥", "Jai Shadanan Mayur Vahina. Shakti Vel Kar Daitya Vinashana.", "स्तुति / Praise"),
                VerseLine("शिव पार्वती नन्दन प्यारे। देव सेनापति संकट टारे॥", "Shiv Parvati Nandan Pyare. Dev Senapati Sankat Tare."),
                VerseLine("सप्तर्षि कृतिका सुत स्वामिन्। ज्ञान प्रदायक करुणा धामिन्॥", "Saptarshi Kritika Sut Swamin. Gyan Pradayak Karuna Dhamin."),
                VerseLine("पलनि मरुदमलै थिरुचेंदूर। छह धामों में वास मधुर॥", "Palani Marudamalai Thiruchendur. Six Sacred Abodes of Grace."),
                VerseLine("काक्क काक्क कनक वेल काक्क। भक्तन के सब संकट टाक्क॥", "Kakka Kakka Kanaka Vel Kakka. May the Golden Vel protect us always."),
                VerseLine("तारकासुर शूरपद्म संहारे। देव लोक के दुःख निवारे॥", "Tarakasura Surapadma Sanhare. Freed the celestial realms from sorrow."),
                VerseLine("वल्ली देवसेना संग विराजे। कूकुट ध्वज अति पावन साजे॥", "Valli Devasena Sang Viraje. Rooster banner shining gloriously."),
                VerseLine("प्रणव अर्थ शिव को समझाया। स्वामिनाथ निज नाम कहाया॥", "Pranava Artha Shiv Ko Samajhaya. Swaminatha, teacher of Om."),
                VerseLine("अरुणगिरिनाथ थिरुप्पुगज़ गावें। मुरुगन कृपा से मुक्ति पावें॥", "Arunagirinath Thiruppugazh Gaven. Liberation through Murugan's grace."),
                VerseLine("ॐ शरवण भवाय नमो नमः। जय मुरुगा हर-हरोहरा॥", "Om Sharavana Bhavaya Namo Namah. Vetri Vel Muruganukku Arohara!", "समापन / Closing")
            )
        ),
        aarti = SacredText(
            id = "murugan_aarti",
            titleHi = "भगवान मुरुगन की आरती",
            titleEn = "Lord Murugan Aarti",
            subtitleHi = "जय जय कार्तिकेय स्वामी",
            subtitleEn = "Sacred Vel Murugan Aarti",
            estimatedMinutes = 2,
            benefitsHi = "मंगलवार व षष्ठी को करने से आत्मविश्वास, स्वास्थ्य एवं विजय की प्राप्ति होती है।",
            benefitsEn = "Fills life with victorious energy, vitality, and clarity.",
            verses = listOf(
                VerseLine("जय जय आरती कार्तिकेय स्वामी। शिव सुत मंगल मूल सुगामी॥", "Jai Jai Aarti Kartikeya Swami. Shiv Sut Mangal Mool Sugami."),
                VerseLine("छह मुख बारह भुजा विराजे। हाथ शक्ति वेल अनुपम साजे॥", "Six radiant faces and twelve arms holding the luminous Vel."),
                VerseLine("मोर सवारी शोभा न्यारी। भक्तन के तुम संकट हारी॥", "Riding the sacred peacock, remover of devotees' distress."),
                VerseLine("जय मुरुगन जय कन्द कुमारा। करहु कृपा मम जीवन धारा॥", "Jai Murugan Jai Kanda Kumara. Bless our life's journey.")
            )
        ),
        mantras = listOf(
            DailyMantra(
                id = "murugan_sharavana",
                titleHi = "षडाक्षरी मुरुगन मंत्र",
                titleEn = "Shadakshari Murugan Mantra",
                mantraHi = "ॐ शरवण भवाय नमः॥",
                mantraEn = "Om Saravana Bhavaya Namaha",
                meaningHi = "छह अक्षरों वाले मंगलमय भगवान मुरुगन को प्रणाम।",
                meaningEn = "I bow to Lord Murugan born in the sacred reed grove of Saravana.",
                effectsHi = listOf("अटूट साहस और नकारात्मकता से रक्षा", "रोग, तनाव व शत्रु बाधा का नाश", "बुद्धि और नेतृत्व क्षमता में वृद्धि"),
                effectsEn = listOf("Awakens fearless courage and shields against negativity", "Supports healing and conquers inner doubts", "Strengthens leadership and sharp intellect"),
                recommendedCount = 108,
                bestTimeHi = "मंगलवार प्रातः या स्कन्द षष्ठी",
                bestTimeEn = "Tuesday morning or Sashti"
            )
        )
    )

    val jagannath = Deity(
        id = "jagannath",
        nameHi = "भगवान जगन्नाथ",
        nameEn = "Lord Jagannath",
        epithetHi = "नीलाचल नाथ • पुरी धाम",
        epithetEn = "Lord of the Universe • Puri, Odisha",
        regionHi = "ओडिशा (श्री क्षेत्र पुरी)",
        regionEn = "Odisha (Puri Dham)",
        category = DeityCategory.REGIONAL_INDIAN,
        sacredDayHi = "गुरुवार, एकादशी एवं रथयात्रा",
        sacredDayEn = "Thursday & Rath Yatra",
        symbolGlyph = "जग",
        primaryColorHex = 0xFFC62828,
        secondaryColorHex = 0xFFFBC02D,
        chalisa = SacredText(
            id = "jagannath_ashtakam",
            titleHi = "श्री जगन्नाथाष्टकम् एवं स्तुति",
            titleEn = "Shri Jagannathashtakam & Praise",
            subtitleHi = "आदि शंकराचार्य एवं चैतन्य महाप्रभु कृत",
            subtitleEn = "Complete Sacred Verses of Lord Jagannath",
            estimatedMinutes = 4,
            benefitsHi = "करुणा, सौहार्द, पाप नाश और भगवान जगन्नाथ के दिव्य दर्शन व कृपा की प्राप्ति।",
            benefitsEn = "Brings universal compassion, spiritual liberation, humility, and the loving grace of Puri Dham.",
            verses = listOf(
                VerseLine("कदाचित् कालिन्दीतटविपिनसङ्गीततरलो,\nमुदाभीरी नारीवदनकमलास्वादमधुपः।\nरमा शम्भु ब्रह्मामुरपतिगणेशार्चितपदो,\nजगन्नाथः स्वामी नयनपथगामी भवतु मे॥", "Kadachit Kalindi-Tata-Vipina-Sangeeta-Taralo,\nMudabhiri Nari-Vadana-Kamalasvada-Madhupah.\nRama Shambhu Brahmamarapati-Ganesharchita-Pado,\nJagannathah Swami Nayanapathagami Bhavatu Me.", "श्लोक 1 / Verse 1"),
                VerseLine("भुजे सव्ये वेणुं शिरसि शिखिपिच्छं कटितटे,\nदुकूलं नेत्रान्ते सहचरकटाक्षं विदधते।\nसदा श्रीमद्वृन्दावनवसतिलीलापरिचयो,\nजगन्नाथः स्वामी नयनपथगामी भवतु मे॥", "Bhuje Savye Venum Shirasi Shikhipichham Katitate,\nDukulam Netrante Sahachara-Kataksham Vidadhate.\nSada Shrimad-Vrindavana-Vasati-Lila-Parichayo,\nJagannathah Swami Nayanapathagami Bhavatu Me.", "श्लोक 2 / Verse 2"),
                VerseLine("महाम्भोधेस्तीरे कनकरुचिरे नीलशिखरे,\nवसन् प्रासादान्तः सहजबलभद्रेण बलिना।\nसुभद्रामध्यस्थः सकलसुरसेवावसरदो,\nजगन्नाथः स्वामी नयनपथगामी भवतु मे॥", "Mahambhodhes-Tire Kanaka-Ruchire Nila-Shikhare,\nVasan Prasadantah Sahaja-Balabhadrena Balina.\nSubhadra-Madhyasthah Sakala-Sura-Sevavasarado,\nJagannathah Swami Nayanapathagami Bhavatu Me.", "श्लोक 3 / Verse 3"),
                VerseLine("कृपापारावारः सजलजलदश्रेणिरुचिरो,\nरमावाणीरामः स्फुरदमलपद्मेक्षणमुखः।\nसुरेन्द्रैराराध्यः श्रुतिगणशिखागीतचरितो,\nजगन्नाथः स्वामी नयनपथगामी भवतु मे॥", "Kripa-Paravarah Sajala-Jalada-Shreni-Ruchiro,\nRama-Vani-Ramah Sphurad-Amala-Padmekshana-Mukhah.\nSurendrair-Aradhyah Shruti-Gana-Shikha-Gita-Charito,\nJagannathah Swami Nayanapathagami Bhavatu Me.", "श्लोक 4 / Verse 4"),
                VerseLine("रथारूढो गच्छन् पथि मिलितभूदेवपटलैः,\nस्तुतिप्रादुर्भावं प्रतिपदमुपाकर्ण्य सदयः।\nदयासिन्धुर्बन्धुः सकलजगतां सिन्धुसुतया,\nजगन्नाथः स्वामी नयनपथगामी भवतु मे॥", "Ratharudho Gachhan Pathi Milita-Bhudeva-Patalaih,\nStuti-Pradurbhavam Pratipadam-Upakarnya Sadayah.\nDaya-Sindhur-Bandhuh Sakala-Jagatam Sindhu-Sutaya,\nJagannathah Swami Nayanapathagami Bhavatu Me.", "श्लोक 5 / Verse 5"),
                VerseLine("परब्रह्मापीडः कुवलयदलोत्फुल्लनयनो,\nनिवासी नीलाद्रौ निहितचरणोऽनन्तशिरसि।\nरसानन्दी राधासरसवपुरालिङ्गनसुखो,\nजगन्नाथः स्वामी नयनपथगामी भवतु मे॥", "Parabrahma-Pidah Kuvalaya-Dalotphulla-Nayano,\nNivasi Niladrau Nihita-Charano'nanta-Shirasi.\nRasanandi Radha-Sarasa-Vapur-Alingana-Sukho,\nJagannathah Swami Nayanapathagami Bhavatu Me.", "श्लोक 6 / Verse 6"),
                VerseLine("न वै याचे राज्यं न च कनकमाणिक्यविभवं,\nन याचेऽहं रम्यां सकलजनकाम्यां वरवधूम्।\nसदा काले काले प्रमथपतिना गीतचरितो,\nजगन्नाथः स्वामी नयनपथगामी भवतु मे॥", "Na Vai Yache Rajyam Na Cha Kanaka-Manikya-Vibhavam,\nNa Yache'ham Ramyam Sakala-Jana-Kamyam Varavadhum.\nSada Kale Kale Pramatha-Patina Gita-Charito,\nJagannathah Swami Nayanapathagami Bhavatu Me.", "श्लोक 7 / Verse 7"),
                VerseLine("हर त्वं संसारं द्रुततरमसारं सुरपते,\nहर त्वं पापानां विततिमपरां यादवपते।\nअहो दीनेऽनाथे निहितचरणो निश्चितमिदं,\nजगन्नाथः स्वामी नयनपथगामी भवतु मे॥", "Hara Tvam Sansaram Drutataram-Asaram Surapate,\nHara Tvam Papanam Vitatim-Aparam Yadavapate.\nAho Dine'nathe Nihita-Charano Nishchitam-Idam,\nJagannathah Swami Nayanapathagami Bhavatu Me.", "श्लोक 8 / Verse 8")
            )
        ),
        aarti = SacredText(
            id = "jagannath_aarti",
            titleHi = "श्री जगन्नाथ जी की आरती",
            titleEn = "Shri Jagannath Aarti",
            subtitleHi = "जय जगन्नाथ जय बलभद्र जय सुभद्रा",
            subtitleEn = "Sacred Puri Dham Aarti",
            estimatedMinutes = 2,
            benefitsHi = "हृदय में अपार करुणा, भक्ति व पारिवारिक एकता प्रदान करती है।",
            benefitsEn = "Brings universal love, gratitude, and peace into the household.",
            verses = listOf(
                VerseLine("जय जगन्नाथ हरे, स्वामी जय जगन्नाथ हरे।\nनीलाचल निवासी प्रभु, सबके कष्ट हरे॥", "Jai Jagannath Hare, Swami Jai Jagannath Hare.\nDweller of Nilachala, remover of all sorrows."),
                VerseLine("बलभद्र भैया सँग, सुभद्रा बहन प्यारी।\nरथ पर चढ़ि निकले प्रभु, दर्शन मंगलकारी॥", "With elder brother Balabhadra and beloved sister Subhadra, riding the auspicious Rath."),
                VerseLine("चका नयन विशाल प्रभु, करुणा के सागर।\nतुलसी दल महाप्रसाद, भक्ति सुख आगर॥", "Large lotus-round eyes brimming with mercy; ocean of compassion."),
                VerseLine("जो जन आरती गावे, श्रद्धा प्रेम धरे।\nजगन्नाथ कृपा से, भव सागर पार तरे॥", "Whoever sings this Aarti with love crosses the ocean of worldly sorrow.")
            )
        ),
        mantras = listOf(
            DailyMantra(
                id = "jagannath_mantra",
                titleHi = "नीलाचल जगन्नाथ मंत्र",
                titleEn = "Nilachala Jagannath Mantra",
                mantraHi = "नीलाचल निवासाय नित्याय परमात्मने।\nबलभद्र सुभद्राभ्यां जगन्नाथाय ते नमः॥",
                mantraEn = "Nilachala Nivasaya Nityaya Paramatmane.\nBalabhadra Subhadrabhyam Jagannathaya Te Namaha.",
                meaningHi = "नीलाचल पर्वत के निवासी, बलभद्र व सुभद्रा सहित नित्य परमात्मा श्री जगन्नाथ को प्रणाम।",
                meaningEn = "Salutations to Eternal Supreme Lord Jagannath residing at Nilachala with Balabhadra and Subhadra.",
                effectsHi = listOf("करुणा, सहिष्णुता और वैश्विक प्रेम का विकास", "अहंकार का शमन एवं आध्यात्मिक शांति", "यात्रा और परिवार में मंगलमय रक्षा"),
                effectsEn = listOf("Cultivates compassion, humility, and universal love", "Dissolves ego and restores deep inner calm", "Invokes blessings for family unity and safe journeys"),
                recommendedCount = 21,
                bestTimeHi = "प्रातः स्नान के पश्चात",
                bestTimeEn = "Morning after bath"
            )
        )
    )

    val vitthal = Deity(
        id = "vitthal",
        nameHi = "श्री विठ्ठल (पांडुरंग)",
        nameEn = "Lord Vitthal (Vithoba)",
        epithetHi = "पंढरपुर नाथ • विठुमाउली",
        epithetEn = "Panduranga • Pandharpur, Maharashtra",
        regionHi = "महाराष्ट्र (पंढरपुर)",
        regionEn = "Maharashtra (Pandharpur)",
        category = DeityCategory.REGIONAL_INDIAN,
        sacredDayHi = "एकादशी (आषाढ़ी एवं कार्तिकी)",
        sacredDayEn = "Ekadashi (Ashadhi & Kartiki)",
        symbolGlyph = "विठ्ठल",
        primaryColorHex = 0xFFE65100,
        secondaryColorHex = 0xFF6D4C41,
        chalisa = SacredText(
            id = "vitthal_stuti",
            titleHi = "श्री पांडुरंग अभंग स्तुति",
            titleEn = "Shri Panduranga Abhang & Stuti",
            subtitleHi = "संत तुकाराम एवं ज्ञानेश्वर भक्ति धारा",
            subtitleEn = "Sacred Varkari Devotional Verses",
            estimatedMinutes = 3,
            benefitsHi = "माता-पिता की सेवा का भाव, सरल निर्मल भक्ति, मानसिक शांति एवं संतों की कृपा।",
            benefitsEn = "Awakens humble devotion, gratitude toward parents, inner joy, and the serene grace of the Varkari saints.",
            verses = listOf(
                VerseLine("सुन्दर ते ध्यान उभे विटेवरी। कर कटावरी ठेवूनिया॥", "Sundar Te Dhyan Ubhe Vitevari. Kar Katavari Thevuniya.", "अभंग / Abhang"),
                VerseLine("तुळसी हार गळा कासे पीतांबर। आवडे निरंतर हेचि ध्यान॥", "Tulasi Haar Gala Kase Pitambar. Aavade Nirantar Hechi Dhyan."),
                VerseLine("मकर कुंडले तळपती श्रवणी। कंठी कौस्तुभमणि विराजित॥", "Makar Kundale Talapati Shravani. Kanthi Kaustubhamani Virajit."),
                VerseLine("तुका म्हणे माझे हेचि सर्व सुख। पाहीन श्रीमुख आवडीने॥", "Tuka Mhane Majhe Hechi Sarva Sukh. Pahin Shrimukh Aavadine."),
                VerseLine("विठु माउली तू माउली जगाची। माउलीत मूर्ती विठ्ठलाची॥", "Vithu Mauli Tu Mauli Jagachi. Mauli Murti Vitthalachi."),
                VerseLine("पुंडलिक वरदे हरि विठ्ठल। श्री ज्ञानदेव तुकाराम। पंढरीनाथ महाराज की जय॥", "Pundalik Varade Hari Vitthal. Shri Dnyandev Tukaram. Pandharinath Maharaj Ki Jai!")
            )
        ),
        aarti = SacredText(
            id = "vitthal_aarti",
            titleHi = "श्री विठ्ठल आरती (युगे अठ्ठावीस)",
            titleEn = "Yuge Atthavis Vitthal Aarti",
            subtitleHi = "संत नामदेव कृत पांडुरंग आरती",
            subtitleEn = "Classic Pandharpur Aarti by Sant Namdev",
            estimatedMinutes = 3,
            benefitsHi = "भक्ति भाव, विनम्रता और घर में संतोष व शांति की वर्षा करती है।",
            benefitsEn = "Brings deep contentment, humility, and joyful bhakti into the home.",
            verses = listOf(
                VerseLine("युगे अठ्ठावीस विटेवरी उभा। वामांगी रखुमाई दिसे दिव्य शोभा॥\nपुंडलिकाचे भेटी परब्रह्म आले गा। चरणी वाहे भीमा उद्धरी जगा॥", "Yuge Atthavis Vitevari Ubha. Vamangi Rakhumai Dise Divya Shobha.\nPundalikache Bheti Parabrahma Aale Ga. Charani Vahe Bhima Uddhari Jaga.", "स्थायी / Refrain"),
                VerseLine("जय देव जय देव जय पांडुरंगा। रखुमाई वल्लभा राईच्या वल्लभा पावे जिवलगा॥", "Jai Dev Jai Dev Jai Panduranga. Rakhumai Vallabha Raichya Vallabha Pave Jivalaga."),
                VerseLine("तुळसीमाळा गळा कर ठेवुनि कटी। कासे पीतांबर कस्तुरी लल्लाटी॥\nदेव सुरवर नित्य येती भेटी। गरुड हनुमंत पुढे उभे राहती॥", "Tulasimala Gala Kar Thevuni Kati. Kase Pitambar Kasturi Lallati.\nDev Suravar Nitya Yeti Bheti. Garud Hanumant Pudhe Ubhe Rahati."),
                VerseLine("धन्य वेणूनाद अनुक्षेत्रपाळा। सुवर्णाची कमळे वनमाळा गळा॥\nराई रखुमाबाई राणीया सकळा। ओवाळिती राजा विठोबा सावळा॥", "Dhanya Venunad Anukshetrapala. Suvarnachi Kamale Vanamala Gala.\nRai Rakhumabai Raniya Sakala. Ovaliti Raja Vithoba Savala."),
                VerseLine("ओवाळू आरत्या कुरवंड्या येती। चंद्रभागेमाजी सोडुनिया देती॥\nदिंड्या पताका वैष्णव नाचती। पंढरीचा महिमा वर्णावा किती॥", "Ovalu Aartya Kuravandya Yeti. Chandrabhagemaji Soduniya Deti.\nDindya Pataka Vaishnav Nachati. Pandharicha Mahima Varnava Kiti."),
                VerseLine("आषाढी कार्तिकी भक्तजन येती। चंद्रभागेमाजी स्नान जे करिती॥\nदर्शन हेळामात्रे तया होय मुक्ती। केशवासी नामदेव भावे ओवाळिती॥", "Ashadhi Kartiki Bhaktajan Yeti. Chandrabhagemaji Snan Je Kariti.\nDarshan Helamatre Taya Hoya Mukti. Keshavasi Namdev Bhave Ovaliti.")
            )
        ),
        mantras = listOf(
            DailyMantra(
                id = "vitthal_naam",
                titleHi = "राम कृष्ण हरी एवं विठ्ठल मंत्र",
                titleEn = "Ram Krishna Hari Vitthal Mantra",
                mantraHi = "राम कृष्ण हरी। जय जय राम कृष्ण हरी॥\nविठ्ठल विठ्ठल जय हरि विठ्ठल॥",
                mantraEn = "Ram Krishna Hari. Jai Jai Ram Krishna Hari.\nVitthal Vitthal Jai Hari Vitthal.",
                meaningHi = "श्री राम, श्री कृष्ण और पांडुरंग विठ्ठल के अभेद पावन नाम का स्मरण।",
                meaningEn = "Meditating on the unified divine presence of Rama, Krishna, and beloved Mother-Father Vitthal.",
                effectsHi = listOf("माता-पिता एवं परिवार के प्रति प्रेम व सेवाभाव", "मन का तनाव और अहंकार तुरंत शांत होता है", "दैनिक कार्यों के साथ सहज नामस्मरण"),
                effectsEn = listOf("Deepens love and gratitude toward parents and family", "Calms ego and daily work stress effortlessly", "Ideal rhythmic mantra for mindful walking or meditation"),
                recommendedCount = 108,
                bestTimeHi = "प्रातः एवं एकादशी के दिन",
                bestTimeEn = "Morning and on Ekadashi"
            )
        )
    )

    val ayyappa = Deity(
        id = "ayyappa",
        nameHi = "भगवान अय्यप्पा",
        nameEn = "Lord Ayyappa",
        epithetHi = "धर्म शास्ता • सबरीमला स्वामी",
        epithetEn = "Dharma Sastha • Sabarimala, Kerala",
        regionHi = "केरल (सबरीमला)",
        regionEn = "Kerala (Sabarimala)",
        category = DeityCategory.REGIONAL_INDIAN,
        sacredDayHi = "शनिवार एवं मकर संक्रांति",
        sacredDayEn = "Saturday & Makaravilakku",
        symbolGlyph = "अय्य",
        primaryColorHex = 0xFF1B5E20,
        secondaryColorHex = 0xFFF9A825,
        chalisa = SacredText(
            id = "ayyappa_harivarasanam",
            titleHi = "श्री हरिहरात्मज अष्टकम् (हरिवरासनम्)",
            titleEn = "Harivarasanam (Ayyappa Ashtakam)",
            subtitleHi = "सबरीमला की पावन संध्या स्तुति",
            subtitleEn = "Complete Sabarimala Sacred Hymn",
            estimatedMinutes = 4,
            benefitsHi = "आत्म-संयम, शुद्ध आचरण, शांत निद्रा, शनि दोष शांति एवं आध्यात्मिक संतुलन।",
            benefitsEn = "Cultivates self-discipline, peaceful restful sleep, moral clarity, and spiritual balance.",
            verses = listOf(
                VerseLine("हरिवरासनं विश्वमोहनं, हरिदधीश्वरं आराध्यपादुकाम्।\nअरिविमर्दनं नित्यनर्तनं, हरिहरात्मजं देवमाश्रये॥", "Harivarasanam Vishwamohanam, Haridadhishwaram Aradhyapadukam.\nArivimardanam Nityanartanam, Hariharatmajam Devamashraye.", "श्लोक 1 / Verse 1"),
                VerseLine("शरणकीर्तनं शक्तमानसं, भरणलोलुपं नर्तनालसम्।\nअरुणभासुरं भूतनायकं, हरिहरात्मजं देवमाश्रये॥", "Sharanakirtanam Shaktamanasam, Bharanalolupam Nartanalasam.\nArunabhasuram Bhootanayakam, Hariharatmajam Devamashraye.", "श्लोक 2 / Verse 2"),
                VerseLine("प्रणयसत्यकं प्राणनायकं, प्रणतकल्पकं सुप्रभाञ्चितम्।\nप्रणवमन्दिरं कीर्तनप्रियं, हरिहरात्मजं देवमाश्रये॥", "Pranayasatyakam Prananayakam, Pranatakalpakam Suprabhanchitam.\nPranavamandiram Kirtanapriyam, Hariharatmajam Devamashraye.", "श्लोक 3 / Verse 3"),
                VerseLine("तुरगवाहनं सुन्दराननं, वरगदायुधं वेदवर्णितम्।\nगुरुकृपाकरं कीर्तनप्रियं, हरिहरात्मजं देवमाश्रये॥", "Turagavahanam Sundarananam, Varagadayudham Vedavarnitam.\nGurukripakaram Kirtanapriyam, Hariharatmajam Devamashraye.", "श्लोक 4 / Verse 4"),
                VerseLine("त्रिभुवनार्चितं देवतात्मकं, त्रिनयनप्रभुं दिव्यदेशिकम्।\nत्रिदशपूजितं चिन्तितप्रदं, हरिहरात्मजं देवमाश्रये॥", "Tribhuvanarchitam Devatatmakam, Trinayanaprabhum Divyadeshikam.\nTridashapujitam Chintitapradam, Hariharatmajam Devamashraye.", "श्लोक 5 / Verse 5"),
                VerseLine("भवभयापहं भावुकावहं, भुवनमोहनं भूतिभूषणम्।\nधवलवाहनं दिव्यवारणं, हरिहरात्मजं देवमाश्रये॥", "Bhavabhayapaham Bhavukavaham, Bhuvanamohanam Bhootibhushanam.\nDhavalavahanam Divyavaranam, Hariharatmajam Devamashraye.", "श्लोक 6 / Verse 6"),
                VerseLine("कलमृदुस्मितं सुन्दराननं, कलभकोमलं गात्रमोहनम्।\nकलभकेसरीवाजिवाहनं, हरिहरात्मजं देवमाश्रये॥", "Kalamridusmitam Sundarananam, Kalabhakomalam Gatramohanam.\nKalabhakesari Vajivahanam, Hariharatmajam Devamashraye.", "श्लोक 7 / Verse 7"),
                VerseLine("श्रितजनप्रियं चिन्तितप्रदं, श्रुतिविभूषणं साधुजीवनम्।\nश्रुतिमनोहरं गीतलालसं, हरिहरात्मजं देवमाश्रये॥", "Shritajanapriyam Chintitapradam, Shrutivibhushanam Sadhujivanam.\nShrutimanoharam Gitalalasam, Hariharatmajam Devamashraye.", "श्लोक 8 / Verse 8")
            )
        ),
        aarti = SacredText(
            id = "ayyappa_aarti",
            titleHi = "स्वामी अय्यप्पा आरती",
            titleEn = "Swami Ayyappa Aarti",
            subtitleHi = "स्वामिये शरणम अय्यप्पा",
            subtitleEn = "Sabarimala Deeparadhana Aarti",
            estimatedMinutes = 2,
            benefitsHi = "अन्तःकरण की शुद्धि और निर्भय जीवन का आशीर्वाद मिलता है।",
            benefitsEn = "Invokes purity of heart, inner peace, and divine guidance.",
            verses = listOf(
                VerseLine("स्वामिये शरणम अय्यप्पा, हरिहर सुतने अय्यप्पा।\nसबरीगिरि वासा धर्म शास्ता, करुणा सागर अय्यप्पा॥", "Swamiye Sharanam Ayyappa, Harihara Sutane Ayyappa.\nDweller of Sabari Hills, Lord of Dharma."),
                VerseLine("पम्पा तट पर दीप जले, मकर ज्योति सुखदायी।\nअठारह पावन सीढ़ियों पर, तेरी कृपा बरसाई॥", "Lamps glow on Pamba banks, Makara Jyoti brings blessings."),
                VerseLine("सत्य धर्म का मार्ग दिखाओ, मन के विकार मिटाओ।\nशरणम अय्यप्पा जय अय्यप्पा, भव से पार लगाओ॥", "Show us the path of truth and dharma; guide us across life's storms.")
            )
        ),
        mantras = listOf(
            DailyMantra(
                id = "ayyappa_sharanam",
                titleHi = "अय्यप्पा शरणम मंत्र",
                titleEn = "Swamiye Sharanam Ayyappa",
                mantraHi = "स्वामिये शरणम अय्यप्पा॥\nॐ भूतनाथाय विद्महे भवपुत्राय धीमहि तन्नो शास्ता प्रचोदयात्॥",
                mantraEn = "Swamiye Sharanam Ayyappa.\nOm Bhootanathaya Vidmahe Bhavaputraya Dhimahi Tanno Sastha Prachodayat.",
                meaningHi = "हे स्वामी अय्यप्पा मैं आपकी शरण में हूँ; धर्मशास्ता हमारी बुद्धि को सन्मार्ग पर प्रेरित करें।",
                meaningEn = "I surrender to Lord Ayyappa; may Dharma Sastha illuminate our intellect along the path of righteousness.",
                effectsHi = listOf("इन्द्रिय संयम, शुद्धता और आत्म-अनुशासन", "शनि ग्रह के कष्टों से राहत", "रात्रि में शांत और निर्भय निद्रा"),
                effectsEn = listOf("Builds self-discipline, clarity, and purity of habits", "Pacifies planetary turbulence", "Promotes peaceful, restful sleep"),
                recommendedCount = 108,
                bestTimeHi = "प्रातः एवं रात्रि शयन से पूर्व",
                bestTimeEn = "Morning and before sleep"
            )
        )
    )

    val venkateswara = Deity(
        id = "venkateswara",
        nameHi = "श्री वेंकटेश्वर बालाजी",
        nameEn = "Lord Venkateswara (Balaji)",
        epithetHi = "तिरुपति बालाजी • श्रीनिवास",
        epithetEn = "Tirupati Balaji • Andhra Pradesh",
        regionHi = "आंध्र प्रदेश (तिरुमला)",
        regionEn = "Andhra Pradesh (Tirumala)",
        category = DeityCategory.REGIONAL_INDIAN,
        sacredDayHi = "शनिवार एवं एकादशी",
        sacredDayEn = "Saturday & Ekadashi",
        symbolGlyph = "गोविन्द",
        primaryColorHex = 0xFFB71C1C,
        secondaryColorHex = 0xFFF5B841,
        chalisa = SacredText(
            id = "venkateswara_suprabhatam",
            titleHi = "श्री वेंकटेश्वर सुप्रभातम् एवं स्तोत्र",
            titleEn = "Shri Venkateswara Suprabhatam & Stotram",
            subtitleHi = "तिरुमला प्रभात मंगल स्तुति",
            subtitleEn = "Sacred Tirumala Morning Awakening Verses",
            estimatedMinutes = 4,
            benefitsHi = "कलियुग के प्रत्यक्ष देव की कृपा से ऋण मुक्ति, मंगलमय प्रभात, समृद्धि एवं कार्यसिद्धि।",
            benefitsEn = "Awakens auspicious morning energy, resolves burdens, and attracts enduring prosperity and grace.",
            verses = listOf(
                VerseLine("कौसल्या सुप्रजा राम पूर्वा सन्ध्या प्रवर्तते।\nउत्तिष्ठ नरशार्दूल कर्तव्यं दैवमाह्निकम्॥", "Kausalya Supraja Rama Purva Sandhya Pravartate.\nUttishtha Narashardula Kartavyam Daivamahnikam.", "सुप्रभातम् / Suprabhatam"),
                VerseLine("उत्तिष्ठोत्तिष्ठ गोविन्द उत्तिष्ठ गरुडध्वज।\nउत्तिष्ठ कमलाकान्त त्रैलोक्यं मङ्गलं कुरु॥", "Uttishthottishtha Govinda Uttishtha Garudadhwaja.\nUttishtha Kamalakanta Trailokyam Mangalam Kuru."),
                VerseLine("मातः समस्तजगतां मधुकैटभारेः,\nवक्षोविहारिणि मनोहरदिव्यमूर्ते।\nश्रीस्वामिनि श्रितजनप्रियदानशीले,\nश्रीवेङ्कटेशदयिते तव सुप्रभातम्॥", "Matah Samasta-Jagatam Madhu-Kaitabhareh,\nVaksho-Viharini Manohara-Divyamurte.\nShri-Swamini Shritajana-Priya-Danashile,\nShri-Venkatesha-Dayite Tava Suprabhatam."),
                VerseLine("श्रीशः कमलाकरो दयालुः, सप्तगिरिवासी श्रीनिवासः।\nभक्तवत्सलः गोविन्दराजः, मङ्गलं दिशतु सदा नः॥", "Shrishah Kamalakaro Dayaluh, Saptagirivasi Shrinivasah.\nBhaktavatsalah Govindarajah, Mangalam Dishatu Sada Nah."),
                VerseLine("विना वेङ्कटेशं न नाथो न नाथः,\nसदा वेङ्कटेशं स्मरामि स्मरामि।\nहरे वेङ्कटेश प्रसीद प्रसीद,\nप्रियं वेङ्कटेश प्रयच्छ प्रयच्छ॥", "Vina Venkatesham Na Natho Na Nathah,\nSada Venkatesham Smarami Smarami.\nHare Venkatesha Praseeda Praseeda,\nPriyam Venkatesha Prayachha Prayachha.", "समापन / Closing")
            )
        ),
        aarti = SacredText(
            id = "balaji_aarti",
            titleHi = "श्री तिरुपति बालाजी आरती",
            titleEn = "Tirupati Balaji Aarti",
            subtitleHi = "ॐ जय श्रीनिवास गोविन्दा",
            subtitleEn = "Sacred Saptagiri Aarti",
            estimatedMinutes = 2,
            benefitsHi = "परिवार में वैभव, आरोग्य व असीम कल्याण की प्राप्ति होती है।",
            benefitsEn = "Brings auspicious prosperity, good health, and peace.",
            verses = listOf(
                VerseLine("ॐ जय वेंकटेश्वर स्वामी, जय जय तिरुपति बालाजी।\nसप्तगिरि पर वास तुम्हारा, भक्तन के सुखदाता जी॥", "Om Jai Venkateswara Swami, Jai Jai Tirupati Balaji.\nDweller of the Seven Sacred Hills, giver of joy."),
                VerseLine("पद्मावती संग विराजे, शंख चक्र गदाधारी।\nगोविन्दा हरि गोविन्दा, गावत सब नर नारी॥", "Seated with Goddess Padmavati, holding Shankh and Chakra."),
                VerseLine("कलियुग के प्रत्यक्ष देव तुम, संकट हरने वाले।\nजो ध्यावे श्रीनिवास प्रभु को, सुख सम्पत्ति सब पाले॥", "Manifest protector of this age; all who remember Srinivasa prosper.")
            )
        ),
        mantras = listOf(
            DailyMantra(
                id = "venkateswara_mantra",
                titleHi = "श्री वेंकटेश्वर गोविन्द मंत्र",
                titleEn = "Venkateswara Govinda Mantra",
                mantraHi = "ॐ नमो वेंकटेशाय॥ गोविन्दा गोविन्दा॥",
                mantraEn = "Om Namo Venkatesaya. Govinda Govinda.",
                meaningHi = "सात पहाड़ियों के स्वामी, पापों को भस्म करने वाले श्री वेंकटेश्वर को प्रणाम।",
                meaningEn = "I bow to Lord Venkateswara, Lord of the Seven Hills who dissolves sorrow and blesses devotees.",
                effectsHi = listOf("आर्थिक उन्नति एवं संकटों का निवारण", "मन की इच्छाओं की शुभ पूर्ति", "प्रभातकाल में सकारात्मक ऊर्जा का संचार"),
                effectsEn = listOf("Attracts steady prosperity and removes financial hurdles", "Fulfills sincere prayers and vows", "Infuses the morning with serene optimism"),
                recommendedCount = 108,
                bestTimeHi = "प्रातःकाल ब्रह्म मुहूर्त या शनिवार",
                bestTimeEn = "Early morning or Saturday"
            )
        )
    )

    val khatuShyam = Deity(
        id = "khatu_shyam",
        nameHi = "खाटू श्याम जी",
        nameEn = "Baba Khatu Shyam Ji",
        epithetHi = "हारे का सहारा • शीश के दानी",
        epithetEn = "Haare Ka Sahara • Sikar, Rajasthan",
        regionHi = "राजस्थान (खाटू धाम)",
        regionEn = "Rajasthan (Khatu Dham)",
        category = DeityCategory.REGIONAL_INDIAN,
        sacredDayHi = "एकादशी एवं रविवार",
        sacredDayEn = "Ekadashi & Sunday",
        symbolGlyph = "श्याम",
        primaryColorHex = 0xFFD84315,
        secondaryColorHex = 0xFFC2185B,
        chalisa = SacredText(
            id = "khatu_shyam_chalisa",
            titleHi = "श्री खाटू श्याम चालीसा",
            titleEn = "Shri Khatu Shyam Chalisa",
            subtitleHi = "हारे के सहारे बाबा श्याम की स्तुति",
            subtitleEn = "Complete Devotional Verses of Baba Shyam",
            estimatedMinutes = 4,
            benefitsHi = "निराशा व कठिन परिस्थितियों में अद्भुत सहारा, बिगड़े कार्य बनना और व्यापार व जीवन में उन्नति।",
            benefitsEn = "Brings miraculous hope during setbacks, restores stalled efforts, and blesses devotees with unwavering support.",
            verses = listOf(
                VerseLine("श्री गुरु चरण सरोज रज, निज मन मुकुर सुधार।\nबरनूँ श्याम की विमल यश, जो दायक फल चार॥", "Shri Guru Charan Saroj Raj, Nij Man Mukur Sudhar.\nBaranun Shyam Ki Vimal Yash, Jo Dayak Phal Chaar.", "दोहा / Doha"),
                VerseLine("जय जय श्री श्याम बिहारी। मोरछड़ी कर शोभा न्यारी॥", "Jai Jai Shri Shyam Bihari. Morchhadi Kar Shobha Nyari.", "चौपाई / Verses"),
                VerseLine("बर्बरीक पाण्डव कुल तारा। भीम पौत्र अति बल उजियारा॥", "Barbarika Pandava Kul Tara. Bhima Pautra Ati Bal Ujiyara."),
                VerseLine("मातु अहिल्यावती के प्यारे। तीन बाण धारी जग तारे॥", "Matu Ahilyavati Ke Pyare. Teen Baan Dhari Jag Tare."),
                VerseLine("कृष्ण वचन पर शीश चढ़ाया। कलयुग में श्याम नाम पाया॥", "Krishna Vachan Par Sheesh Chadhaya. Kaliyug Mein Shyam Naam Paya."),
                VerseLine("खाटू नगरी धाम सुहावन। श्याम कुण्ड जल अति ही पावन॥", "Khatu Nagari Dham Suhavan. Shyam Kund Jal Ati Hi Pavan."),
                VerseLine("नीले घोड़े की असवारी। लखदातार कृपा है भारी॥", "Neele Ghode Ki Asawari. Lakhdatar Kripa Hai Bhari."),
                VerseLine("हारे का तुम एक सहारा। डूबती नैया का है किनारा॥", "Haare Ka Tum Ek Sahara. Doobti Naiya Ka Hai Kinara."),
                VerseLine("फागुन मेले भक्त हैं आते। निशान उठाए जयकार लगाते॥", "Phagun Mele Bhakt Hain Aate. Nishan Uthaye Jaikaar Lagate."),
                VerseLine("जो जन श्रद्धा से श्याम ध्यावे। बिगड़े कारज तुरंत बनावे॥", "Jo Jan Shraddha Se Shyam Dhyave. Bigade Karaj Turant Banave."),
                VerseLine("हारे का सहारा बाबा श्याम हमारा।\nजय श्री श्याम, जय खाटू वाले श्याम॥", "Haare Ka Sahara Baba Shyam Hamara.\nJai Shri Shyam, Jai Khatu Wale Shyam!", "समापन / Closing")
            )
        ),
        aarti = SacredText(
            id = "khatu_shyam_aarti",
            titleHi = "श्री खाटू श्याम जी की आरती",
            titleEn = "Om Jai Shri Shyam Hare Aarti",
            subtitleHi = "ॐ जय श्री श्याम हरे",
            subtitleEn = "Complete Khatu Dham Aarti",
            estimatedMinutes = 3,
            benefitsHi = "एकादशी पर गाने से जीवन में आशा, समृद्धि और बाबा श्याम की विशेष कृपा मिलती है।",
            benefitsEn = "Brings renewed optimism, grace, and divine backing during challenging times.",
            verses = listOf(
                VerseLine("ॐ जय श्री श्याम हरे, बाबा जय श्री श्याम हरे।\nखाटू धाम विराजत, अनुपम रूप धरे॥ ॐ जय श्री श्याम हरे॥", "Om Jai Shri Shyam Hare, Baba Jai Shri Shyam Hare.\nKhatu Dham Virajat, Anupam Roop Dhare. Om Jai Shri Shyam Hare.", "स्थायी / Refrain"),
                VerseLine("रतन जड़ित सिंहासन, सिर पर चँवर ढुरे।\nतन केसरिया बागो, कुण्डल श्रवण पड़े॥ ॐ जय श्री श्याम हरे॥", "Ratan Jadit Singhasan, Sir Par Chanvar Dhure.\nTan Kesariya Bago, Kundal Shravan Pade. Om Jai Shri Shyam Hare."),
                VerseLine("गल पुष्पों की माला, सिर पर मुकुट धरे।\nखेवत धूप अग्नि पर, दीपक ज्योति जले॥ ॐ जय श्री श्याम हरे॥", "Gal Pushpon Ki Mala, Sir Par Mukut Dhare.\nKhevat Dhoop Agni Par, Deepak Jyoti Jale. Om Jai Shri Shyam Hare."),
                VerseLine("मोदक खीर चूरमा, सुवर्ण थाल भरे।\nसेवक भोग लगावत, सेवा नित्य करे॥ ॐ जय श्री श्याम हरे॥", "Modak Kheer Churma, Suvarna Thaal Bhare.\nSevak Bhog Lagavat, Seva Nitya Kare. Om Jai Shri Shyam Hare."),
                VerseLine("झाँझ नगाड़ा और घड़ियाल, शंख मृदंग धुरे।\nभक्त आरती गावें, जय जयकार करे॥ ॐ जय श्री श्याम हरे॥", "Jhanjh Nagada Aur Ghadiyal, Shankh Mridang Dhure.\nBhakt Aarti Gaven, Jai Jaikaar Kare. Om Jai Shri Shyam Hare."),
                VerseLine("जो ध्यावे फल पावे, सब दुख से उबरे।\nसेवक जन निज मुख से, श्री श्याम श्याम उचरे॥ ॐ जय श्री श्याम हरे॥", "Jo Dhyave Phal Pave, Sab Dukh Se Ubare.\nSevak Jan Nij Mukh Se, Shri Shyam Shyam Uchare. Om Jai Shri Shyam Hare.")
            )
        ),
        mantras = listOf(
            DailyMantra(
                id = "khatu_shyam_mantra",
                titleHi = "श्री श्याम देवाय मंत्र",
                titleEn = "Shri Shyam Devaya Mantra",
                mantraHi = "ॐ श्री श्याम देवाय नमः॥",
                mantraEn = "Om Shri Shyam Devaya Namaha",
                meaningHi = "मैं हारे के सहारे, शीश के दानी बाबा श्री श्याम देव को प्रणाम करता हूँ।",
                meaningEn = "I bow to Baba Shri Shyam Dev, the protector of the humbled and giver of boundless grace.",
                effectsHi = listOf("कठिन समय व निराशा में नई राह और संबल", "रुके हुए व्यापार व कार्यों में गति", "अटूट आत्मविश्वास और मानसिक शांति"),
                effectsEn = listOf("Opens new doors during moments of hopelessness", "Revives stalled business and career efforts", "Builds steadfast faith and calm"),
                recommendedCount = 108,
                bestTimeHi = "एकादशी या प्रातः संध्या",
                bestTimeEn = "Ekadashi or daily morning/evening"
            )
        )
    )

    val kamakhya = Deity(
        id = "kamakhya",
        nameHi = "माँ कामाख्या",
        nameEn = "Maa Kamakhya",
        epithetHi = "नीलाचल शक्तिपीठ • असम",
        epithetEn = "Nilachal Shakti Peetha • Assam",
        regionHi = "असम एवं पूर्वोत्तर भारत",
        regionEn = "Assam & Northeast India",
        category = DeityCategory.REGIONAL_INDIAN,
        sacredDayHi = "शुक्रवार, अष्टमी एवं अम्बुबाची",
        sacredDayEn = "Friday & Ambubachi",
        symbolGlyph = "क्लीं",
        primaryColorHex = 0xFF880E4F,
        secondaryColorHex = 0xFFD84315,
        chalisa = SacredText(
            id = "kamakhya_stuti",
            titleHi = "माँ कामाख्या स्तुति एवं स्तोत्र",
            titleEn = "Maa Kamakhya Stuti & Stotram",
            subtitleHi = "नीलाचल शक्तिपीठ वंदना",
            subtitleEn = "Sacred Nilachal Shakti Peetha Hymn",
            estimatedMinutes = 3,
            benefitsHi = "सृजनात्मक शक्ति, मनोकामना पूर्ति, भय मुक्ति एवं आदिशक्ति का दिव्य आशीर्वाद।",
            benefitsEn = "Awakens creative vitality, fulfills noble aspirations, and grants the fierce compassion of Adi Shakti.",
            verses = listOf(
                VerseLine("कामाख्ये वरदे देवि नीलपर्वतवासिनि।\nत्वं देवि जगतां मातर्योनिमुद्रे नमोऽस्तु ते॥", "Kamakhye Varade Devi Nilaparvatavasini.\nTvam Devi Jagatam Matar Yonimudre Namostute.", "ध्यानम् / Dhyanam"),
                VerseLine("जय जय माँ कामाख्या देवी। नीलाचल पर्वत पर सेवी॥", "Jai Jai Maa Kamakhya Devi. Residing upon sacred Nilachal Hill."),
                VerseLine("ब्रह्मपुत्र तट पावन धामा। पूर्ण करत भक्तन सब कामा॥", "Beside the sacred Brahmaputra, fulfilling sincere prayers."),
                VerseLine("रक्तवस्त्र अरु मुकुट सुहावे। सिंहवाहिनी सब दुख नसावे॥", "Adorned in crimson radiance, dispeller of all distress."),
                VerseLine("दश महाविद्या संग विराजे। तव सुमिरन सब संकट भाजे॥", "Surrounded by the Ten Mahavidyas; remembrance dissolves all fear."),
                VerseLine("या देवी सर्वभूतेषु शक्तिरूपेण संस्थिता।\nनमस्तस्यै नमस्तस्यै नमस्तस्यै नमो नमः॥", "Ya Devi Sarvabhuteshu Shakti Rupena Samsthita.\nNamastasyai Namastasyai Namastasyai Namo Namah.")
            )
        ),
        aarti = SacredText(
            id = "kamakhya_aarti",
            titleHi = "माँ कामाख्या की आरती",
            titleEn = "Maa Kamakhya Aarti",
            subtitleHi = "जय माँ कामाख्या नीलाचल वासिनी",
            subtitleEn = "Sacred Shakti Peetha Aarti",
            estimatedMinutes = 2,
            benefitsHi = "आंतरिक ऊर्जा, साहस और पारिवारिक समृद्धि का आशीर्वाद मिलता है।",
            benefitsEn = "Awakens inner vitality, courage, and household prosperity.",
            verses = listOf(
                VerseLine("जय माँ कामाख्या जय जगदम्बा। नीलाचल वासिनी भक्ति अवलम्बा॥", "Jai Maa Kamakhya Jai Jagadamba. Pillar of devotion on Nilachal Hill."),
                VerseLine("जगत जननी आदि पराशक्ति। देहु माता निज निर्मल भक्ति॥", "Mother of the cosmos, bestow pure unwavering devotion."),
                VerseLine("धूप दीप नैवेद्य चढ़ाऊँ। तेरी आरती प्रेम से गाऊँ॥", "Offering incense and lamps, I sing your Aarti with love.")
            )
        ),
        mantras = listOf(
            DailyMantra(
                id = "kamakhya_mantra",
                titleHi = "माँ कामाख्या मंत्र",
                titleEn = "Maa Kamakhya Mantra",
                mantraHi = "ॐ क्लीं कामाख्यायै नमः॥",
                mantraEn = "Om Kleem Kamakhyayai Namaha",
                meaningHi = "मैं दिव्य शक्ति और सृजन की अधिष्ठात्री माँ कामाख्या को नमन करता हूँ।",
                meaningEn = "I bow to Mother Kamakhya, source of creative grace and spiritual fulfillment.",
                effectsHi = listOf("सकारात्मक आकर्षण एवं सृजनात्मक ऊर्जा", "मनोकामना सिद्धि और मानसिक शक्ति", "बाधाओं और नकारात्मक प्रभावों से रक्षा"),
                effectsEn = listOf("Awakens creative vitality and auspicious harmony", "Strengthens resolve toward worthy goals", "Shields against negative influences"),
                recommendedCount = 108,
                bestTimeHi = "शुक्रवार या अष्टमी संध्या",
                bestTimeEn = "Friday or Ashtami evening"
            )
        )
    )

    val kali = Deity(
        id = "kali",
        nameHi = "माँ काली (दक्षिणेश्वर)",
        nameEn = "Maa Kali (Dakshineswar)",
        epithetHi = "भवतारिणी • महाकाली",
        epithetEn = "Bhavatarini • Bengal & Eastern India",
        regionHi = "पश्चिम बंगाल (दक्षिणेश्वर / कालीघाट)",
        regionEn = "West Bengal (Dakshineswar)",
        category = DeityCategory.REGIONAL_INDIAN,
        sacredDayHi = "शनिवार, मंगलवार एवं अमावस्या",
        sacredDayEn = "Saturday & Amavasya",
        symbolGlyph = "क्रीं",
        primaryColorHex = 0xFF4A148C,
        secondaryColorHex = 0xFFC2185B,
        chalisa = SacredText(
            id = "kali_chalisa",
            titleHi = "श्री महाकाली चालीसा",
            titleEn = "Shri Mahakali Chalisa",
            subtitleHi = "जय काली कंकाल मालिनी",
            subtitleEn = "Complete Protective Verses of Maa Kali",
            estimatedMinutes = 4,
            benefitsHi = "भय, अन्याय एवं नकारात्मक ऊर्जा का पूर्ण नाश; समय प्रबंधन, निर्भीकता और आध्यात्मिक जागृति।",
            benefitsEn = "Destroys deep-seated fears and negative forces, awakens fearless truth, and accelerates spiritual liberation.",
            verses = listOf(
                VerseLine("जय काली कंकाल मालिनी। जय मंगला महा कपालिनी॥", "Jai Kali Kankal Malini. Jai Mangala Maha Kapalini.", "स्तुति / Praise"),
                VerseLine("रक्तबीज वध कारिणि माता। सदा भक्तन की सुखदाता॥", "Raktabeej Vadh Karini Mata. Sada Bhaktan Ki Sukhdata."),
                VerseLine("शिरो मालिका भूषित अंगे। जय काली जय मधुकैटभ भंगे॥", "Shiro Malika Bhushit Ange. Jai Kali Jai Madhukaitabh Bhange."),
                VerseLine("काली कामदा काम रूपिणी। जगदम्बा शशिभाल भामिनी॥", "Kali Kamada Kaam Roopini. Jagadamba Shashibhal Bhamini."),
                VerseLine("दक्षिणेश्वर धाम सुहावन। रामकृष्ण की जननी पावन॥", "Dakshineswar Dham Suhavan. Beloved Mother of Sri Ramakrishna."),
                VerseLine("खड्ग खप्पर वर अभय धारी। दुष्ट दलन जग मंगलकारी॥", "Khadga Khappar Var Abhay Dhari. Bestower of fearlessness and grace."),
                VerseLine("जहाँ-जहाँ भक्त तुम्हें पुकारे। तत्क्षण मातु संकट टारे॥", "Wherever a devotee calls with a sincere heart, Mother removes distress instantly."),
                VerseLine("सर्व बाधा विनिर्मुक्तो, धन धान्य सुतान्वितः।\nमनुष्यो मत्प्रसादेन, भविष्यति न संशयः॥", "Sarva Badha Vinirmukto, Dhan Dhanya Sutanvitah.\nManushyo Matprasadena, Bhavishyati Na Samshayah.", "फलश्रुति / Blessing")
            )
        ),
        aarti = SacredText(
            id = "kali_aarti",
            titleHi = "माँ महाकाली की आरती",
            titleEn = "Maa Mahakali Aarti",
            subtitleHi = "मंगल की सेवा सुन मेरी देवा",
            subtitleEn = "Sacred Dakshineswar Aarti",
            estimatedMinutes = 2,
            benefitsHi = "आंतरिक भय, भ्रम व कष्टों को दूर कर दिव्य शांति देती है।",
            benefitsEn = "Clears confusion and fear, filling the heart with fierce maternal peace.",
            verses = listOf(
                VerseLine("मंगल की सेवा सुन मेरी देवा, हाथ जोड़ तेरे द्वार खड़े।\nपान सुपारी ध्वजा नारियल, ले ज्वाला तेरी भेंट धरे॥", "Mangal Ki Seva Sun Meri Deva, Haath Jod Tere Dwaar Khade.\nPaan Supari Dhwaja Nariyal, Le Jwala Teri Bhent Dhare."),
                VerseLine("सुन जगदम्बे कर न विलम्बे, सन्तन के भण्डार भरे।\nसन्तन प्रतिपाली सदा खुशहाली, जय काली कल्याण करे॥", "Sun Jagadambe Kar Na Vilambe, Santan Ke Bhandar Bhare.\nSantan Pratipali Sada Khushhali, Jai Kali Kalyan Kare."),
                VerseLine("बुद्धि विधाता तू जगमाता, मेरा कारज सिद्ध करे।\nचरण कमल का लिया आसरा, शरण तुम्हारी आन पड़े॥", "Buddhi Vidhata Tu Jagmata, Mera Karaj Siddha Kare.\nCharan Kamal Ka Liya Aasara, Sharan Tumhari Aan Pade.")
            )
        ),
        mantras = listOf(
            DailyMantra(
                id = "kali_beej",
                titleHi = "महाकाली बीज मंत्र",
                titleEn = "Mahakali Beej Mantra",
                mantraHi = "ॐ क्रीं कालिकायै नमः॥",
                mantraEn = "Om Kreem Kalikayai Namaha",
                meaningHi = "मैं काल की अधिष्ठात्री, अज्ञान का नाश करने वाली माँ काली को प्रणाम करता हूँ।",
                meaningEn = "I bow to Mother Kali, master of time who cuts through illusion and fear.",
                effectsHi = listOf("अज्ञान, भय और नकारात्मक विचारों का नाश", "जीवन में साहस और सत्यनिष्ठा का उदय", "आध्यात्मिक सुरक्षा व तीव्र रूपांतरण"),
                effectsEn = listOf("Cuts through fear, illusion, and negative habits", "Awakens fearless truth and inner strength", "Provides strong spiritual protection"),
                recommendedCount = 108,
                bestTimeHi = "संध्या या शनिवार प्रातः",
                bestTimeEn = "Evening or Saturday morning"
            )
        )
    )

    val all: List<Deity> = listOf(
        murugan, jagannath, vitthal, ayyappa, venkateswara, khatuShyam, kamakhya, kali
    )
}
