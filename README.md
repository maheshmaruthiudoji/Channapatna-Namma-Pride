# Channapatna Namma Pride

Production-style Android app for authenticating Channapatna wooden toys and telling the maker story behind each piece.

## What is included

- Kotlin Android app with package `com.example.channapatnanammapride`
- Firebase Authentication login, register, logout
- Firestore repository using `users`, `toys`, and `artisans` collections
- Toy ID verification for 6-digit codes
- Artisan directory with RecyclerView cards
- Google Maps screen with 5 Channapatna-region workshop pins
- Toy catalog grid with Rocking Horse, Wooden Puzzle, Spinning Top, and Doll Set
- Static "How It's Made" cultural process page with YouTube placeholder
- Simulated GenAI chatbot for Channapatna toy questions
- English and Kannada string resources

## Firebase schema

```text
users/{userId}
  name
  email

toys/{toyId}
  toyName
  artisanName
  artisanImage
  workshopName

artisans/{artisanId}
  name
  photo
  location
  workshop
  latitude
  longitude
```

## Setup in Android Studio

1. Open this folder as an Android Studio project.
2. Create a Firebase Android app with package `com.example.channapatnanammapride`.
3. Replace `app/google-services.json` with the real file from Firebase.
4. Enable Email/Password in Firebase Authentication.
5. Create a Firestore database.
6. Add a Google Maps key in `gradle.properties`:

```properties
MAPS_API_KEY=your_google_maps_api_key
```

7. Run the app, register a user, then tap `Seed Firebase Demo Data` on the dashboard.

Valid demo toy IDs:

- `102345`
- `204816`
- `309572`
- `481206`
- `650921`

## Project explanation

The app protects authenticity by tying a 6-digit toy ID to a Firestore document. A buyer signs in, enters the ID, and receives the linked toy, artisan, workshop, and photo. The heritage layer is added through the making-process page, maker directory, map pins, toy catalog, Kannada localization, and a simple GenAI-style chatbot with predefined educational answers.
