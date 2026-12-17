
# LifeSync - Personal Life Organizer

## Project Description
LifeSync is an Android application developed using Java and XML.
It helps users organize their daily tasks, habits and personal goals.

## Features
- Splash screen
- Login and registration
- Input validation
- Forgot password and simulated password reset
- Dashboard with module cards
- Task management
- Habit management
- Goal management
- User profile
- Logout
- Local data storage using SQLite and SharedPreferences

## Technologies Used
- Java
- XML
- Android Studio
- Android SDK
- SQLite
- SharedPreferences
- AndroidX ConstraintLayout
- Android GridLayout
- LinearLayout

## Navigation Flow
Splash Screen → Login Screen → Dashboard

Login Screen → Register Screen
Login Screen → Forgot Password → Reset Password

Dashboard → Tasks / Habits / Goals / Profile
Profile → Logout → Login Screen

## Authentication
Authentication and password recovery are simulated locally.
No backend server is required.

## Developer
Individual Android Application Development Project.

# LifeSync – Personal Life Organizer

## Project Overview
LifeSync is an Android application developed using Java and XML in Android Studio. It helps users organize their daily Tasks, Habits, and Goals.

## Assignment 3 Features

### 1. Adapters
- Custom ArrayAdapter implemented using ItemAdapter.java.
- ListView used to display application data.
- Custom item layout used for displaying titles, icons, and subtitles.

### 2. Data Source
- SQLite database used for local data storage.
- Database name: LifeSync.db
- Table name: items
- Supports adding, retrieving, updating, and deleting records.

### 3. Menus
- Options Menu: Refresh and About LifeSync.
- Context Menu: Edit and Delete items.
- Popup Menu: Edit and Delete individual items.

### 4. Navigation
- Tab-style navigation between Tasks, Habits, and Goals.
- Navigation Drawer provides access to application sections.
- Toolbar provides access to the navigation drawer.

## Technologies
- Java
- XML
- Android Studio
- SQLite
- ListView
- Custom ArrayAdapter

## Navigation Flow
Login → Dashboard → Tasks / Habits / Goals → Profile

The dashboard also provides tab-style navigation and a navigation drawer.

## Data Management
Application records are stored locally using SQLite. Users can add, view, edit, and delete items.

## Installation
1. Clone or download the repository.
2. Open the project in Android Studio.
3. Wait for Gradle synchronization.
4. Run the application on an Android device or emulator.

## Project
LifeSync – Mobile Application Development Assignment 2 and Assignment 3.