package com.example.data.content

import com.example.data.model.SacredText
import com.example.data.model.VerseLine

enum class RamayanPlanOption(
    val days: Int,
    val titleEn: String,
    val titleHi: String,
    val subtitleEn: String,
    val subtitleHi: String,
    val paceNoteEn: String,
    val paceNoteHi: String
) {
    ONE_DAY(
        days = 1,
        titleEn = "1 Day (Akhand Path)",
        titleHi = "१ दिन (अखंड पाठ)",
        subtitleEn = "24-Hour Continuous Parayan across 8 Prahars",
        subtitleHi = "८ प्रहरों में २४ घंटे का निरंतर अखंड पाठ",
        paceNoteEn = "Ideal for auspicious occasions, housewarming, or Ram Navami with family turns.",
        paceNoteHi = "गृह प्रवेश, राम नवमी या शुभ अवसर पर परिवार सहित निरंतर पाठ हेतु श्रेष्ठ।"
    ),
    NINE_DAYS(
        days = 9,
        titleEn = "9 Days (Navahn Parayan)",
        titleHi = "९ दिन (नवाह्न पारायण)",
        subtitleEn = "Traditional 9-Day Vishram Schedule",
        subtitleHi = "पारंपरिक ९ दिवसीय विश्राम विधि",
        paceNoteEn = "Follows the classic 9-Vishram tradition—ideal during Chaitra or Sharadiya Navratri (~1.5–2 hrs/day).",
        paceNoteHi = "चैत्र व शारदीय नवरात्रि के लिए पारंपरिक ९ विश्राम क्रम (प्रतिदिन लगभग १.५ से २ घंटे)।"
    ),
    THIRTY_DAYS(
        days = 30,
        titleEn = "30 Days (Mas Parayan)",
        titleHi = "३० दिन (मास पारायण)",
        subtitleEn = "Peaceful Daily Monthly Schedule",
        subtitleHi = "दैनिक शांत मासिक पारायण विधि",
        paceNoteEn = "Gentle daily devotion of ~20–25 minutes per day completing all 7 Kands in one month.",
        paceNoteHi = "प्रतिदिन केवल २०–२५ मिनट के सहज पाठ से एक माह में सम्पूर्ण श्रीरामचरितमानस पूर्ण करें।"
    )
}

data class RamayanScheduleUnit(
    val unitKey: String,
    val orderNumber: Int,
    val labelHi: String,
    val labelEn: String,
    val vishramHi: String,
    val vishramEn: String,
    val kandNameHi: String,
    val kandNameEn: String,
    val dohaRange: String,
    val summaryHi: String,
    val summaryEn: String,
    val estimatedMinutes: Int,
    val verses: List<VerseLine>
) {
    fun toSacredText(): SacredText = SacredText(
        id = "ramayan_$unitKey",
        titleHi = "$labelHi • $kandNameHi",
        titleEn = "$labelEn • $kandNameEn",
        subtitleHi = "$vishramHi ($dohaRange)",
        subtitleEn = "$vishramEn ($dohaRange)",
        verses = verses,
        benefitsHi = summaryHi,
        benefitsEn = summaryEn,
        estimatedMinutes = estimatedMinutes
    )
}

object RamayanData {

    private val balKandPart1 = listOf(
        VerseLine(
            "वर्णानामर्थसंघानां रसानां छन्दसामपि।\nमङ्गलानां च कर्त्तारौ वन्दे वाणीविनायकौ॥",
            "Varnanam Arthasanghanam Rasanam Chhandasam Api.\nMangalanam Cha Kartarau Vande Vani Vinayakau.",
            "बालकाण्ड मंगलाचरण / Mangalacharan"
        ),
        VerseLine(
            "भवानीशङ्करौ वन्दे श्रद्धाविश्वासरूपिणौ।\nयाभ्यां विना न पश्यन्ति सिद्धाः स्वान्तःस्थमीश्वरम्॥",
            "Bhavani Shankarau Vande Shraddha Vishwasa Rupinau.\nYabhyam Vina Na Pashyanti Siddhah Swantastham Ishwaram."
        ),
        VerseLine(
            "बंदउँ गुरु पद पदुम परागा। सुरुचि सुबास सरस अनुरागा॥\nअमिअ मूरिमय चूरन चारू। समन सकल भव रुज परिवारू॥",
            "Bandau Guru Pad Padum Paraga. Suruchi Subas Saras Anuraga.\nAmia Moorimaya Chooran Charu. Saman Sakal Bhav Ruj Parivaru.",
            "गुरु वंदना / Guru Vandana"
        ),
        VerseLine(
            "मंगल भवन अमंगल हारी। द्रवहु सो दसरथ अजिर बिहारी॥",
            "Mangal Bhavan Amangal Hari. Dravahu So Dasarath Ajir Bihari."
        ),
        VerseLine(
            "भए प्रगट कृपाला दीनदयाला कौसल्या हितकारी।\nहरषित महतारी मुनि मन हारी अद्भुत रूप बिचारी॥",
            "Bhaye Pragat Kripala Deendayala Kausalya Hitakari.\nHarashit Mahatari Muni Man Hari Adbhut Roop Bichari.",
            "श्रीराम जन्मोत्सव / Birth of Shri Rama"
        )
    )

    private val balKandPart2 = listOf(
        VerseLine(
            "प्रातकाल उठि कै रघुनाथा। मातु पिता गुरु नावहिं माथा॥\nआयसु मागि करहिं पुर काजा। देखि चरित हरषइ मन राजा॥",
            "Pratakal Uthi Kai Raghunatha. Matu Pita Guru Navahin Matha.\nAayasu Magi Karahin Pur Kaja. Dekhi Charit Harashai Man Raja.",
            "बाल लीला एवं संस्कार / Ideal Youth"
        ),
        VerseLine(
            "जय रघुनंदन जय सियरामा। मुनि विश्वामित्र संग शुभ धामा॥\nताड़का मारीच सुबाहु संहारे। यज्ञ सफल करि मुनि उबारे॥",
            "Jai Raghunandan Jai Siyarama. Accompanied Sage Vishwamitra to protect the sacred Yajna."
        ),
        VerseLine(
            "लेत चढ़ावत खैंचत गाढ़ें। काहुँ न लखा देख सबु ठाढ़ें॥\nतेहि छन राम मध्य धनु तोरा। भरे भुवन धुनि घोर कठोरा॥",
            "Let Chadhavat Khainchat Gadhen. Kahun Na Lakha Dekh Sabu Thadhen.\nTehi Chhan Ram Madhya Dhanu Tora. Bhare Bhuvan Dhuni Ghor Kathora.",
            "धनुष भंग व सीता स्वयंवर / Breaking Shiva's Bow"
        ),
        VerseLine(
            "सियाराम मय सब जग जानी। करउँ प्रनाम जोरि जुग पानी॥",
            "Siyaram Maya Sab Jag Jani. Karau Pranam Jori Jug Pani."
        )
    )

    private val ayodhyaKandPart1 = listOf(
        VerseLine(
            "यस्याङ्के च विभाति भूधरसुता देवापगा मस्तके,\nभाले बालविधुर्गले च गरलं यस्योरसि व्यालराट्॥",
            "Yasyanke Cha Vibhati Bhudharasuta Devapaga Mastake,\nBhale Balavidhur Gale Cha Garalam Yasyorasi Vyalarat.",
            "अयोध्याकाण्ड मंगलाचरण / Invocation"
        ),
        VerseLine(
            "रघुकुल रीति सदा चलि आई। प्रान जाइ पर बचन न जाई॥",
            "Raghukul Reeti Sada Chali Aai. Pran Jai Par Bachan Na Jai.",
            "सत्य वचन / Vow of Truth"
        ),
        VerseLine(
            "सुनु जननी सोइ सुतु बड़भागी। जो पितु मातु बचन अनुरागी॥\nतनय मातु पितु तोषनिहारा। दुर्लभ जननि सकल संसारा॥",
            "Sunu Janani Soi Sutu Badbhagi. Jo Pitu Matu Bachan Anuragi.\nTanaya Matu Pitu Toshnihara. Durlabh Janani Sakal Sansara."
        ),
        VerseLine(
            "राम सिया लखन वन को चले। केवट चरण पखारि भले॥\nगंगा पार उतरि प्रयाग आए। भारद्वाज मुनि आशीष पाए॥",
            "Rama, Sita, and Lakshmana depart for the forest; Kewat washes Lord Rama's feet with boundless love."
        )
    )

    private val ayodhyaKandPart2 = listOf(
        VerseLine(
            "चित्रकूट महिमा अमित कही न जाइ बखानि।\nराम सिया लखन जहाँ बसे प्रेम सुख खानि॥",
            "Chitrakoot Mahima Amit Kahi Na Jai Bakhani.\nRam Siya Lakhan Jahan Base Prem Sukh Khani.",
            "चित्रकूट वास / Chitrakoot Abode"
        ),
        VerseLine(
            "भरत सरिस को राम सनेही। जगु जप राम रामु जप जेही॥",
            "Bharat Saris Ko Ram Sanehi. Jagu Jap Ram Ramu Jap Jehi.",
            "भरत मिलाप / Bharat Milap"
        ),
        VerseLine(
            "नित पूजत प्रभु पाँवरी प्रीति न हृदय समाति।\nमागि मागि आयसु करत राज काज बहु भाँति॥",
            "Nit Pujat Prabhu Panvari Preeti Na Hriday Samati.\nMagi Magi Aayasu Karat Raj Kaj Bahu Bhanti.",
            "पादुका पूजन / Worship of Sacred Padukas"
        )
    )

    private val aranyaKandVerses = listOf(
        VerseLine(
            "मूलं धर्मतरोर्विवेकजलधेः पूर्णेन्दुमानन्ददं,\nवैराग्याम्बुजभास्करं ह्यघघनध्वान्तापहं तापहम्॥",
            "Moolam Dharmataror Vivekajaladheh Purnendum Anandadam.\nSaluting Lord Rama, root of the tree of Dharma and sun of renunciation.",
            "अरण्यकाण्ड मंगलाचरण / Invocation"
        ),
        VerseLine(
            "अत्रि मुनि अनसूया संग भेंट भए। पंचवटी पावन आश्रम रचे॥",
            "Meeting Sage Atri and Mata Anasuya, Shri Rama establishes His peaceful hermitage at Panchavati."
        ),
        VerseLine(
            "नवधा भगति कहउँ तोहि पाहीं। सावधान सुनु धरु मन माहीं॥\nप्रथम भगति संतन कर संगा। दूसरि रति मम कथा प्रसंगा॥",
            "Navadha Bhagati Kahau Tohi Pahin. Savadhan Sunu Dharu Man Mahin.\nPratham Bhagati Santan Kar Sanga. Doosari Rati Mam Katha Prasanga.",
            "शबरी नवधा भक्ति / Ninefold Devotion to Shabari"
        ),
        VerseLine(
            "गुर पद पंकज सेवा तीसरि भगति अमान।\nचौथि भगति मम गुन गन करइ कपट तजि गान॥",
            "Gur Pad Pankaj Seva Teesari Bhagati Amaan.\nChauthi Bhagati Mam Gun Gan Karai Kapat Taji Gaan."
        )
    )

    private val kishkindhaKandVerses = listOf(
        VerseLine(
            "कुन्देन्दीवरसुन्दरावतिबलौ विज्ञानधामावुभौ,\nशोभाढ्यौ वरधन्विनौ श्रुतिनुतौ गोविप्रवृन्दप्रियौ॥",
            "Kundendivara Sundarau Atibalau Vigyanadhamau Ubhau.\nPraise to Shri Rama and Lakshmana arriving near Rishyamukha mountain.",
            "किष्किन्धाकाण्ड मंगलाचरण / Invocation"
        ),
        VerseLine(
            "जे न मित्र दुख होहिं दुखारी। तिन्हहि बिलोकत पातक भारी॥\nनिज दुख गिरि सम रज करि जाना। मित्रक दुख रज मेरु समाना॥",
            "Je Na Mitra Dukh Hohin Dukhari. Tinhahi Bilokat Patak Bhari.\nNij Dukh Giri Sam Raj Kari Jana. Mitrak Dukh Raj Meru Samana.",
            "सच्ची मित्रता का धर्म / True Friendship"
        ),
        VerseLine(
            "कहइ रीछपति सुनु हनुमाना। का चुप साधि रहेहु बलवाना॥\nपवन तनय बल पवन समाना। बुधि बिबेक बिग्यान निधाना॥",
            "Kahai Reechhapati Sunu Hanumana. Ka Chup Sadhi Rahehu Balavana.\nPavan Tanaya Bal Pavan Samana. Budhi Bibek Bigyan Nidhana.",
            "हनुमान बल स्मरण / Awakening Hanuman's Power"
        )
    )

    private val sundarKandPreviewVerses = listOf(
        VerseLine(
            "जामवंत के बचन सुहाए। सुनि हनुमंत हृदय अति भाए॥\nतब लगि मोहि परिखेहु तुम्ह भाई। सहि दुख कंद मूल फल खाई॥",
            "Jamavant Ke Bachan Suhae. Suni Hanumant Hriday Ati Bhae.\nTab Lagi Mohi Parikhehu Tumh Bhai. Sahi Dukh Kand Mool Phal Khai.",
            "सुन्दरकाण्ड आरंभ / Beginning of Sundarkand"
        ),
        VerseLine(
            "प्रबिसि नगर कीजे सब काजा। हृदयँ राखि कोसलपुर राजा॥\nगरल सुधा रिपु करहिं मिताई। गोपद सिंधु अनल सितलाई॥",
            "Prabisi Nagar Kije Sab Kaja. Hridayan Rakhi Kosalpur Raja.\nGaral Sudha Ripu Karahin Mitai. Gopad Sindhu Anal Sitalai."
        ),
        VerseLine(
            "तब हनुमंत कहा सुनु भ्राता। देखी चहउँ जानकी माता॥\nजुगुति बिभीषन सकल सुनाई। चलेउ पवनसुत बिदा कराई॥",
            "Tab Hanumant Kaha Sunu Bhrata. Dekhi Chahau Janaki Mata.\nJuguti Bibhishan Sakal Sunai. Chaleu Pavansut Bida Karai."
        ),
        VerseLine(
            "सकल सुमंगल दायक रघुनायक गुन गान।\nसादर सुनहिं ते तरहिं भव सिंधु बिना जलजान॥",
            "Sakal Sumangal Dayak Raghunayak Gun Gaan.\nSaadar Sunahin Te Tarahin Bhav Sindhu Bina Jalajaan.",
            "सुन्दरकाण्ड फलश्रुति / Closing Blessing"
        )
    )

    private val lankaKandVerses = listOf(
        VerseLine(
            "रामं कामारिसेव्यं भवभयहरणं कालमत्तेभसिंहं,\nयोगीन्द्रं ज्ञानगम्यं गुणनिधिमजितं निर्गुणं निर्विकारम्॥",
            "Ramam Kamarisevyam Bhavabhayaharanam Kalamattebhasimham.\nSaluting victorious Lord Rama worshipped by Lord Shiva.",
            "लंकाकाण्ड मंगलाचरण / Invocation"
        ),
        VerseLine(
            "सौरज धीरज तेहि रथ चाका। सत्य सील दृढ़ ध्वजा पताका॥\nबल बिबेक दम परहित घोरे। छमा कृपा समता रजु जोरे॥",
            "Sauraj Dheeraj Tehi Rath Chaka. Satya Seel Dridh Dhwaja Pataka.\nBal Bibek Dam Parahit Ghore. Chhama Kripa Samata Raju Jore.",
            "धर्म रथ उपदेश / Chariot of Dharma"
        ),
        VerseLine(
            "ईस भजनु सारथी सुजाना। बिरति चर्म संतोष कृपाना॥\nदान परसु बुधि सक्ति प्रचंडा। बर बिग्यान कठिन कोदंडा॥",
            "Ees Bhajanu Sarathi Sujana. Birati Charma Santosh Kripana.\nDaan Parasu Budhi Sakti Prachanda. Bar Bigyan Kathin Kodanda."
        ),
        VerseLine(
            "असत्य पर सत्य की जय भई। प्रभु रघुवीर लंका विजय लई॥\nविभीषण को तिलक करि दीन। पुष्पक चढ़ि अवध गमन कीन॥",
            "Truth triumphs over falsehood; Lord Rama crowns Vibhishan and returns joyously toward Ayodhya."
        )
    )

    private val uttarKandVerses = listOf(
        VerseLine(
            "केकीकण्ठाभनीलं सुरवरविलसद्विप्रपादाब्जचिह्नं,\nशोभाढ्यं पीतवस्त्रं सरसिजनयनं सर्वदा सुप्रसन्नम्॥",
            "Kekikanthabhanilam Suravaravilasat Viprapadabjachihnam.\nSaluting serene, ever-gracious Lord Rama upon His coronation.",
            "उत्तरकाण्ड मंगलाचरण / Coronation Invocation"
        ),
        VerseLine(
            "दैहिक दैविक भौतिक तापा। राम राज नहिं काहुहि ब्यापा॥\nसब नर करहिं परस्पर प्रीती। चलहिं स्वधर्म निरत श्रुति नीती॥",
            "Daihik Daivik Bhautik Tapa. Ram Raj Nahin Kahuhi Byapa.\nSab Nar Karahin Paraspar Preeti. Chalahin Swadharma Nirat Shruti Neeti.",
            "राम राज्य वर्णन / Ideal Ram Rajya"
        ),
        VerseLine(
            "परहित सरिस धर्म नहिं भाई। पर पीड़ा सम नहिं अधमाई॥",
            "Parahit Saris Dharma Nahin Bhai. Par Peeda Sam Nahin Adhamai.",
            "मानस का परम संदेश / Supreme Ethic"
        ),
        VerseLine(
            "पुण्यं पापहरं सदा शिवकरं विज्ञानभक्तिप्रदं,\nमायामोहमलापहं सुविमलं प्रेमाम्बुपूरं शुभम्॥\nश्रीमद्रामचरित्रमानसमिदं भक्त्यावगाहन्ति ये,\nते संसारपतङ्गघोरकिरणैर्दह्यन्ति नो मानवाः॥",
            "Punyam Papaharam Sada Shivakaram Vigyanabhaktipradam.\nThose who bathe with devotion in Shri Ramcharitmanas attain pure wisdom, peace, and liberation.",
            "विश्राम एवं आरती / Grand Conclusion"
        )
    )

    fun getSchedule(plan: RamayanPlanOption): List<RamayanScheduleUnit> {
        return when (plan) {
            RamayanPlanOption.ONE_DAY -> oneDayAkhandSchedule
            RamayanPlanOption.NINE_DAYS -> nineDayNavahnSchedule
            RamayanPlanOption.THIRTY_DAYS -> thirtyDayMasSchedule
        }
    }

    private val oneDayAkhandSchedule: List<RamayanScheduleUnit> = listOf(
        RamayanScheduleUnit(
            unitKey = "1_1", orderNumber = 1,
            labelHi = "प्रहर १ (प्रातः 06:00 – 09:00)", labelEn = "Prahar 1 (06:00 – 09:00 AM)",
            vishramHi = "संकल्प, मंगलाचरण एवं बालकाण्ड पूर्वार्द्ध", vishramEn = "Sankalp, Invocation & Bal Kand Part 1",
            kandNameHi = "बालकाण्ड (पूर्वार्द्ध)", kandNameEn = "Bal Kand (Part 1)",
            dohaRange = "दोहा 1 – 180",
            summaryHi = "गणेश-गुरु वंदना, शिव-पार्वती संवाद एवं श्रीराम प्राकट्य।",
            summaryEn = "Invocation of Ganesh & Guru, Shiva-Parvati dialogue, and the sacred birth of Shri Rama.",
            estimatedMinutes = 180, verses = balKandPart1
        ),
        RamayanScheduleUnit(
            unitKey = "1_2", orderNumber = 2,
            labelHi = "प्रहर २ (प्रातः 09:00 – 12:00)", labelEn = "Prahar 2 (09:00 AM – 12:00 PM)",
            vishramHi = "बालकाण्ड उत्तरार्द्ध (सीता स्वयंवर)", vishramEn = "Bal Kand Part 2 (Sita Swayamvar)",
            kandNameHi = "बालकाण्ड (उत्तरार्द्ध)", kandNameEn = "Bal Kand (Part 2)",
            dohaRange = "दोहा 181 – 361",
            summaryHi = "विश्वामित्र यज्ञ रक्षा, अहिल्या उद्धार, धनुष भंग एवं सीताराम विवाह उत्सव।",
            summaryEn = "Sage Vishwamitra's Yajna, breaking Shiva's bow, and the divine wedding of Sita and Rama.",
            estimatedMinutes = 180, verses = balKandPart2
        ),
        RamayanScheduleUnit(
            unitKey = "1_3", orderNumber = 3,
            labelHi = "प्रहर ३ (दोपहर 12:00 – 03:00)", labelEn = "Prahar 3 (12:00 – 03:00 PM)",
            vishramHi = "अयोध्याकाण्ड पूर्वार्द्ध (वन गमन)", vishramEn = "Ayodhya Kand Part 1 (Forest Departure)",
            kandNameHi = "अयोध्याकाण्ड (पूर्वार्द्ध)", kandNameEn = "Ayodhya Kand (Part 1)",
            dohaRange = "दोहा 1 – 165",
            summaryHi = "राज्याभिषेक प्रसंग, पितृ आज्ञा पालन, वन गमन एवं केवट भक्ति।",
            summaryEn = "Upholding truth, departure to the forest, and Kewat's pure devotion at the Ganga.",
            estimatedMinutes = 180, verses = ayodhyaKandPart1
        ),
        RamayanScheduleUnit(
            unitKey = "1_4", orderNumber = 4,
            labelHi = "प्रहर ४ (दोपहर 03:00 – 06:00)", labelEn = "Prahar 4 (03:00 – 06:00 PM)",
            vishramHi = "अयोध्याकाण्ड उत्तरार्द्ध (भरत मिलाप)", vishramEn = "Ayodhya Kand Part 2 (Bharat Milap)",
            kandNameHi = "अयोध्याकाण्ड (उत्तरार्द्ध)", kandNameEn = "Ayodhya Kand (Part 2)",
            dohaRange = "दोहा 166 – 326",
            summaryHi = "चित्रकूट निवास, भरत मिलाप एवं श्रीराम चरण पादुका पूजन।",
            summaryEn = "Chitrakoot stay, emotional reunion with Bharat, and worship of Shri Rama's Padukas.",
            estimatedMinutes = 180, verses = ayodhyaKandPart2
        ),
        RamayanScheduleUnit(
            unitKey = "1_5", orderNumber = 5,
            labelHi = "प्रहर ५ (संध्या 06:00 – 09:00)", labelEn = "Prahar 5 (06:00 – 09:00 PM)",
            vishramHi = "अरण्यकाण्ड एवं किष्किन्धाकाण्ड", vishramEn = "Aranya Kand & Kishkindha Kand",
            kandNameHi = "अरण्य व किष्किन्धाकाण्ड", kandNameEn = "Aranya & Kishkindha Kand",
            dohaRange = "अरण्य 1–46, किष्किन्धा 1–30",
            summaryHi = "पंचवटी प्रसंग, शबरी नवधा भक्ति, हनुमान मिलन एवं सुग्रीव मैत्री।",
            summaryEn = "Panchavati, ninefold devotion taught to Shabari, meeting Hanuman and Sugriva.",
            estimatedMinutes = 180, verses = aranyaKandVerses + kishkindhaKandVerses
        ),
        RamayanScheduleUnit(
            unitKey = "1_6", orderNumber = 6,
            labelHi = "प्रहर ६ (रात्रि 09:00 – 12:00)", labelEn = "Prahar 6 (09:00 PM – 12:00 AM)",
            vishramHi = "सम्पूर्ण श्री सुन्दरकाण्ड", vishramEn = "Complete Shri Sundarkand",
            kandNameHi = "सुन्दरकाण्ड", kandNameEn = "Sundar Kand",
            dohaRange = "दोहा 1 – 60",
            summaryHi = "हनुमान लंका प्रयाण, माता सीता दर्शन, लंका दहन एवं सेतु बंधन संकल्प।",
            summaryEn = "Hanuman's leap to Lanka, meeting Mata Sita, Lanka Dahan, and Vibhishan's refuge.",
            estimatedMinutes = 150, verses = sundarKandPreviewVerses
        ),
        RamayanScheduleUnit(
            unitKey = "1_7", orderNumber = 7,
            labelHi = "प्रहर ७ (रात्रि 12:00 – 03:00)", labelEn = "Prahar 7 (12:00 – 03:00 AM)",
            vishramHi = "सम्पूर्ण लंकाकाण्ड (धर्म विजय)", vishramEn = "Complete Lanka Kand (Victory of Dharma)",
            kandNameHi = "लंकाकाण्ड", kandNameEn = "Lanka Kand",
            dohaRange = "दोहा 1 – 121",
            summaryHi = "सेतु निर्माण, धर्म रथ उपदेश, रावण वध एवं विभीषण राज्याभिषेक।",
            summaryEn = "Building the bridge, Discourse on the Chariot of Dharma, and triumph of righteousness.",
            estimatedMinutes = 180, verses = lankaKandVerses
        ),
        RamayanScheduleUnit(
            unitKey = "1_8", orderNumber = 8,
            labelHi = "प्रहर ८ (ब्रह्म मुहूर्त 03:00 – 06:00)", labelEn = "Prahar 8 (03:00 – 06:00 AM)",
            vishramHi = "उत्तरकाण्ड, राम राज्याभिषेक, हवन एवं महाआरती", vishramEn = "Uttar Kand, Coronation, Havan & Maha Aarti",
            kandNameHi = "उत्तरकाण्ड (समापन)", kandNameEn = "Uttar Kand (Finale)",
            dohaRange = "दोहा 1 – 130",
            summaryHi = "अयोध्या वापसी, श्रीराम राज्याभिषेक, राम राज्य, कागभुशुण्डि संवाद एवं महाआरती।",
            summaryEn = "Return to Ayodhya, Shri Rama's coronation, Ram Rajya, and closing Aarti & Prasad.",
            estimatedMinutes = 180, verses = uttarKandVerses
        )
    )

    private val nineDayNavahnSchedule: List<RamayanScheduleUnit> = listOf(
        RamayanScheduleUnit(
            unitKey = "9_1", orderNumber = 1,
            labelHi = "दिन १ (प्रथम विश्राम)", labelEn = "Day 1 (Vishram 1)",
            vishramHi = "बालकाण्ड आरंभ से शिव विवाह एवं नारद मोह", vishramEn = "Bal Kand Opening to Shiva Vivah",
            kandNameHi = "बालकाण्ड (भाग १)", kandNameEn = "Bal Kand (Part 1)",
            dohaRange = "दोहा 1 – 160",
            summaryHi = "मंगलाचरण, गुरु वंदना, राम नाम महिमा तथा शिव-पार्वती विवाह कथा।",
            summaryEn = "Invocation, glory of Rama's name, and the sacred union of Shiva and Parvati.",
            estimatedMinutes = 95, verses = balKandPart1
        ),
        RamayanScheduleUnit(
            unitKey = "9_2", orderNumber = 2,
            labelHi = "दिन २ (द्वितीय विश्राम)", labelEn = "Day 2 (Vishram 2)",
            vishramHi = "श्रीराम जन्म से सीताराम विवाह संपन्न", vishramEn = "Birth of Shri Rama to Sita-Rama Vivah",
            kandNameHi = "बालकाण्ड (भाग २)", kandNameEn = "Bal Kand (Part 2)",
            dohaRange = "दोहा 161 – 361",
            summaryHi = "अयोध्या में श्रीराम अवतार, धनुष यज्ञ और भव्य जनकपुर विवाहोत्सव।",
            summaryEn = "Manifestation of Shri Rama, breaking Shiva's bow, and the joyful wedding at Janakpur.",
            estimatedMinutes = 105, verses = balKandPart2
        ),
        RamayanScheduleUnit(
            unitKey = "9_3", orderNumber = 3,
            labelHi = "दिन ३ (तृतीय विश्राम)", labelEn = "Day 3 (Vishram 3)",
            vishramHi = "अयोध्याकाण्ड आरंभ से वन गमन एवं केवट प्रेम", vishramEn = "Ayodhya Kand to Forest Departure",
            kandNameHi = "अयोध्याकाण्ड (भाग १)", kandNameEn = "Ayodhya Kand (Part 1)",
            dohaRange = "दोहा 1 – 160",
            summaryHi = "सत्य धर्म का आदर्श, कैकेयी वरदान, वन प्रस्थान और केवट प्रसंग।",
            summaryEn = "Unwavering truth, journey to the forest, and Kewat's loving devotion.",
            estimatedMinutes = 100, verses = ayodhyaKandPart1
        ),
        RamayanScheduleUnit(
            unitKey = "9_4", orderNumber = 4,
            labelHi = "दिन ४ (चतुर्थ विश्राम)", labelEn = "Day 4 (Vishram 4)",
            vishramHi = "भरत मिलाप एवं चित्रकूट पादुका पूजन", vishramEn = "Bharat Milap & Chitrakoot Paduka",
            kandNameHi = "अयोध्याकाण्ड (भाग २)", kandNameEn = "Ayodhya Kand (Part 2)",
            dohaRange = "दोहा 161 – 326",
            summaryHi = "भरत जी का आदर्श भ्रातृप्रेम, चित्रकूट सभा एवं पादुका स्थापना।",
            summaryEn = "Bharat's selfless brotherhood, Chitrakoot assembly, and enshrining the Padukas.",
            estimatedMinutes = 100, verses = ayodhyaKandPart2
        ),
        RamayanScheduleUnit(
            unitKey = "9_5", orderNumber = 5,
            labelHi = "दिन ५ (पंचम विश्राम)", labelEn = "Day 5 (Vishram 5)",
            vishramHi = "सम्पूर्ण अरण्यकाण्ड (शबरी नवधा भक्ति)", vishramEn = "Complete Aranya Kand (Shabari Bhakti)",
            kandNameHi = "अरण्यकाण्ड", kandNameEn = "Aranya Kand",
            dohaRange = "दोहा 1 – 46",
            summaryHi = "ऋषि मुनि दर्शन, जटायु बलिदान तथा माता शबरी को नवधा भक्ति उपदेश।",
            summaryEn = "Hermitages of sages, Jatayu's valor, and the timeless Ninefold Bhakti discourse.",
            estimatedMinutes = 75, verses = aranyaKandVerses
        ),
        RamayanScheduleUnit(
            unitKey = "9_6", orderNumber = 6,
            labelHi = "दिन ६ (षष्ठ विश्राम)", labelEn = "Day 6 (Vishram 6)",
            vishramHi = "किष्किन्धाकाण्ड एवं सम्पूर्ण सुन्दरकाण्ड", vishramEn = "Kishkindha Kand & Complete Sundarkand",
            kandNameHi = "किष्किन्धा व सुन्दरकाण्ड", kandNameEn = "Kishkindha & Sundar Kand",
            dohaRange = "किष्किन्धा 1–30, सुन्दरकाण्ड 1–60",
            summaryHi = "हनुमान-सुग्रीव मिलन, समुद्र लाँघना, सीता माता दर्शन एवं लंका दहन।",
            summaryEn = "Meeting Hanuman, ocean leap, Ashok Vatika reunion, and Lanka Dahan.",
            estimatedMinutes = 110, verses = kishkindhaKandVerses + sundarKandPreviewVerses
        ),
        RamayanScheduleUnit(
            unitKey = "9_7", orderNumber = 7,
            labelHi = "दिन ७ (सप्तम विश्राम)", labelEn = "Day 7 (Vishram 7)",
            vishramHi = "लंकाकाण्ड पूर्वार्द्ध (सेतु बंधन व अंगद संवाद)", vishramEn = "Lanka Kand Part 1 (Setu & Angad)",
            kandNameHi = "लंकाकाण्ड (भाग १)", kandNameEn = "Lanka Kand (Part 1)",
            dohaRange = "दोहा 1 – 65",
            summaryHi = "रामेश्वरम शिवलिंग स्थापना, सेतु निर्माण एवं लक्ष्मण शक्ति प्रसंग।",
            summaryEn = "Rameshwaram worship, bridge construction, and Hanuman bringing Sanjeevani.",
            estimatedMinutes = 90, verses = lankaKandVerses.take(2)
        ),
        RamayanScheduleUnit(
            unitKey = "9_8", orderNumber = 8,
            labelHi = "दिन ८ (अष्टम विश्राम)", labelEn = "Day 8 (Vishram 8)",
            vishramHi = "लंकाकाण्ड उत्तरार्द्ध (धर्म रथ व रावण वध)", vishramEn = "Lanka Kand Part 2 (Victory of Dharma)",
            kandNameHi = "लंकाकाण्ड (भाग २)", kandNameEn = "Lanka Kand (Part 2)",
            dohaRange = "दोहा 66 – 121",
            summaryHi = "धर्म रथ का दिव्य ज्ञान, सत्य की विजय एवं पुष्पक विमान से अवध प्रस्थान।",
            summaryEn = "Chariot of Dharma discourse, triumph over ego, and return flight to Ayodhya.",
            estimatedMinutes = 90, verses = lankaKandVerses
        ),
        RamayanScheduleUnit(
            unitKey = "9_9", orderNumber = 9,
            labelHi = "दिन ९ (नवम विश्राम • पूर्णाहुति)", labelEn = "Day 9 (Grand Finale)",
            vishramHi = "सम्पूर्ण उत्तरकाण्ड, राम राज्याभिषेक एवं आरती", vishramEn = "Complete Uttar Kand, Coronation & Aarti",
            kandNameHi = "उत्तरकाण्ड", kandNameEn = "Uttar Kand",
            dohaRange = "दोहा 1 – 130",
            summaryHi = "श्रीराम राज्याभिषेक, राम राज्य, परहित धर्म उपदेश तथा हवन-आरती।",
            summaryEn = "Shri Rama's coronation, golden era of Ram Rajya, and celebratory concluding Aarti.",
            estimatedMinutes = 100, verses = uttarKandVerses
        )
    )

    private val thirtyDayMasSchedule: List<RamayanScheduleUnit> = (1..30).map { day ->
        val (kandHi, kandEn, vishramHi, vishramEn, doha, verses) = when (day) {
            in 1..5 -> Sextuple(
                "बालकाण्ड", "Bal Kand",
                "मंगलाचरण, गुरु वंदना व शिव चरित (भाग $day/5)", "Invocation, Guru Praise & Shiva Katha ($day/5)",
                "दोहा ${(day - 1) * 36 + 1} – ${day * 36}", balKandPart1
            )
            in 6..10 -> Sextuple(
                "बालकाण्ड", "Bal Kand",
                "श्रीराम जन्म, बाल लीला व सीता स्वयंवर (भाग ${day - 5}/5)", "Shri Rama's Birth & Sita Swayamvar (${day - 5}/5)",
                "दोहा ${180 + (day - 6) * 36 + 1} – ${180 + (day - 5) * 36}", balKandPart2
            )
            in 11..14 -> Sextuple(
                "अयोध्याकाण्ड", "Ayodhya Kand",
                "अयोध्या प्रसंग, वन गमन व केवट भक्ति (भाग ${day - 10}/4)", "Forest Departure & Kewat's Devotion (${day - 10}/4)",
                "दोहा ${(day - 11) * 40 + 1} – ${(day - 10) * 40}", ayodhyaKandPart1
            )
            in 15..18 -> Sextuple(
                "अयोध्याकाण्ड", "Ayodhya Kand",
                "चित्रकूट, भरत मिलाप व पादुका पूजन (भाग ${day - 14}/4)", "Chitrakoot & Bharat Milap (${day - 14}/4)",
                "दोहा ${160 + (day - 15) * 41 + 1} – ${160 + (day - 14) * 41}", ayodhyaKandPart2
            )
            in 19..20 -> Sextuple(
                "अरण्यकाण्ड", "Aranya Kand",
                "पंचवटी, जटायु व शबरी नवधा भक्ति (भाग ${day - 18}/2)", "Panchavati & Shabari's Ninefold Bhakti (${day - 18}/2)",
                "दोहा ${(day - 19) * 23 + 1} – ${(day - 18) * 23}", aranyaKandVerses
            )
            21 -> Sextuple(
                "किष्किन्धाकाण्ड", "Kishkindha Kand",
                "हनुमान मिलन, सुग्रीव मैत्री व बल स्मरण", "Meeting Hanuman, Sugriva & Awakening Strength",
                "दोहा 1 – 30", kishkindhaKandVerses
            )
            in 22..23 -> Sextuple(
                "सुन्दरकाण्ड", "Sundar Kand",
                "लंका प्रयाण, सीता दर्शन व लंका दहन (भाग ${day - 21}/2)", "Leap to Lanka, Sita Darshan & Victory (${day - 21}/2)",
                "दोहा ${(day - 22) * 30 + 1} – ${(day - 21) * 30}", sundarKandPreviewVerses
            )
            in 24..27 -> Sextuple(
                "लंकाकाण्ड", "Lanka Kand",
                "सेतु बंधन, धर्म रथ व धर्म विजय (भाग ${day - 23}/4)", "Setu Bandhan, Chariot of Dharma & Triumph (${day - 23}/4)",
                "दोहा ${(day - 24) * 30 + 1} – ${(day - 23) * 30}", lankaKandVerses
            )
            else -> Sextuple(
                "उत्तरकाण्ड", "Uttar Kand",
                "राम राज्याभिषेक, राम राज्य व महाआरती (भाग ${day - 27}/3)", "Coronation, Ram Rajya & Final Blessing (${day - 27}/3)",
                "दोहा ${(day - 28) * 43 + 1} – ${minOf(130, (day - 27) * 43)}", uttarKandVerses
            )
        }
        RamayanScheduleUnit(
            unitKey = "30_$day",
            orderNumber = day,
            labelHi = "दिन $day / 30",
            labelEn = "Day $day of 30",
            vishramHi = vishramHi,
            vishramEn = vishramEn,
            kandNameHi = kandHi,
            kandNameEn = kandEn,
            dohaRange = doha,
            summaryHi = "मास पारायण दिवस $day — $vishramHi ($kandHi)।",
            summaryEn = "Mas Parayan Day $day — $vishramEn ($kandEn).",
            estimatedMinutes = 25,
            verses = verses
        )
    }

    private data class Sextuple<A, B, C, D, E, F>(
        val first: A, val second: B, val third: C, val fourth: D, val fifth: E, val sixth: F
    )
}
