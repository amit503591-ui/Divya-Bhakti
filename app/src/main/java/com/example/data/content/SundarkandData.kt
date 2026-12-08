package com.example.data.content

import com.example.data.model.SacredText
import com.example.data.model.VerseLine

data class PujaGuideStep(
    val stepNumber: Int,
    val titleHi: String,
    val titleEn: String,
    val detailHi: String,
    val detailEn: String
)

data class ReadingRuleItem(
    val titleHi: String,
    val titleEn: String,
    val detailHi: String,
    val detailEn: String
)

object SundarkandData {

    val pujaSamagriHi: List<String> = listOf(
        "लाल वस्त्र एवं स्वच्छ चौकी (आसन हेतु लाल या कुश आसन)",
        "प्रभु श्री राम दरबार एवं श्री हनुमान जी की प्रतिमा या चित्र",
        "शुद्ध देसी घी या चमेली के तेल का अखंड दीपक",
        "सिंदूर, रोली, अक्षत (साबुत चावल) एवं पवित्र गंगाजल से भरा कलश",
        "लाल पुष्प (गुड़हल या गुलाब) और तुलसी दल",
        "भोग हेतु बूंदी/बेसन के लड्डू, गुड़-चना या मौसमी फल",
        "धूप, अगरबत्ती एवं आरती हेतु कपूर"
    )

    val pujaSamagriEn: List<String> = listOf(
        "Clean red altar cloth & wooden chowki (plus red or Kusha sitting mat)",
        "Picture or idol of Shri Ram Darbar and Lord Hanuman",
        "Desi Ghee or Jasmine (Chameli) oil lamp kept lit throughout the Path",
        "Sindoor, Roli, Akshat (unbroken rice), and a Kalash filled with clean water",
        "Fresh red flowers (hibiscus/rose) and sacred Tulsi leaves",
        "Naivedya / Bhog: Boondi or Besan Laddu, roasted chana-jaggery, or seasonal fruit",
        "Incense sticks (Dhoop/Agarbatti) and camphor (Kapur) for closing Aarti"
    )

    val pujaSteps: List<PujaGuideStep> = listOf(
        PujaGuideStep(
            1,
            "स्नान एवं पवित्र स्थान की शुद्धि",
            "Purification & Sacred Space Setup",
            "प्रातः या संध्या स्नान कर स्वच्छ वस्त्र (लाल या पीले उत्तम) धारण करें। पूजा स्थान पर गंगाजल छिड़ककर चौकी पर लाल वस्त्र बिछाएँ।",
            "Bathe and wear clean clothes (red, saffron, or yellow preferred). Sprinkle pure water on the altar and spread a fresh red cloth on the wooden seat."
        ),
        PujaGuideStep(
            2,
            "प्रतिमा स्थापना एवं कलश",
            "Deity Placement & Kalash",
            "चौकी पर श्री राम दरबार एवं श्री हनुमान जी को स्थापित करें। दाहिनी ओर जल से भरा कलश तथा अखंड दीपक रखें।",
            "Place Shri Ram Darbar and Lord Hanuman on the altar. Keep a water Kalash and your oil/ghee Diya to the right."
        ),
        PujaGuideStep(
            3,
            "संकल्प लेना",
            "Taking Sacred Sankalp",
            "दाहिने हाथ में जल, पुष्प और अक्षत लेकर अपना नाम, गोत्र व मनोकामना बोलते हुए श्री सुन्दरकाण्ड पाठ का संकल्प लें और जल अर्पित करें।",
            "Hold water, rice grains, and a flower in your right palm; state your sincere intention for peace, courage, or family wellbeing, then offer the water."
        ),
        PujaGuideStep(
            4,
            "गणेश, गुरु एवं श्रीराम-हनुमान आह्वान",
            "Invoking Ganesha, Guru, Shri Rama & Hanuman",
            "सर्वप्रथम श्री गणेश जी एवं गुरुदेव का स्मरण करें। फिर श्री सीताराम व बजरंगबली को तिलक, पुष्प, तुलसी दल और धूप-दीप अर्पित करें।",
            "Begin with Lord Ganesha and Guru Vandana. Offer Tilak, red flowers, Tulsi leaves (essential for Shri Rama), and incense to Shri Sita-Rama and Hanuman."
        ),
        PujaGuideStep(
            5,
            "मंगलाचरण से सुन्दरकाण्ड पाठ",
            "Reciting Sundarkand with Devotion",
            "श्लोक (मंगलाचरण) से प्रारंभ कर एक लय व शांत भाव से सम्पूर्ण सुन्दरकाण्ड का पाठ करें। यदि संभव हो तो दीपक पूरे पाठ तक प्रज्वलित रहे।",
            "Start from the Sanskrit Mangalacharan and recite the Dohas and Chaupais rhythmically with steady devotion while the lamp stays lit."
        ),
        PujaGuideStep(
            6,
            "भोग अर्पण, आरती एवं प्रसाद वितरण",
            "Bhog Offering, Aarti & Prasad",
            "पाठ पूर्ण होने पर हनुमान चालीसा, श्री राम एवं हनुमान जी की आरती करें। बूंदी लड्डू व तुलसी का भोग लगाकर क्षमा प्रार्थना करें और प्रसाद बाँटें।",
            "Conclude with Hanuman Chalisa, Shri Rama & Hanuman Aarti, offer Bhog with a Tulsi leaf, recite a humble prayer for forgiveness, and share Prasad."
        )
    )

    val readingRules: List<ReadingRuleItem> = listOf(
        ReadingRuleItem(
            "शुभ दिन एवं समय",
            "Best Days & Timings",
            "मंगलवार, शनिवार एवं पूर्णिमा सर्वोत्तम हैं। ब्रह्म मुहूर्त (प्रातः 4–6 बजे) या संध्या 6–9 बजे के बीच पाठ विशेष फलदायी माना जाता है।",
            "Tuesday, Saturday, and Purnima are most auspicious. Early morning (Brahma Muhurat) or quiet evening hours (6–9 PM) bring deep serenity."
        ),
        ReadingRuleItem(
            "दिशा एवं आसन नियम",
            "Direction & Posture",
            "पूर्व (East) या उत्तर (North) दिशा की ओर मुख करके स्वच्छ आसन पर बैठें। पवित्र ग्रंथ या फोन को सीधे ज़मीन पर न रखें—पुस्तक पीठ या स्वच्छ वस्त्र पर रखें।",
            "Sit comfortably facing East or North on a clean mat. Never place the scripture directly on the bare floor—use a clean stand or cloth."
        ),
        ReadingRuleItem(
            "पाठ की विधि व लय (कैसे पढ़ें)",
            "How to Recite (Rhythm & Etiquette)",
            "पाठ प्रारंभ करने से पहले ११ बार 'श्री राम जय राम जय जय राम' का जप करें। स्पष्ट उच्चारण से बिना जल्दबाज़ी पढ़ें। यदि बीच में रुकना आवश्यक हो तो दोहे पर ही विराम लें।",
            "Chant 'Shri Ram Jai Ram Jai Jai Ram' 11 times before starting. Read aloud clearly at a calm pace; if a brief pause is unavoidable, pause only after a Doha."
        ),
        ReadingRuleItem(
            "सात्त्विक आचरण एवं समापन",
            "Sattvik Conduct & Completion",
            "पाठ के दिन सात्त्विक भोजन ग्रहण करें, क्रोध व असत्य से बचें। पाठ समाप्ति पर 'बोलो सियावर रामचंद्र की जय, पवनसुत हनुमान की जय' का उद्घोष अवश्य करें।",
            "Maintain Sattvik food, calm speech, and pure thoughts on the day of recitation. End with joyful praise of Siyavar Ramachandra and Pavansut Hanuman."
        )
    )

    val sundarkandText = SacredText(
        id = "sundarkand_complete",
        titleHi = "श्री सुन्दरकाण्ड पाठ",
        titleEn = "Shri Sundarkand Path",
        subtitleHi = "गोस्वामी तुलसीदास कृत मंगलाचरण से फलश्रुति तक",
        subtitleEn = "Complete Sacred Recitation Arc by Goswami Tulsidas",
        estimatedMinutes = 25,
        benefitsHi = "भय, संकट, ग्रह-बाधा एवं मानसिक अशांति का नाश; असीम आत्मविश्वास, कार्यसिद्धि, रोग-मुक्ति और घर में सुख-शांति का वास।",
        benefitsEn = "Removes deep fear, distress, and planetary hurdles; awakens fearless confidence, clarity, healing, and auspicious peace in the household.",
        verses = listOf(
            VerseLine(
                "शान्तं शाश्वतमप्रमेयमनघं निर्वाणशान्तिप्रदं\nब्रह्माशम्भुफणीन्द्रसेव्यमनिशं वेदान्तवेद्यं विभुम्।\nरामाख्यं जगदीश्वरं सुरगुरुं मायामनुष्यं हरिं\nवन्देऽहं करुणाकरं रघुवरं भूपालचूडामणिम्॥",
                "Shantam Shashvatam Aprameyam Anagham Nirvana-Shantipradam\nBrahma-Shambhu-Phanindra-Sevyam Anisham Vedanta-Vedyam Vibhum.\nRamakhyam Jagadishwaram Suragurum Maya-Manushyam Harim\nVande'ham Karunakaram Raghuvaram Bhupala-Chudamanim.",
                "श्लोक 1 / Mangalacharan Shloka 1"
            ),
            VerseLine(
                "अतुलितबलधामं हेमशैलाभदेहं\nदनुजवनकृशानुं ज्ञानिनामग्रगण्यम्।\nसकलगुणनिधानं वानराणामधीशं\nरघुपतिप्रियभक्तं वातजातं नमामि॥",
                "Atulita-Bala-Dhamam Hema-Shailabha-Deham\nDanuja-Vana-Krishanum Gyaninam Agraganyam.\nSakala-Guna-Nidhanam Vanaranam Adhisham\nRaghupati-Priya-Bhaktam Vatajatam Namami.",
                "श्लोक 3 / Hanuman Vandana"
            ),
            VerseLine(
                "जामवंत के बचन सुहाए। सुनि हनुमंत हृदय अति भाए॥\nतब लगि मोहि परिखेहु तुम्ह भाई। सहि दुख कंद मूल फल खाई॥",
                "Jamavant Ke Bachan Suhae. Suni Hanumant Hriday Ati Bhae.\nTab Lagi Mohi Parikhehu Tumh Bhai. Sahi Dukh Kand Mool Phal Khai.",
                "चौपाई 1 • हनुमान जी का लंका प्रयाण / Leap to Lanka"
            ),
            VerseLine(
                "जब लगि आवौं सीतहि देखी। होइहि काजु मोहि हरष बिसेषी॥\nयह कहि नाइ सबन्हि कहुँ माथा। चलेउ हरषि हियँ धरि रघुनाथा॥",
                "Jab Lagi Aavaun Sitahi Dekhi. Hoihi Kaju Mohi Harash Biseshi.\nYah Kahi Nai Sabanhi Kahun Matha. Chaleu Harashi Hiyan Dhari Raghunatha."
            ),
            VerseLine(
                "सिंधु तीर एक भूधर सुंदर। कौतुक कूदि चढ़ेउ ता ऊपर॥\nबार बार रघुबीर सँभारी। तरकेउ पवनतनय बल भारी॥",
                "Sindhu Teer Ek Bhudhar Sundar. Kautuk Koodi Chadheu Ta Oopar.\nBaar Baar Raghubir Sanbhari. Tarkeu Pavanatanaya Bal Bhari."
            ),
            VerseLine(
                "जिमि अमोघ रघुपति कर बाना। एही भाँति चलेउ हनुमाना॥\nजलनिधि रघुपति दूत बिचारी। तैं मैनाक होहि श्रम हारी॥",
                "Jimi Amogh Raghupati Kar Bana. Ehi Bhanti Chaleu Hanumana.\nJalanidhi Raghupati Doot Bichari. Tain Mainak Hohi Shram Hari."
            ),
            VerseLine(
                "हनूमान तेहि परसा कर पुनि कीन्ह प्रनाम।\nराम काजु कीन्हें बिनु मोहि कहाँ बिश्राम॥",
                "Hanuman Tehi Parasa Kar Puni Kinha Pranam.\nRam Kaju Kinhen Binu Mohi Kahan Bishram.",
                "दोहा 1 / Doha 1"
            ),
            VerseLine(
                "जात पवनसुत देवन्ह देखा। जानैं कहुँ बल बुद्धि बिसेषा॥\nसुरसा नाम अहिन्ह कै माता। पठइन्हि आइ कही तेहिं बाता॥",
                "Jaat Pavansut Devanha Dekha. Janain Kahun Bal Buddhi Bisesha.\nSurasa Naam Ahinha Kai Mata. Pathainhi Aai Kahi Tehin Bata.",
                "सुरसा परीक्षा / Surasa's Test of Wisdom"
            ),
            VerseLine(
                "जस जस सुरसा बदनु बढ़ावा। तासु दून कपि रूप देखावा॥\nसत जोजन तेहिं आनन कीन्हा। अति लघु रूप पवनसुत लीन्हा॥",
                "Jas Jas Surasa Badanu Badhawa. Tasu Doon Kapi Roop Dekhawa.\nSat Jojan Tehin Aanan Kinha. Ati Laghu Roop Pavansut Linha."
            ),
            VerseLine(
                "बदन पइठि पुनि बाहेर आवा। मागा बिदा ताहि सिरु नावा॥\nमोहि सुरन्ह जेहि लागि पठावा। बुधि बल मरमु तोर मैं पावा॥",
                "Badan Paithi Puni Baher Aawa. Maga Bida Tahi Siru Nawa.\nMohi Suranha Jehi Lagi Pathawa. Budhi Bal Maramu Tor Main Pawa."
            ),
            VerseLine(
                "राम काजु सबु करिहहु तुम्ह बल बुद्धि निधान।\nआसिष देइ गई सो हरषि चलेउ हनुमान॥",
                "Ram Kaju Sabu Karihahu Tumh Bal Buddhi Nidhan.\nAasish Dei Gai So Harashi Chaleu Hanuman.",
                "दोहा 2 / Doha 2"
            ),
            VerseLine(
                "मोर अहार जहाँ लगि चोरा। सुनत बचन मारा कपि घोरा॥\nप्रबिसि नगर कीजे सब काजा। हृदयँ राखि कोसलपुर राजा॥",
                "Mor Ahaar Jahan Lagi Chora. Sunat Bachan Mara Kapi Ghora.\nPrabisi Nagar Kije Sab Kaja. Hridayan Rakhi Kosalpur Raja.",
                "लंका प्रवेश / Entering Lanka"
            ),
            VerseLine(
                "गरल सुधा रिपु करहिं मिताई। गोपद सिंधु अनल सितलाई॥\nगरुड़ सुमेरु रेनु सम ताही। राम कृपा करि चितवा जाही॥",
                "Garal Sudha Ripu Karahin Mitai. Gopad Sindhu Anal Sitalai.\nGarud Sumeru Renu Sam Tahi. Ram Kripa Kari Chitava Jahi."
            ),
            VerseLine(
                "तासु भवन महँ दीख बिभीषन। राम नाम अंकित गृह पावन॥\nसुनि कपि बचन हरषि मन माहीं। भेंटेउ मिलि अति प्रेम बढ़ाहीं॥",
                "Tasu Bhavan Mahan Deekh Bibhishan. Ram Naam Ankit Grih Pavan.\nSuni Kapi Bachan Harashi Man Mahin. Bhenteu Mili Ati Prem Badhahin.",
                "विभीषण मिलन / Meeting Vibhishan"
            ),
            VerseLine(
                "अब मोहि भा भरोस हनुमंता। बिनु हरिकृपा मिलहिं नहिं संता॥\nजौ रघुबीर अनुग्रह कीन्हा। तौ तुम्ह मोहि दरसु हठि दीन्हा॥",
                "Ab Mohi Bha Bharos Hanumanta. Binu Harikripa Milahin Nahin Santa.\nJau Raghubir Anugraha Kinha. Tau Tumh Mohi Darasu Hathi Dinha."
            ),
            VerseLine(
                "असोक बाटिका गयउ हनुमाना। सीता चरण किए मन ध्याना॥\nनिज पद नयन दिएँ मन राम पद कमल लीन।\nपरम दुखी भा पवनसुत देखि जानकी दीन॥",
                "Asok Batika Gayau Hanumana. Sita Charan Kiye Man Dhyana.\nNij Pad Nayan Diyen Man Ram Pad Kamal Leen.\nParam Dukhi Bha Pavansut Dekhi Janaki Deen.",
                "अशोक वाटिका व सीता दर्शन / Sita Darshan"
            ),
            VerseLine(
                "तब देखी मुद्रिका मनोहर। राम नाम अंकित अति सुंदर॥\nचकित चितव मुदरी पहिचानी। हरष बिषाद हृदयँ अकुलानी॥",
                "Tab Dekhi Mudrika Manohar. Ram Naam Ankit Ati Sundar.\nChakit Chitava Mudari Pahichani. Harash Bishad Hridayan Akulani.",
                "मुद्रिका अर्पण / Shri Rama's Ring"
            ),
            VerseLine(
                "राम दूत मैं मातु जानकी। सत्य सपथ करुनानिधान की॥\nयह मुद्रिका मातु मैं आनी। दीन्हि राम तुम्ह कहँ सहिदानी॥",
                "Ram Doot Main Matu Janaki. Satya Sapath Karunanidhan Ki.\nYah Mudrika Matu Main Aani. Dinhi Ram Tumh Kahan Sahidani."
            ),
            VerseLine(
                "अजर अमर गुननिधि सुत होहू। करहुँ बहुत रघुनायक छोहू॥\nकरहुँ कृपा प्रभु अस सुनि काना। निर्भर प्रेम मगन हनुमाना॥",
                "Ajar Amar Gunanidhi Sut Hohu. Karahun Bahut Raghunayak Chhohu.\nKarahun Kripa Prabhu As Suni Kana. Nirbhar Prem Magan Hanumana.",
                "माता सीता का आशीर्वाद / Mata Sita's Blessing"
            ),
            VerseLine(
                "चलेउ नाइ सिरु पैठेउ बागा। फल खाएसि तरु तोरैं लागा॥\nरहे तहाँ बहु भट रखवारे। कछु मारेसि कछु जाइ पुकारे॥",
                "Chaleu Nai Siru Paitheu Baga. Phal Khayesi Taru Torain Laga.\nRahe Tahan Bahu Bhat Rakhaware. Kachhu Maresi Kachhu Jai Pukare.",
                "लंका दहन / Lanka Dahan"
            ),
            VerseLine(
                "हरि प्रेरित तेहि अवसर चले मरुत उनचास।\nअट्टहास करि गर्जा कपि बढ़ि लाग अकास॥",
                "Hari Prerit Tehi Avasar Chale Marut Unachas.\nAttahaas Kari Garja Kapi Badhi Laag Akaas."
            ),
            VerseLine(
                "उलटि पलटि लंका सब जारी। कूदि परा पुनि सिंधु मझारी॥\nमातु मोहि दीजे कछु चीन्हा। जैसें रघुनायक मोहि दीन्हा॥\nचूड़ामनि उतारि तब दयऊ। हरष समेत पवनसुत लयऊ॥",
                "Ulati Palati Lanka Sab Jari. Koodi Para Puni Sindhu Majhari.\nMatu Mohi Dije Kachhu Chinha. Jaisen Raghunayak Mohi Dinha.\nChudamani Utaari Tab Dayau. Harash Samet Pavansut Layau.",
                "चूड़ामणि प्राप्ति / Chudamani Token"
            ),
            VerseLine(
                "कपिहि बिलोकि दसानन बिहसा कहि दुर्बाद।\nसुत बध सुरति कीन्हि पुनि उपजा हृदयँ बिषाद॥\nनामु पाहरु दिवस निसि ध्यान तुम्हार कपाट।\nलोचन निज पद जंत्रित जाहिं प्रान केहिं बाट॥",
                "Naamu Paharu Divas Nisi Dhyan Tumhar Kapaat.\nLochan Nij Pad Jantrit Jahin Pran Kehin Baat.",
                "प्रभु श्रीराम से मिलन / Return to Shri Rama"
            ),
            VerseLine(
                "सुनु कपि तोहि समान उपकारी। नहिं कोउ सुर नर मुनि तनुधारी॥\nप्रति उपकार करौं का तोरा। सनमुख होइ न सकत मन मोरा॥",
                "Sunu Kapi Tohi Saman Upakari. Nahin Kou Sur Nar Muni Tanudhari.\nPrati Upakar Karaun Ka Tora. Sanmukh Hoi Na Sakat Man Mora."
            ),
            VerseLine(
                "सरनागत कहुँ जे तजहिं निज अनहित अनुमानि।\nते नर पाँवर पापमय तिन्हहि बिलोकत हानि॥\nकोटि बिप्र बध लागहिं जाहू। आएँ सरन तजउँ नहिं ताहू॥",
                "Saranagat Kahun Je Tajahin Nij Anahit Anumani.\nTe Nar Panvar Papamaya Tinhahi Bilokat Hani.\nKoti Bipra Badh Lagahin Jahu. Aayen Saran Tajau Nahin Tahu.",
                "विभीषण शरणागति / Refuge of Vibhishan"
            ),
            VerseLine(
                "बिनय न मानत जलधि जड़ गए तीनि दिन बीति।\nबोले राम सकोप तब भय बिनु होइ न प्रीति॥\nप्रभु भल कीन्ह मोहि सिख दीन्ही। मरजादा पुनि तुम्हरी कीन्ही॥",
                "Binay Na Manat Jaladhi Jad Gaye Teeni Din Beeti.\nBole Ram Sakop Tab Bhay Binu Hoi Na Preeti.\nPrabhu Bhal Kinha Mohi Sikh Dinhi. Marajada Puni Tumhari Kinhi.",
                "समुद्र विनय व सेतु वचन / Ocean's Surrender"
            ),
            VerseLine(
                "नाथ नील नल कपि द्वौ भाई। लरिकाईं रिषि आसिष पाई॥\nतिन्ह के परस किएँ गिरि भारे। तरिहहिं जलधि प्रताप तुम्हारे॥",
                "Nath Neel Nal Kapi Dwau Bhai. Larikain Rishi Aasish Pai.\nTinha Ke Paras Kiyen Giri Bhare. Tarihahin Jaladhi Pratap Tumhare."
            ),
            VerseLine(
                "सकल सुमंगल दायक रघुनायक गुन गान।\nसादर सुनहिं ते तरहिं भव सिंधु बिना जलजान॥\nइति श्रीमद्रामचरितमानसे सकलकलिकलुषविध्वंसने पञ्चमः सोपानः समाप्तः॥",
                "Sakal Sumangal Dayak Raghunayak Gun Gaan.\nSaadar Sunahin Te Tarahin Bhav Sindhu Bina Jalajaan.\nThus concludes the auspicious Fifth Sopan (Sundarkand) of Shri Ramcharitmanas.",
                "समापन दोहा एवं फलश्रुति / Closing Blessing"
            )
        )
    )
}
