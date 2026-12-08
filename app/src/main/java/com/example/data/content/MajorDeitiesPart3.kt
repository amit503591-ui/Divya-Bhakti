package com.example.data.content

import com.example.data.model.DailyMantra
import com.example.data.model.Deity
import com.example.data.model.DeityCategory
import com.example.data.model.SacredText
import com.example.data.model.VerseLine

object MajorDeitiesPart3 {

    val saraswati = Deity(
        id = "saraswati",
        nameHi = "माँ सरस्वती",
        nameEn = "Goddess Saraswati",
        epithetHi = "वीणावादिनी • विद्या दायिनी",
        epithetEn = "Veenavadini • Goddess of Wisdom & Arts",
        regionHi = "समस्त भारत",
        regionEn = "Pan-India",
        category = DeityCategory.MAJOR_INDIAN,
        sacredDayHi = "गुरुवार एवं वसंत पंचमी",
        sacredDayEn = "Thursday & Basant Panchami",
        symbolGlyph = "ऐं",
        primaryColorHex = 0xFF0277BD,
        secondaryColorHex = 0xFFFBC02D,
        chalisa = SacredText(
            id = "saraswati_chalisa",
            titleHi = "श्री सरस्वती चालीसा",
            titleEn = "Shri Saraswati Chalisa",
            subtitleHi = "संपूर्ण दोहा एवं स्तुति चौपाइयाँ",
            subtitleEn = "Complete Wisdom Invocation Chalisa",
            estimatedMinutes = 4,
            benefitsHi = "विद्यार्थियों के लिए स्मरण शक्ति, वाणी की मधुरता, कला-संगीत में निपुणता और परीक्षा में सफलता।",
            benefitsEn = "Enhances memory, academic excellence, articulate speech, creative mastery in arts, and mental clarity.",
            verses = listOf(
                VerseLine("जनक जननि पद्मरज, निज मस्तक पर धारि।\nबन्दौं मातु सरस्वती, बुद्धि बल दे दातारि॥", "Janak Janani Padmaraj, Nij Mastak Par Dhari.\nBandaun Matu Saraswati, Buddhi Bal De Datari.", "दोहा / Doha"),
                VerseLine("जय श्री सकल बुद्धि बलरासी। जय सर्वज्ञ अमर अविनाशी॥", "Jai Shri Sakal Buddhi Balarasi. Jai Sarvagya Amar Avinashi.", "चौपाई / Verses"),
                VerseLine("जय जय जय वीणाकर धारी। करती सदा सुहंस सवारी॥", "Jai Jai Jai Veenakar Dhari. Karti Sada Suhans Sawari."),
                VerseLine("रूप चतुर्भुजधारी माता। सकल विश्व अन्दर विख्याता॥", "Roop Chaturbhujadhari Mata. Sakal Vishwa Andar Vikhyata."),
                VerseLine("जग में पाप बुद्धि जब होती। जबहि धर्म की फीकी ज्योती॥", "Jag Mein Paap Buddhi Jab Hoti. Jabahi Dharma Ki Phiki Jyoti."),
                VerseLine("तबहि मातु ले निज अवतारा। पाप हीन करती महि तारा॥", "Tabahi Matu Le Nij Avatara. Paap Heen Karti Mahi Tara."),
                VerseLine("बाल्मीकि जी थे बहम ज्ञानी। तव प्रसाद जानै संसारी॥", "Valmiki Ji The Baham Gyani. Tav Prasad Janai Sansari."),
                VerseLine("रामायण जो रचे बनाई। आदि कवी की पदवी पाई॥", "Ramayana Jo Rache Banai. Aadi Kavi Ki Padavi Pai."),
                VerseLine("कालिदास जो भये विख्याता। तेरी कृपा दृष्टि से माता॥", "Kalidas Jo Bhaye Vikhyata. Teri Kripa Drishti Se Mata."),
                VerseLine("तुलसी सूर आदि विद्वाना। भये और जो ज्ञानी नाना॥", "Tulsi Soor Aadi Vidwana. Bhaye Aur Jo Gyani Nana."),
                VerseLine("तिन्हहिं न और रहेउ अवलम्बा। केवल कृपा आपकी अम्बा॥", "Tinhahin Na Aur Raheu Avalamba. Keval Kripa Aapki Amba."),
                VerseLine("करहु कृपा सोइ मातु भवानी। दुखित दीन निज दासहि जानी॥", "Karahu Kripa Soi Matu Bhavani. Dukhit Deen Nij Dasahi Jani."),
                VerseLine("पुत्र करै अपराध बहूता। तेहि न धरई चित सुन्दर माता॥", "Putra Karai Aparadh Bahoota. Tehi Na Dharai Chit Sundar Mata."),
                VerseLine("राखु लाज जननी अब मेरी। विनय करूँ बहु भाँति घनेरी॥", "Rakhu Laaj Janani Ab Meri. Vinay Karun Bahu Bhanti Ghaneri."),
                VerseLine("मैं अनाथ तेरी अवलम्बा। कृपा करौ जय जय जगदम्बा॥", "Main Anath Teri Avalamba. Kripa Karau Jai Jai Jagadamba."),
                VerseLine("मधु कैटभ जो अति बलवाना। बाहुयुद्ध विष्णु ते ठाना॥", "Madhu Kaitabh Jo Ati Balavana. Bahuyuddha Vishnu Te Thana."),
                VerseLine("समर हजार पाँच में घोरा। फिर भी मुख उनसे नहिं मोरा॥", "Samar Hajar Paanch Mein Ghora. Phir Bhi Mukh Unse Nahin Mora."),
                VerseLine("मातु सहाय भई तेहि काला। बुद्धि विपरीत करी खलहाला॥", "Matu Sahay Bhai Tehi Kala. Buddhi Viparit Kari Khalahala."),
                VerseLine("तेहि ते मृत्यु भई खल केरी। पुरवहु मातु मनोरथ मेरी॥", "Tehi Te Mrityu Bhai Khal Keri. Puravahu Matu Manorath Meri."),
                VerseLine("चण्ड मुण्ड जो थे विख्याता। क्षण महुँ संहारेउ तेहि माता॥", "Chand Mund Jo The Vikhyata. Kshan Mahun Sanhareu Tehi Mata."),
                VerseLine("ध्यान धरे जो जन मन लाई। विद्या बुद्धि सुयश को पाई॥\nमातु सरस्वती चालीसा, जो पढ़ै नित प्रतिदिन।\nबुद्धि विवेक प्रबल होय, मिटै अज्ञान मलीन॥", "Dhyan Dhare Jo Jan Man Lai. Vidya Buddhi Suyash Ko Pai.\nMatu Saraswati Chalisa, Jo Padhai Nit Pratidin.\nBuddhi Vivek Prabal Hoya, Mitai Agyan Maleen.", "समापन दोहा / Closing Doha")
            )
        ),
        aarti = SacredText(
            id = "saraswati_aarti",
            titleHi = "माँ सरस्वती की आरती",
            titleEn = "Om Jai Saraswati Mata Aarti",
            subtitleHi = "ॐ जय सरस्वती माता",
            subtitleEn = "Complete Sacred Aarti",
            estimatedMinutes = 3,
            benefitsHi = "अध्ययन, लेखन व संगीत साधना से पूर्व करने पर एकाग्रता और सृजनशीलता में अद्भुत वृद्धि होती है।",
            benefitsEn = "Awakens focus, eloquence, and creativity before study, teaching, or artistic practice.",
            verses = listOf(
                VerseLine("ॐ जय सरस्वती माता, मैया जय सरस्वती माता।\nसद्गुण वैभव शालिनी, त्रिभुवन विख्याता॥ ॐ जय सरस्वती माता॥", "Om Jai Saraswati Mata, Maiya Jai Saraswati Mata.\nSadgun Vaibhav Shalini, Tribhuvan Vikhyata. Om Jai Saraswati Mata.", "स्थायी / Refrain"),
                VerseLine("चन्द्रवदनि पद्मासिनि, द्युति मंगलकारी।\nसोहे शुभ हंस सवारी, अतुल तेजधारी॥ ॐ जय सरस्वती माता॥", "Chandravadani Padmasini, Dyuti Mangalkari.\nSohe Shubh Hans Sawari, Atul Tejadhari. Om Jai Saraswati Mata."),
                VerseLine("बाएँ कर में वीणा, दाएँ कर माला।\nशीश मुकुट मणि सोहे, गल मोतियन माला॥ ॐ जय सरस्वती माता॥", "Bayen Kar Mein Veena, Dayen Kar Mala.\nSheesh Mukut Mani Sohe, Gal Motiyan Mala. Om Jai Saraswati Mata."),
                VerseLine("देवी शरण जो आए, उनका उद्धार किया।\nपैठि मंथरा दासी, रावण संहार किया॥ ॐ जय सरस्वती माता॥", "Devi Sharan Jo Aaye, Unka Uddhar Kiya.\nPaithi Manthara Dasi, Ravan Sanhar Kiya. Om Jai Saraswati Mata."),
                VerseLine("विद्या ज्ञान प्रदायिनी, ज्ञान प्रकाश भरो।\nमोह अज्ञान और तिमिर का, जग से नाश करो॥ ॐ जय सरस्वती माता॥", "Vidya Gyan Pradayini, Gyan Prakash Bharo.\nMoha Agyan Aur Timir Ka, Jag Se Nash Karo. Om Jai Saraswati Mata."),
                VerseLine("धूप दीप फल मेवा, माँ स्वीकार करो।\nज्ञानचक्षु दे माता, जग निस्तार करो॥ ॐ जय सरस्वती माता॥", "Dhoop Deep Phal Mewa, Maa Sweekar Karo.\nGyanchakshu De Mata, Jag Nistar Karo. Om Jai Saraswati Mata."),
                VerseLine("माँ सरस्वती की आरती, जो कोई जन गावे।\nहितकारी सुखकारी, ज्ञान भक्ति पावे॥ ॐ जय सरस्वती माता॥", "Maa Saraswati Ki Aarti, Jo Koi Jan Gave.\nHitakari Sukhakari, Gyan Bhakti Pave. Om Jai Saraswati Mata.")
            )
        ),
        mantras = listOf(
            DailyMantra(
                id = "saraswati_vandana",
                titleHi = "सरस्वती विद्या मंत्र",
                titleEn = "Saraswati Vidya Mantra",
                mantraHi = "ॐ ऐं सरस्वत्यै नमः॥",
                mantraEn = "Om Aim Saraswatyai Namaha",
                meaningHi = "मैं ज्ञान, कला और वाणी की अधिष्ठात्री माँ सरस्वती को प्रणाम करता हूँ।",
                meaningEn = "I bow to Goddess Saraswati, radiant source of wisdom, learning, and sacred sound.",
                effectsHi = listOf("एकाग्रता और स्मरण शक्ति में तेज वृद्धि", "परीक्षा, साक्षात्कार और वाक्-कौशल में सिद्धि", "कला, संगीत एवं लेखन में प्रेरणा"),
                effectsEn = listOf("Boosts concentration, retention, and clarity of thought", "Supports exams, interviews, and eloquent speech", "Inspires creativity in music, writing, and arts"),
                recommendedCount = 108,
                bestTimeHi = "प्रातः अध्ययन प्रारंभ करने से पूर्व",
                bestTimeEn = "Early morning before study or creative work"
            )
        )
    )

    val rama = Deity(
        id = "rama",
        nameHi = "प्रभु श्री राम",
        nameEn = "Lord Rama",
        epithetHi = "मर्यादा पुरुषोत्तम • रघुनंदन",
        epithetEn = "Maryada Purushottam • Ideal of Dharma",
        regionHi = "समस्त भारत (अयोध्या)",
        regionEn = "Pan-India (Ayodhya)",
        category = DeityCategory.MAJOR_INDIAN,
        sacredDayHi = "रविवार, मंगलवार एवं राम नवमी",
        sacredDayEn = "Sunday & Ram Navami",
        symbolGlyph = "राम",
        primaryColorHex = 0xFFD84315,
        secondaryColorHex = 0xFFF5B841,
        chalisa = SacredText(
            id = "ram_chalisa",
            titleHi = "श्री राम चालीसा",
            titleEn = "Shri Ram Chalisa",
            subtitleHi = "संपूर्ण दोहा एवं चौपाइयाँ",
            subtitleEn = "Complete Sacred Verses of Shri Rama",
            estimatedMinutes = 5,
            benefitsHi = "धर्मनिष्ठा, पारिवारिक सद्भाव, सम्मान, निर्भयता एवं जीवन में सही मार्ग का बोध।",
            benefitsEn = "Cultivates righteousness, family harmony, dignity, inner steadiness, and guidance in difficult choices.",
            verses = listOf(
                VerseLine("आदौ राम तपोवनादि गमनं हत्वा मृगं काञ्चनम्।\nवैदेही हरणं जटायु मरणं सुग्रीव सम्भाषणम्॥", "Aadau Ram Tapovanadi Gamanam Hatwa Mrigam Kanchanam.\nVaidehi Haranam Jatayu Maranam Sugriva Sambhashanam.", "मंगलाचरण / Invocation"),
                VerseLine("आत्मा राम अनन्त निधाना। जय रघुपति मर्यादा प्राणा॥", "Aatma Ram Anant Nidhana. Jai Raghupati Maryada Prana.", "चौपाई / Verses"),
                VerseLine("कौशल्या सुत दशरथ प्यारे। भक्तन के तुम प्राण अधारे॥", "Kaushalya Sut Dasharath Pyare. Bhaktan Ke Tum Pran Adhare."),
                VerseLine("बाल रूप धरि लीला कीन्हा। मुनि विश्वामित्र संग लीन्हा॥", "Baal Roop Dhari Leela Kinha. Muni Vishwamitra Sang Linha."),
                VerseLine("ताड़का सुबाहु असुर संहारे। यज्ञ सफल करि मुनि उबारे॥", "Tadaka Subahu Asur Sanhare. Yajna Safal Kari Muni Ubare."),
                VerseLine("गौतम नारी अहिल्या तारी। चरण स्पर्श महिमा अति भारी॥", "Gautam Nari Ahilya Tari. Charan Sparsha Mahima Ati Bhari."),
                VerseLine("जनकपुरी में धनुष चढ़ाया। सीता जी संग ब्याह रचाया॥", "Janakpuri Mein Dhanush Chadhaya. Sita Ji Sang Byah Rachaya."),
                VerseLine("पितु आज्ञा सिर धारि कृपाला। वन को गमन कियो दीनदयाला॥", "Pitu Agya Sir Dhari Kripala. Van Ko Gaman Kiyo Deendayala."),
                VerseLine("लखन सिया संग प्रेम अपारा। केवट नाव चढ़ि गंगा पारा॥", "Lakhan Siya Sang Prem Apara. Kewat Naav Chadhi Ganga Para."),
                VerseLine("शबरी के जूठे फल खाए। प्रेम भक्ति का मान बढ़ाए॥", "Shabari Ke Joothe Phal Khaye. Prem Bhakti Ka Maan Badhaye."),
                VerseLine("हनुमत सुग्रीव मित्र बनाए। बालि वध करि राज दिलाए॥", "Hanumat Sugriv Mitra Banaye. Bali Vadh Kari Raj Dilaye."),
                VerseLine("सिन्धु पार करि सेतु बंधाया। लंकापति रावण को हराया॥", "Sindhu Paar Kari Setu Bandhaya. Lankapati Ravan Ko Haraya."),
                VerseLine("विभीषण को लंका दीन्हा। धर्म ध्वजा जग में ऊँच कीन्हा॥", "Vibhishan Ko Lanka Dinha. Dharma Dhwaja Jag Mein Oonch Kinha."),
                VerseLine("अवधपुरी लौटे रघुराई। घर-घर दीप जले हरषाई॥", "Avadhpuri Laute Raghurai. Ghar-Ghar Deep Jale Harashai."),
                VerseLine("राम राज्य सुख शान्ति विराजे। दैहिक दैविक ताप न बाजे॥", "Ram Rajya Sukh Shanti Viraje. Daihik Daivik Taap Na Baje."),
                VerseLine("जो यह पढ़ै श्री राम चालीसा। सदा सहाय रहें जगदीशा॥\nश्री रामचन्द्र कृपालु भजु, मन हरण भव भय दारुणम्।\nनव कञ्ज लोचन कञ्ज मुख, कर कञ्ज पद कञ्जारुणम्॥", "Jo Yah Padhai Shri Ram Chalisa. Sada Sahay Rahen Jagadisha.\nShri Ramachandra Kripalu Bhaju, Man Haran Bhav Bhay Darunam.\nNav Kanja Lochan Kanja Mukh, Kar Kanja Pad Kanjarunam.", "समापन / Closing")
            )
        ),
        aarti = SacredText(
            id = "ram_aarti",
            titleHi = "श्री रामचन्द्र कृपालु स्तुति एवं आरती",
            titleEn = "Shri Ramachandra Kripalu Aarti",
            subtitleHi = "श्री रामचन्द्र कृपालु भजुमन",
            subtitleEn = "Complete Goswami Tulsidas Stuti & Aarti",
            estimatedMinutes = 3,
            benefitsHi = "मन को निर्मल करती है, भय मिटाती है तथा घर में मर्यादा, प्रेम व शांति स्थापित करती है।",
            benefitsEn = "Purifies the mind, dispels existential fear, and brings serene grace and harmony to the home.",
            verses = listOf(
                VerseLine("श्री रामचन्द्र कृपालु भजुमन, हरण भवभय दारुणम्।\nनव कञ्ज लोचन, कञ्ज मुख, कर कञ्ज, पद कञ्जारुणम्॥", "Shri Ramachandra Kripalu Bhajuman, Haran Bhavabhay Darunam.\nNav Kanja Lochan, Kanja Mukh, Kar Kanja, Pad Kanjarunam.", "स्तुति / Stuti"),
                VerseLine("कन्दर्प अगणित अमित छवि, नव नील नीरद सुन्दरम्।\nपट पीत मानहुँ तड़ित रुचि, शुचि नौमि जनक सुतावरम्॥", "Kandarpa Aganit Amit Chhavi, Nav Neel Neerad Sundaram.\nPat Peet Manahun Tadit Ruchi, Shuchi Naumi Janak Sutavaram."),
                VerseLine("भजु दीनबन्धु दिनेश दानव, दैत्य वंश निकन्दनम्।\nरघुनन्द आनन्द कन्द कोशल, चन्द दशरथ नन्दनम्॥", "Bhaju Deenbandhu Dinesh Danav, Daitya Vansh Nikandanam.\nRaghunand Anand Kand Koshal, Chand Dasharath Nandanam."),
                VerseLine("सिर मुकुट कुण्डल तिलक चारु, उदारु अङ्ग विभूषणम्।\nआजानुभुज शर चाप धर, संग्राम जित खरदूषणम्॥", "Sir Mukut Kundal Tilak Charu, Udaru Ang Vibhushanam.\nAajanubhuj Shar Chaap Dhar, Sangram Jit Kharadushanam."),
                VerseLine("इति वदति तुलसीदास शंकर, शेष मुनि मन रञ्जनम्।\nमम हृदय कञ्ज निवास कुरु, कामादि खल दल गञ्जनम्॥", "Iti Vadati Tulsidas Shankar, Shesh Muni Man Ranjanam.\nMam Hriday Kanja Nivas Kuru, Kamadi Khal Dal Ganjanam."),
                VerseLine("आरती श्री रामायण जी की। कीरति कलित ललित सिय पी की॥\nगावत ब्रह्मादिक मुनि नारद। वाल्मीकि विज्ञान विशारद॥", "Aarti Shri Ramayana Ji Ki. Kirati Kalit Lalit Siya Pi Ki.\nGavat Brahmadik Muni Narad. Valmiki Vigyan Visharad.")
            )
        ),
        mantras = listOf(
            DailyMantra(
                id = "ram_tarak",
                titleHi = "श्री राम तारक मंत्र",
                titleEn = "Shri Ram Tarak Mantra",
                mantraHi = "श्री राम जय राम जय जय राम॥",
                mantraEn = "Shri Ram Jai Ram Jai Jai Ram",
                meaningHi = "मर्यादा पुरुषोत्तम श्री राम की सदा विजय हो, उनका पावन नाम हृदय में बस जाए।",
                meaningEn = "Victory to Lord Rama, the radiant embodiment of truth, compassion, and inner peace.",
                effectsHi = listOf("अत्यंत सरल और शक्तिशाली तारक मंत्र", "हृदय में धैर्य, सत्य और शांति का विकास", "अंतर्मन के भय और अशांति का पूर्ण नाश"),
                effectsEn = listOf("Simple yet deeply transformative liberating chant", "Cultivates patience, truth, and emotional poise", "Dissolves inner restlessness and fear"),
                recommendedCount = 108,
                bestTimeHi = "प्रातः एवं संध्या किसी भी समय",
                bestTimeEn = "Morning, evening, or anytime peacefully"
            )
        )
    )

    val shani = Deity(
        id = "shani",
        nameHi = "श्री शनि देव",
        nameEn = "Lord Shani Dev",
        epithetHi = "कर्मफल दाता • न्यायधीश",
        epithetEn = "Karmaphala Data • Lord of Justice",
        regionHi = "समस्त भारत (शनि शिंगणापुर)",
        regionEn = "Pan-India (Shani Shingnapur)",
        category = DeityCategory.MAJOR_INDIAN,
        sacredDayHi = "शनिवार",
        sacredDayEn = "Saturday",
        symbolGlyph = "शं",
        primaryColorHex = 0xFF283593,
        secondaryColorHex = 0xFF546E7A,
        chalisa = SacredText(
            id = "shani_chalisa",
            titleHi = "श्री शनि चालीसा",
            titleEn = "Shri Shani Chalisa",
            subtitleHi = "संपूर्ण दोहा एवं चौपाइयाँ",
            subtitleEn = "Complete Verses for Karma & Protection",
            estimatedMinutes = 4,
            benefitsHi = "साढ़ेसाती एवं ढैय्या के कष्टों में शांति, न्याय की प्राप्ति, अनुशासन, परिश्रम का उचित फल।",
            benefitsEn = "Eases Saturn transit challenges (Sade Sati), strengthens discipline, rewards honest hard work, and brings justice.",
            verses = listOf(
                VerseLine("जय गणेश गिरिजा सुवन, मंगल करण कृपाल।\nदीनन के दुख दूर करि, कीजै नाथ निहाल॥", "Jai Ganesh Girija Suvan, Mangal Karan Kripal.\nDeenan Ke Dukh Door Kari, Kijai Nath Nihal.", "दोहा / Doha"),
                VerseLine("जय जय श्री शनिदेव प्रभु, सुनहु विनय महाराज।\nकरहु कृपा हे रवि तनय, राखहु जन की लाज॥", "Jai Jai Shri Shanidev Prabhu, Sunahu Vinay Maharaj.\nKarahu Kripa He Ravi Tanay, Rakhahu Jan Ki Laaj."),
                VerseLine("जयति जयति शनिदेव दयाला। करत सदा भक्तन प्रतिपाला॥", "Jayati Jayati Shanidev Dayala. Karat Sada Bhaktan Pratipala.", "चौपाई / Verses"),
                VerseLine("चारि भुजा, तनु श्याम विराजै। माथे रतन मुकुट छवि छाजै॥", "Chari Bhuja, Tanu Shyam Virajai. Mathe Ratan Mukut Chhavi Chhajai."),
                VerseLine("परम विशाल मनोहर भाला। टेढ़ी दृष्टि भृकुटि विकराला॥", "Param Vishal Manohar Bhala. Tedhi Drishti Bhrikuti Vikarala."),
                VerseLine("कुण्डल श्रवण चमाचम चमके। हिये माल मुक्तन मणि दमके॥", "Kundal Shravan Chamacham Chamke. Hiye Maal Muktan Mani Damke."),
                VerseLine("कर में गदा त्रिशूल कुठारा। पल बिच करैं अरिहिं संहारा॥", "Kar Mein Gada Trishul Kuthara. Pal Bich Karain Arihin Sanhara."),
                VerseLine("पिंगल, कृष्णो, छाया, नन्दन। यम, कोणस्थ, रौद्र, दुख भञ्जन॥", "Pingal, Krishno, Chhaya, Nandan. Yam, Konastha, Raudra, Dukh Bhanjan."),
                VerseLine("सौरी, मन्द शनी, दश नामा। भानु पुत्र पूजहिं सब कामा॥", "Sauri, Mand Shani, Dash Nama. Bhanu Putra Pujahin Sab Kama."),
                VerseLine("जा पर प्रभु प्रसन्न ह्वै जाहीं। रंकहुँ राव करैं क्षण माहीं॥", "Ja Par Prabhu Prasanna Hvai Jahin. Rankahun Raav Karain Kshan Mahin."),
                VerseLine("पर्वतहू तृण होई निहारत। तृणहू को पर्वत करि डारत॥", "Parvatahu Trin Hoi Niharat. Trinahuu Ko Parvat Kari Darat."),
                VerseLine("राज मिलत बन रामहिं दीन्हयो। कैकेइहुँ की मति हरि लीन्हयो॥", "Raj Milat Ban Ramahin Dinhayo. Kaikeihun Ki Mati Hari Linhayo."),
                VerseLine("बनहूँ में मृग कपट दिखाई। मातु जानकी गई चुराई॥", "Banahun Mein Mrig Kapat Dikhai. Matu Janaki Gai Churai."),
                VerseLine("लखनहिं शक्ति विकल करि डारा। मचिगा दल में हाहाकारा॥", "Lakhanahin Shakti Vikal Kari Dara. Machiga Dal Mein Hahakara."),
                VerseLine("रावण की गति मति बौराई। रामचन्द्र सों बैर बढ़ाई॥", "Ravan Ki Gati Mati Baurai. Ramchandra Son Bair Badhai."),
                VerseLine("दियो कीट करि कंचन लंका। बजि बजरंग बीर की डंका॥", "Diyo Keet Kari Kanchan Lanka. Baji Bajrang Beer Ki Danka."),
                VerseLine("नृप विक्रम पर तुहि पगु धारा। चित्र मयूर निगलि गै हारा॥", "Nrip Vikram Par Tuhi Pagu Dhara. Chitra Mayur Nigali Gai Hara."),
                VerseLine("हार नौलखा लाग्यो चोरी। हाथ पैर डरवायो तोरी॥", "Haar Naulakha Lagyo Chori. Haath Pair Daravayo Tori."),
                VerseLine("नृप हरिश्चन्द्रहुँ पर भई छाया। बिके नीच घर कष्ट उठाया॥", "Nrip Harishchandrahun Par Bhai Chhaya. Bike Neech Ghar Kasht Uthaya."),
                VerseLine("जब शनिदेव दया करि दीन्हा। सकल कष्ट क्षण में हर लीन्हा॥", "Jab Shanidev Daya Kari Dinha. Sakal Kasht Kshan Mein Har Linha."),
                VerseLine("कोणस्थ पिंगलो बभ्रुः कृष्णो रौद्रोऽन्तको यमः।\nसौरिः शनैश्चरो मन्दः पिप्पलादेन संस्तुतः॥\nयह शनि चालीसा पाठ जो, करै शनिवार सुजान।\nरवि सुत कृपा करें सदा, होय सकल कल्याण॥", "Konastha Pingalo Babhruh Krishno Raudro'ntako Yamah.\nSaurih Shanaishcharo Mandah Pippaladena Samstutah.\nYah Shani Chalisa Paath Jo, Karai Shanivar Sujan.\nRavi Sut Kripa Karen Sada, Hoya Sakal Kalyan.", "समापन दोहा / Closing Doha")
            )
        ),
        aarti = SacredText(
            id = "shani_aarti",
            titleHi = "श्री शनिदेव की आरती",
            titleEn = "Jayati Jayati Shani Dev Aarti",
            subtitleHi = "जय जय श्री शनिदेव भक्तन हितकारी",
            subtitleEn = "Complete Saturday Evening Aarti",
            estimatedMinutes = 3,
            benefitsHi = "शनिवार को सरसों के तेल का दीपक जलाकर आरती करने से कर्म बाधाएँ दूर होती हैं।",
            benefitsEn = "Lighting a sesame or mustard oil lamp on Saturdays calms karmic delays and brings steady progress.",
            verses = listOf(
                VerseLine("जय जय श्री शनिदेव भक्तन हितकारी।\nसूरज के पुत्र प्रभु छाया महतारी॥ जय जय श्री शनिदेव॥", "Jai Jai Shri Shanidev Bhaktan Hitakari.\nSooraj Ke Putra Prabhu Chhaya Mahatari. Jai Jai Shri Shanidev.", "स्थायी / Refrain"),
                VerseLine("श्याम अंक वक्र दृष्ट चतुर्भुजा धारी।\nनीलाम्बर धार नाथ गज की असवारी॥ जय जय श्री शनिदेव॥", "Shyam Ank Vakra Drishta Chaturbhuja Dhari.\nNeelambar Dhaar Nath Gaj Ki Asawari. Jai Jai Shri Shanidev."),
                VerseLine("क्रीट मुकुट शीश रजित दिपत है लिलारी।\nमुक्तन की माला गले शोभित बलिहारी॥ जय जय श्री शनिदेव॥", "Kreet Mukut Sheesh Rajit Dipat Hai Lilari.\nMuktan Ki Mala Gale Shobhit Balihari. Jai Jai Shri Shanidev."),
                VerseLine("मोदक मिष्ठान पान चढ़त हैं सुपारी।\nलोहा तिल तेल उड़द महिषी अति प्यारी॥ जय जय श्री शनिदेव॥", "Modak Mishthan Paan Chadhat Hain Supari.\nLoha Til Tel Udad Mahishi Ati Pyari. Jai Jai Shri Shanidev."),
                VerseLine("देव दनुज ऋषि मुनि सुमरिन नर नारी।\nविश्वनाथ धरत ध्यान शरण हैं तुम्हारी॥ जय जय श्री शनिदेव॥", "Dev Danuj Rishi Muni Sumiran Nar Nari.\nVishwanath Dharat Dhyan Sharan Hain Tumhari. Jai Jai Shri Shanidev.")
            )
        ),
        mantras = listOf(
            DailyMantra(
                id = "shani_beej",
                titleHi = "शनि शांति मंत्र",
                titleEn = "Shani Shanti Mantra",
                mantraHi = "ॐ शं शनैश्चराय नमः॥",
                mantraEn = "Om Sham Shanaishcharaya Namaha",
                meaningHi = "मैं कर्मफल दाता, सूर्यपुत्र भगवान शनिदेव को नमन करता हूँ।",
                meaningEn = "I bow to Lord Shani, who teaches patience, integrity, and rewards steady effort.",
                effectsHi = listOf("साढ़ेसाती एवं ढैय्या के प्रतिकूल प्रभाव में शांति", "करियर और व्यवसाय में धैर्य व स्थायित्व", "न्याय, अनुशासन और परिश्रम में सफलता"),
                effectsEn = listOf("Pacifies difficult Saturn planetary transits", "Brings long-term stability in career and business", "Cultivates patience, ethics, and resilience"),
                recommendedCount = 108,
                bestTimeHi = "शनिवार संध्या सूर्यास्त के पश्चात",
                bestTimeEn = "Saturday evening after sunset"
            )
        )
    )

    val all: List<Deity> = listOf(saraswati, rama, shani)
}
