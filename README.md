# 🎨 Channapatna Namma Pride

> **Preserving Heritage Through Technology** — An Android application that authenticates Channapatna wooden toys and celebrates the artisans behind each handcrafted masterpiece.

[![Platform](https://img.shields.io/badge/Platform-Android-green.svg)](https://www.android.com/)
[![Language](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

---

## 📖 Table of Contents

- [About the Project](#about-the-project)
- [Features](#features)
- [Project Architecture](#project-architecture)
- [Firebase Schema](#firebase-schema)
- [Screenshots](#screenshots)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Installation](#installation)
  - [Configuration](#configuration)
- [Demo Data](#demo-data)
- [How It Works](#how-it-works)
- [Project Structure](#project-structure)
- [Technologies Used](#technologies-used)
- [Contributing](#contributing)

---

## 🌟 About the Project

**Channapatna Namma Pride** is a production-ready Android application designed to combat counterfeit wooden toys and empower consumers to discover authentic Channapatna craftsmanship. 

Channapatna, a small town in Karnataka, India, is renowned for its vibrant wooden toys and handicrafts—a centuries-old tradition. This app bridges the gap between authentic artisans and consciou[...]

### Core Mission
- **Authenticating toys** via unique 6-digit verification codes
- **Telling artisan stories** to celebrate craftsmanship and heritage
- **Providing transparency** about toy origin, maker, and workshop location
- **Supporting local artisans** by promoting their work

The app is built with modern Android development practices using **Kotlin**, **Firebase Authentication**, and **Firestore** for a seamless, secure user experience.

---

## ✨ Features

### Core Functionality
- 🔐 **Firebase Authentication** — Secure login, registration, and logout with email/password
- 🎯 **Toy ID Verification** — Authenticate toys using 6-digit verification codes
- 👥 **Artisan Directory** — Browse authentic Channapatna artisans with detailed profiles
- 📍 **Workshop Locator** — Interactive Google Maps showing 5 workshop locations in Channapatna region
- 🎨 **Toy Catalog** — Grid view showcasing iconic toys: Rocking Horse, Wooden Puzzle, Spinning Top, Doll Set
- 🎬 **Cultural Heritage** — "How It's Made" educational content with YouTube integration
- 🤖 **AI Chatbot** — Simulated GenAI assistant answering questions about Channapatna toys
- 🌐 **Bilingual Support** — English and Kannada language resources
- 📊 **User Dashboard** — Personalized experience with seed data functionality

### Technical Highlights
- Production-style architecture with clean code principles
- Firebase real-time database integration (Firestore)
- RecyclerView-based UI components for efficient list rendering
- Google Maps API integration
- Multi-language resource management

---

## 🏗️ Project Architecture

The app follows a modern Android architecture with clear separation of concerns:

```
┌─────────────────────────────────────────────┐
│         Presentation Layer (UI)              │
│  (Activities, Fragments, RecyclerView)      │
└─────────────────────┬───────────────────────┘
                      │
┌─────────────────────▼───────────────────────┐
│      ViewModel & LiveData Layer              │
│   (UI Logic & State Management)             │
└─────────────────────┬───────────────────────┘
                      │
┌─────────────────────▼───────────────────────┐
│        Repository Layer (Data Access)        │
│  (Firebase, Local Cache)                    │
└─────────────────────┬───────────────────────┘
                      │
┌─────────────────────▼───────────────────────┐
│      Remote Data Source (Firebase)           │
│  (Firestore, Authentication)                │
└─────────────────────────────────────────────┘
```

---

## 🔥 Firebase Schema

The app uses Firestore with three main collections:

```
Firestore Database
│
├── users/{userId}
│   ├── name (String)
│   └── email (String)
│
├── toys/{toyId}
│   ├── toyName (String)
│   ├── artisanName (String)
│   ├── artisanImage (URL)
│   └── workshopName (String)
│
└── artisans/{artisanId}
    ├── name (String)
    ├── photo (URL)
    ├── location (String)
    ├── workshop (String)
    ├── latitude (Number)
    └── longitude (Number)
```

---

## 📱 Screenshots

### User Authentication & Dashboard

<div align="center">

| | | | |
|:---:|:---:|:---:|:---:|
| ![](./app/WhatsApp%20Image%202026-05-15%20at%209.41.30%20PM%20(1).jpeg) | ![](./app/WhatsApp%20Image%202026-05-15%20at%209.41.30%20PM.jpeg) | ![](./app/WhatsApp%20Image%202026-05-15%20at%209.41.31%20PM%20(1).jpeg) | ![](./app/WhatsApp%20Image%202026-05-15%20at%209.41.31%20PM%20(2).jpeg) |

</div>

### Features & Artisan Gallery

<div align="center">

| | | | |
|:---:|:---:|:---:|:---:|
| ![](./app/WhatsApp%20Image%202026-05-15%20at%209.41.31%20PM.jpeg) | ![](./app/WhatsApp%20Image%202026-05-15%20at%209.41.32%20PM.jpeg) | ![](./app/WhatsApp%20Image%202026-05-15%20at%209.41.32%20PM%20(1).jpeg) | ![](./app/WhatsApp%20Image%202026-05-15%20at%209.41.32%20PM%20(2).jpeg) |

</div>

### Additional Screenshots

<div align="center">

| | | | |
|:---:|:---:|:---:|:---:|
| ![](./app/WhatsApp%20Image%202026-05-15%20at%209.59.54%20PM.jpeg) | | | |

</div>

---

## 🚀 Getting Started

### Prerequisites

- **Android Studio** (Latest version - Arctic Fox or newer)
- **Kotlin** 1.5+
- **Java Development Kit (JDK)** 11+
- **Google account** (for Firebase and Google Maps API)
- **Android SDK** API level 24 (Android 7.0) or higher
- **Gradle** 7.0+

### Installation

#### Step 1: Clone the Repository

```bash
git clone https://github.com/maheshmaruthiudoji/Channapatna-Namma-Pride.git
cd Channapatna-Namma-Pride
```

#### Step 2: Open in Android Studio

1. Launch Android Studio
2. Select **File > Open** and navigate to the project folder
3. Android Studio will automatically load the Gradle configuration
4. Wait for Gradle sync to complete

#### Step 3: Set Up Firebase Project

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click **Create a new project** or select an existing one
3. Name the project: `Channapatna Namma Pride`
4. Complete the Firebase setup wizard
5. In Firebase Console, go to **Project Settings > Your Apps**
6. Click **Add App** and select **Android**
7. Enter the package name: `com.example.channapatnanammapride`
8. Download the `google-services.json` file
9. Place it in the `app/` directory of your project:

```
project_root/
├── app/
│   ├── google-services.json  ← Place file here
│   ├── src/
│   └── build.gradle
```

#### Step 4: Enable Firebase Services

**In the Firebase Console:**

1. **Authentication**
   - Navigate to **Authentication > Sign-in method**
   - Enable **Email/Password** provider
   - Click **Save**

2. **Firestore Database**
   - Go to **Firestore Database**
   - Click **Create database**
   - Select region closest to your location
   - Start in **Test mode** (for development)
   - Create the database

3. **Security Rules** (for production, update these)
   ```javascript
   rules_version = '2';
   service cloud.firestore {
     match /databases/{database}/documents {
       match /{document=**} {
         allow read, write: if request.auth != null;
       }
     }
   }
   ```

#### Step 5: Configure Google Maps API

1. In [Google Cloud Console](https://console.cloud.google.com/), enable the **Maps SDK for Android**
2. Create an API key
3. Add the API key to `gradle.properties` (create the file if it doesn't exist):

```properties
MAPS_API_KEY=YOUR_GOOGLE_MAPS_API_KEY_HERE
```

4. In `local.properties`, ensure your SDK path is set:

```properties
sdk.dir=/path/to/android-sdk
```

#### Step 6: Build and Run

1. Connect an Android device or start an emulator
2. Click **Run > Run 'app'** or press `Shift + F10`
3. The app will build and launch on your device/emulator

---

## 📊 Demo Data

### Seeding Demo Data

Once logged in:
1. Navigate to the **Dashboard**
2. Tap the **"Seed Firebase Demo Data"** button
3. The app will populate Firestore with sample artisans, toys, and workshop data

### Valid Demo Toy IDs for Testing

Use these 6-digit codes to verify toys in the app:

- `102345` - Rocking Horse by Artisan A
- `204816` - Wooden Puzzle by Artisan B
- `309572` - Spinning Top by Artisan C
- `481206` - Doll Set by Artisan D
- `650921` - Handcrafted Toy by Artisan E

---

## 💡 How It Works

### User Flow

```
1. User Registration
   └─> Email/Password saved to Firebase Auth
       └─> User profile created in Firestore

2. Toy Authentication
   └─> User enters 6-digit toy ID
       └─> App queries Firestore for matching toy
           └─> Displays toy details, artisan info, workshop location

3. Artisan Discovery
   └─> Browse artisan directory with photos & bios
       └─> View workshop locations on Google Maps
           └─> Learn about craftsmanship process

4. Cultural Education
   └─> Watch "How It's Made" video content
       └─> Chat with GenAI for toy-related questions
```

### Authentication Flow

1. User launches app
2. Firebase checks if user is logged in
3. If not, shows **Login/Register screen**
4. After authentication, user is redirected to **Dashboard**
5. User can now access all features

---

## 📁 Project Structure

```
Channapatna-Namma-Pride/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/channapatnanammapride/
│   │   │   │   ├── ui/
│   │   │   │   │   ├── activities/          # Screen Activities
│   │   │   │   │   ├── fragments/          # Fragment components
│   │   │   │   │   └── adapters/           # RecyclerView adapters
│   │   │   │   ├── viewmodel/              # ViewModel classes
│   │   │   │   ├── repository/             # Data access layer
│   │   │   │   ├── model/                  # Data classes
│   │   │   │   ├── utils/                  # Utility functions
│   │   │   │   └── MyApplication.kt        # Application class
│   │   │   ├── res/
│   │   │   │   ├── layout/                 # XML layouts
│   │   │   │   ├── values/                 # Strings, colors, styles (English)
│   │   │   │   ├── values-kn/              # Kannada strings
│   │   │   │   ├── drawable/               # Images & drawables
│   │   │   │   └── navigation/             # Navigation graphs
│   │   │   └── AndroidManifest.xml
│   │   └── test/                           # Unit tests
│   │
│   ├── google-services.json                # Firebase config (add manually)
│   ├── build.gradle                        # App-level Gradle config
│   └── proguard-rules.pro
│
├── build.gradle                            # Project-level Gradle config
├── settings.gradle
├── gradle.properties
│
├── .gitignore
├── README.md
└── LICENSE
```

---

## 🛠️ Technologies Used

| Technology | Purpose |
|-----------|---------|
| **Kotlin** | Primary programming language |
| **Android SDK** | Android platform framework |
| **Firebase Auth** | User authentication & management |
| **Firestore** | Real-time NoSQL database |
| **Google Maps API** | Location mapping & visualization |
| **RecyclerView** | Efficient list rendering |
| **LiveData & ViewModel** | State management & lifecycle awareness |
| **Retrofit** | (Optional) API calls if needed |
| **Material Design** | UI/UX components & guidelines |

---

## 📝 Development Tips

### Debugging Firebase Issues
- Enable Firebase Analytics debugging:
  ```bash
  adb shell setprop debug.firebase.analytics.app com.example.channapatnanammapride
  ```

### View Firestore Data
- Open Firebase Console > Firestore Database to view and manage collections

### Test Google Maps
- Ensure Maps API key is correctly added to `gradle.properties`
- Use emulator with Google Play Services installed for Maps to work

### Bilingual Support
- Add strings to `res/values/strings.xml` (English)
- Add translations to `res/values-kn/strings.xml` (Kannada)

---

## 🤝 Contributing

We welcome contributions! Here's how you can help:

1. **Fork** the repository
2. **Create a feature branch**: `git checkout -b feature/amazing-feature`
3. **Commit your changes**: `git commit -m 'Add some amazing feature'`
4. **Push to the branch**: `git push origin feature/amazing-feature`
5. **Open a Pull Request** with a clear description

### Contribution Ideas
- Add more toy categories to the catalog
- Expand artisan database
- Improve UI/UX design
- Add offline support
- Implement toy recommendation system
- Add advanced GenAI integration

---

## 📄 License

This project is licensed under the **MIT License** - see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Author

**Mahesh Maruthi Udoji**  
[GitHub Profile](https://github.com/maheshmaruthiudoji)

---

## 🙏 Acknowledgments

- Special thanks to the Channapatna artisan community for inspiring this project
- Firebase for providing robust backend infrastructure
- Material Design for UI/UX guidelines
- Android development community for continuous support and resources

---

## 📧 Support & Contact

For issues, questions, or suggestions:
- Open an **GitHub Issue**
- Check existing documentation
- Refer to [Firebase Documentation](https://firebase.google.com/docs)
- Consult [Android Developer Guides](https://developer.android.com/)

---

## 🎯 Roadmap

- [ ] Offline mode with local caching
- [ ] Advanced toy recommendation engine
- [ ] Artisan rating & review system
- [ ] Push notifications for new toys
- [ ] E-commerce integration
- [ ] Social sharing features
- [ ] AR product visualization
- [ ] Multi-language support (Tamil, Telugu, Hindi)

---

**Made with ❤️ by Mahesh Maruthi Udoji**

*Celebrating heritage, preserving authenticity, supporting artisans.*
