# Divya Bhakti — Indian & Regional Deities Devotional Android App

**Divya Bhakti** is a modern Kotlin & Jetpack Compose Android application designed for daily Hindu devotional practice. It brings together Pan-Indian and regional Indian deities with complete bilingual (**Hindi / English**) Chalisas, Aartis, and daily chanting Mantras with their spiritual effects, real-time synchronized audio-text playback, an astronomical Hindu Panchang & Shubh Muhurat calendar, embedded live temple darshan, and interactive virtual puja rituals.

---

## Key Features

### 1. Pan-Indian & Regional Deities (17 Sacred Shrines)
- **Pan-Indian Deities**: Lord Ganesha, Lord Hanuman, Lord Shiva, Goddess Durga, Lord Vishnu & Krishna, Goddess Lakshmi, Goddess Saraswati, Lord Rama, and Lord Shani Dev.
- **Regional Indian Deities**:
  - **Lord Murugan / Kartikeya** (Tamil Nadu & South India)
  - **Lord Jagannath** (Puri, Odisha)
  - **Lord Vitthal / Vithoba** (Pandharpur, Maharashtra)
  - **Lord Ayyappa** (Sabarimala, Kerala)
  - **Lord Venkateswara / Tirupati Balaji** (Tirumala, Andhra Pradesh)
  - **Baba Khatu Shyam Ji** (Khatu, Rajasthan)
  - **Maa Kamakhya** (Nilachal Hill, Assam / Northeast India)
  - **Maa Kali** (Dakshineswar, West Bengal)

### 2. Full Chalisas, Full Aartis & Daily Mantras with Spiritual Effects
- Complete bilingual texts in **Devanagari Hindi** (`Tiro Devanagari Hindi`) and **English transliteration** (`Plus Jakarta Sans` & `Playfair Display`), switchable anytime via the top header toggle.
- Dedicated **Mantras & Effects (मंत्र एवं प्रभाव)** section for each deity detailing meaning, recommended chanting count, optimal time, and spiritual/life benefits.
- Persistent **108 Japa Mala Counter** saved locally with Room Database.

### 3. Real-Time Synchronized Audio & Text Playback
- Line-by-line synchronized chanting powered by Android `TextToSpeech` (`hi-IN` & `en-IN`) with `UtteranceProgressListener` callbacks and resilient cadence synchronization.
- Live verse highlighting, real-time progress indicator, auto-scrolling to the active verse, tap-any-verse seeking, adjustable recitation speed (`0.75x` – `1.25x`), and an offline synthesized **Tanpura Sa-Pa meditative drone**.

### 4. Daily Hindu Panchang & Shubh Muhurat + Footer Calendar
- **Below Header Strip**: Displays today's **Vaar, Hindu Masa, Paksha, Tithi, Vikram Samvat, Nakshatra, Abhijit Shubh Muhurat**, and **Rahu Kaal** directly beneath the app header.
- **Footer Hindu Panchang Calendar**: Full interactive monthly calendar computing astronomical Tithi, Paksha, Nakshatra, Yoga, Karana, Sunrise/Sunset, Vrat markers (Ekadashi, Pradosh, Purnima, Amavasya), and complete **Shubh Muhurat** timings (Brahma Muhurat, Abhijit Muhurat, Amrit Kaal, Vijaya Muhurat, Rahu Kaal, Yamaganda) for any selected date.

### 5. Embedded Live Temple Darshan & Virtual Puja
- Embedded live darshan player for famous temples (**Kashi Vishwanath, Mahakaleshwar, Siddhivinayak, Somnath, Ram Janmabhoomi Ayodhya, Tirupati Balaji, and Khatu Shyam Ji**) with official portal links and daily Aarti timings.
- Interactive **Virtual Puja Toolbar** available on Home, Deity Detail, and Live Darshan screens:
  - **Aarti (आरती)**: Animated glowing brass five-wick Aarti Thali orbiting the screen with chime audio.
  - **Temple Bell (घंटी)**: Synthesized metallic brass Ghanta sound + visual sound ripples & haptic feedback.
  - **Flower Offering (पुष्प अर्पण)**: Animated cascading marigold, lotus, hibiscus, and jasmine petals.
  - **Shankh (शंख)**: Synthesized resonant conch shell sound.

### 6. Shri Ramayan (1 / 9 / 30-Day Plans) & Shri Sundarkand
- **Shri Ramcharitmanas Reading Plans**:
  - **1-Day Akhand Path**: 8-Prahar 24-hour continuous schedule across all 7 Kands.
  - **9-Day Navahn Parayan**: Traditional 9-Vishram schedule ideal for Navratri.
  - **30-Day Mas Parayan**: Peaceful daily ~25-minute monthly schedule with persistent day-by-day completion tracking and synchronized audio reading.
- **Shri Sundarkand with Puja Method & Reading Guide**:
  - Interactive **Puja Samagri Checklist** and **6-Step Puja Vidhi** (Purification, Kalash, Sankalp, Avahan, Path, Bhog & Aarti).
  - **How to Read Guide**: Best days & timings, direction & seating rules, recitation rhythm, Sattvik guidelines, and spiritual benefits (Phalashruti).
  - Full bilingual Hindi/English Sundarkand Path with real-time synchronized audio playback.

### 7. Customization & Personal Devotional Library
- **Light Mode / Multi-Color / Sacred Night (Dark) Toggle**: Switch cleanly between Minimal Sandalwood Light Mode, vibrant Multi-Color Sacred Palettes (*Kesar Saffron, Neelkanth Royal, Devi Shakti, Vrindavan Tulsi*), and Dark Mode.
- **Reading Text Color Customization**: Choose from 7 curated devotional text colors (*Theme Auto, Kumkum Maroon, Saffron Ochre, Neelkanth Blue, Tulsi Green, Devi Plum, Deep Black*) applied across all Chalisas, Aartis, Mantras, Ramayan, and Sundarkand with live preview.
- **Font Size Adjustment**: Smooth slider + presets (*Small, Normal, Large, XL, Elder*) with real-time bilingual preview persisted in Jetpack DataStore.
- **Add Custom Chalisa / Aarti / Mantra**: Create, read, play with synchronized audio, and manage your own family or regional devotional texts stored locally in Room.

---

## Google Play Protect & Play Policy Compliance

Divya Bhakti is built from the ground up to meet **Google Play Developer Program** and **Google Play Protect** standards:
- **Minimal Normal Permissions**: Requests only `INTERNET` and `ACCESS_NETWORK_STATE`. No location, camera, microphone, contacts, or broad storage permissions.
- **HTTPS-Only Network Security**: Enforces `android:usesCleartextTraffic="false"` and an explicit `network_security_config.xml`.
- **Hardened Live Darshan WebView**: Disables file/content access, prohibits mixed content, and restricts embedded navigation to allowlisted HTTPS video embed hosts.
- **Zero Dynamic Code Loading**: Strictly static Kotlin/Compose compilation with no `.dex`/`.jar`/`.so` runtime downloads.
- **APK Signature Verification**: Release workflow verifies APK Signature Scheme v2/v3 via `apksigner verify`.

---

## Automated Signed Release (APK & AAB) via GitHub Releases

The included GitHub Actions workflow (`.github/workflows/android-release.yml`) automatically runs Play Protect checks, unit tests, builds both signed **APK** and Google Play **AAB**, verifies signatures, and publishes them to **GitHub Releases**.

### 1. Generate a Play Store Upload Keystore
```bash
keytool -genkeypair -v \
  -keystore my-upload-key.jks \
  -keyalg RSA -keysize 2048 -validity 10000 \
  -alias upload
```

### 2. Encode the Keystore to Base64
```bash
base64 -w 0 my-upload-key.jks > keystore.b64
```

### 3. Add GitHub Repository Secrets
In your GitHub repository, navigate to **Settings → Secrets and variables → Actions** and add:
- `ANDROID_KEYSTORE_BASE64`: Contents of `keystore.b64`
- `STORE_PASSWORD`: Your keystore password
- `KEY_PASSWORD`: Your key password for alias `upload`

### 4. Trigger a Signed Release
Push a semantic version tag or run **Actions → Android Signed Release (APK & AAB) → Run workflow**:
```bash
git tag v1.0.0
git push origin v1.0.0
```
GitHub Actions will publish:
- `divya-bhakti-v1.0.0-release.aab` (upload directly to Google Play Console)
- `divya-bhakti-v1.0.0-release.apk` (signed & verified APK for direct testing/distribution)
- `SHA256SUMS.txt`

---

## Tech Stack
- **Language & UI**: Kotlin, Jetpack Compose, Material Design 3 (`enableEdgeToEdge`)
- **Architecture**: MVVM (`ViewModel`, `StateFlow`, `collectAsStateWithLifecycle`)
- **Navigation**: Jetpack Navigation Compose
- **Persistence**: Room Database (KSP) + Jetpack Preferences DataStore
- **Audio Engine**: Android `TextToSpeech` + Procedural PCM `AudioTrack` Synthesizer
