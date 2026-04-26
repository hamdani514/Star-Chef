# StarChef

StarChef is an Android recipe browsing app built with Java and XML in Android Studio. Users can explore chefs, trending recipes, and curated recipe collections, then open recipe videos inside the app.

## Features

- Demo login screen
- Home screen with top chefs and trending recipes
- Recipes tab with recipe cards
- Chefs tab with chef profiles
- Collections tab with curated recipe lists
- Search for recipes by title or chef name
- In-app recipe video playback using `WebView`

## Tech Stack

- Java
- XML layouts
- AndroidX
- Material Components
- RecyclerView
- Glide
- WebView

## Project Info

- Project name: `StarChef`
- Package: `com.example.starchef`
- Min SDK: `24`
- Target SDK: `36`
- Compile SDK: `36`
- Java version: `17`

## Current Data Source

The current checked-in version does **not** include Firebase configuration.

- Recipe, chef, and collection data is currently stored in `app/src/main/java/com/example/starchef/data/DataRepository.java`
- There is no `google-services.json` file in the project
- There are no Firebase dependencies in `app/build.gradle.kts`

If you want this app to use the same Firebase database as another project, you still need to add the Firebase SDK, project configuration, and database integration code.

## Main Screens

- `LoginActivity` - demo entry screen
- `HomeActivity` - chefs, trending recipes, and search
- `RecipesActivity` - recipe grid
- `ChefsActivity` - chef list
- `CollectionsActivity` - collection grid
- `CollectionDetailsActivity` - collection details and steps
- `VideoStepsActivity` - embedded YouTube playback

## Run the Project

1. Open the `StarChef` folder in Android Studio.
2. Let Gradle sync finish.
3. Run the app on an emulator or Android device.

## Build from Terminal

```powershell
.\gradlew assembleDebug
```

## Notes

- The login screen currently bypasses validation for demo flow.
- Search currently filters local in-memory recipe data.
- Recipe videos are loaded from YouTube links inside the app.
