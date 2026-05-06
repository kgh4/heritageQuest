# heritageQuest

An Android quiz app about Tunisian historical monuments. Built with Jetpack Compose in about 4 hours for a university project.

## Quick Look

Simple quiz game. Shows you a monument, asks a question, gives 4 options. Timer optional. Three difficulty levels. Currently only the Roman category is fully working (12 questions). Others are placeholders.

## Screens

- Splash screen with a Roman column icon
- Main menu with Play, Settings, Exit
- Category selection (Roman works, others say "Coming Soon")
- Settings (pick difficulty, turn timer on/off)
- Quiz screen (image, question, 4 options, timer, score counter)
- Results screen (score, percentage, a message based on how you did)

## Tech Stack

- Kotlin
- Jetpack Compose for UI
- MVVM architecture
- Navigation Compose for screens
- DataStore for saving settings
- Coroutines for timer and async stuff
- Material 3 for components

## Project Structure
app/src/main/java/com/tunisia/heritagequest/
├── MainActivity.kt
├── data/
│ ├── model/ (Question, Category, Difficulty)
│ ├── repository/ (QuizRepository interface + impl)
│ ├── datasource/ (MemoryQuizDataSource - hardcoded questions)
│ └── local/ (SettingsManager for DataStore)
├── presentation/
│ ├── screens/ (Splash, MainMenu, Category, Settings, Quiz, Results)
│ ├── navigation/ (NavGraph + Destinations)
│ └── theme/ (Colors, Typography, Material theme)
└── utils/ (Constants)
