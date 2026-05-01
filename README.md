# GeoChat - Location-Based Messaging Application

A modern Android messaging application that combines real-time chat functionality with location-based features, built with Kotlin and Jetpack Compose.

## Overview

GeoChat is an Android application that allows users to:
- Authenticate securely using Firebase Authentication
- Send and receive private messages in real-time
- Create and participate in group conversations
- Share location information with other users
- Manage message requests
- Enjoy a seamless, modern UI built with Jetpack Compose

## Project Details

| Property | Value |
|----------|-------|
| **Package Name** | `com.example.geochat` |
| **Minimum SDK** | 24 (Android 7.0) |
| **Target SDK** | 36 (Android 15) |
| **Compile SDK** | 36 |
| **Build Tool** | Gradle 8.13.2 |
| **Language** | Kotlin 2.0.21 |
| **Version** | 1.0 |

## Technology Stack

### Core Framework
- **Kotlin** - Primary programming language
- **Jetpack Compose** - Modern declarative UI framework
- **Android Architecture Components** - Navigation, Lifecycle, ViewModel

### Authentication & Backend
- **Firebase Authentication** - User authentication and account management
- **Firebase Firestore** - Cloud-based real-time database for messages
- **Firebase Realtime Database** - Real-time data synchronization
- **Google Play Services** - Location services for geo-based features

### Local Storage
- **Android Room** - Local SQLite database with Kotlin coroutines support
- **DataStore Preferences** - Secure key-value storage for app preferences

### UI & Material Design
- **Material 3** - Latest Material Design implementation
- **Material Icons Extended** - Comprehensive icon library
- **Compose Foundation** - Core layout and gesture components
- **Coil** - Image loading and caching library

### Testing
- **JUnit** - Unit testing framework
- **Espresso** - UI automation testing framework

## Project Structure

```
GeoChat/
├── app/
│   ├── src/
│   │   ├── androidTest/          # Instrumented tests
│   │   ├── test/                 # Unit tests
│   │   └── main/
│   │       ├── java/com/example/geochat/
│   │       │   ├── presentation/        # UI Screens
│   │       │   │   ├── LoginScreen.kt
│   │       │   │   ├── SignupScreen.kt
│   │       │   │   ├── SplashScreen.kt
│   │       │   │   ├── PrivateChatScreen.kt
│   │       │   │   ├── GroupChatScreen.kt
│   │       │   │   ├── CreateGroupScreen.kt
│   │       │   │   ├── MessageRequestScreen.kt
│   │       │   │   ├── tabs/
│   │       │   │   └── theme/
│   │       │   ├── data/                # Data layer
│   │       │   │   ├── repository/      # Repository implementations
│   │       │   │   ├── local/           # Room database entities and DAOs
│   │       │   │   ├── mapper/          # Data mapping utilities
│   │       │   │   └── DummyData.kt
│   │       │   ├── core/                # App-wide utilities
│   │       │   ├── navigation/          # Navigation graphs and routes
│   │       │   ├── utils/               # Helper utilities (LocationHelper, etc.)
│   │       │   ├── MainActivity.kt      # Main activity entry point
│   │       │   ├── GeoChatApp.kt        # Root composable with theme
│   │       │   └── MainAppScreen.kt     # Main app screen container
│   │       └── res/                     # Resources (strings, colors, layouts, etc.)
│   └── build.gradle.kts                 # App-level build configuration
├── gradle/
│   ├── libs.versions.toml                # Centralized dependency versions
│   └── wrapper/
├── build.gradle.kts                     # Project-level build configuration
├── settings.gradle.kts                  # Project structure configuration
├── gradle.properties                    # Local Gradle properties
└── local.properties                     # Local build properties (not in version control)
```

## Key Features

### 1. **Authentication System**
- User registration with email and password
- Secure login functionality
- Firebase-backed account management
- Session persistence

### 2. **Private Messaging**
- One-to-one messaging with real-time synchronization
- Message history storage in Firestore
- Real-time message updates using Firebase listeners

### 3. **Group Chat**
- Create and manage group conversations
- Add multiple users to groups
- Real-time group message updates
- Group message history

### 4. **Location Services**
- Access device location with proper permissions
- Share location information within chats
- Location-based features for messaging

### 5. **Message Requests**
- Manage incoming message requests
- Accept or decline message requests
- Organized message request flow

### 6. **Modern UI**
- Clean, intuitive interface built with Jetpack Compose
- Material Design 3 components
- Smooth animations and transitions
- Tab-based navigation for different chat types

## Permissions Required

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
```

## Getting Started

### Prerequisites
- Android Studio (latest version recommended)
- JDK 11 or higher
- Android SDK with API 36 or higher
- Gradle 8.13.2 or compatible version

### Setup Instructions

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd GeoChat
   ```

2. **Configure Firebase**
   - Create a Firebase project in [Firebase Console](https://console.firebase.google.com)
   - Add an Android app to your Firebase project
   - Download `google-services.json` and place it in `app/` directory

3. **Configure Local Settings**
   - Edit `local.properties` to set your Android SDK path:
     ```properties
     sdk.dir=/path/to/android/sdk
     ```

4. **Build and Run**
   ```bash
   ./gradlew build
   ./gradlew installDebug
   ```

## Build Configuration

### Android Build Features
- **Jetpack Compose** - UI declared in code
- **Build Config** - Version information and build metadata

### Compiler Options
- Source & Target Compatibility: Java 11
- Kotlin JVM Target: 11

## Dependencies Overview

| Category | Key Dependencies |
|----------|------------------|
| **Jetpack** | Core KTX, Navigation, Lifecycle, Activity Compose |
| **Compose UI** | Material3, Foundation, Icons Extended |
| **Firebase** | Authentication, Firestore, Realtime Database |
| **Storage** | Room, DataStore |
| **Location** | Google Play Services Location |
| **Media** | Coil (Image Loading) |
| **Testing** | JUnit4, Espresso |

## Development Workflow

### Gradle Tasks
```bash
# Build the debug APK
./gradlew assembleDebug

# Build and install on emulator/device
./gradlew installDebug

# Run tests
./gradlew test
./gradlew androidTest

# Clean build
./gradlew clean build
```

## Architecture Overview

The application follows **MVVM (Model-View-ViewModel)** architecture with clear separation of concerns:

- **Presentation Layer** - UI screens built with Compose
- **Data Layer** - Repositories managing data from Firestore and Room
- **Domain Layer** - Business logic and use cases
- **Core Layer** - Shared utilities, themes, and configurations

## Firebase Integration

GeoChat uses Firebase for:
- **Authentication**: Email/password sign-up and login
- **Firestore**: Cloud storage for messages and user data
- **Realtime Database**: Real-time message synchronization
- **Google Services**: Location-based features

## Location Services

The application uses Google Play Services to:
- Request location permissions at runtime
- Access device location data
- Integrate location sharing within messaging features

## Theming

The app uses a modern Material Design 3 theming system with:
- Dynamic color support
- Light and dark theme variations
- Centralized theme configuration
- Type-safe theme access

## Testing

- **Unit Tests**: Located in `src/test/`
- **Instrumentation Tests**: Located in `src/androidTest/`
- Uses JUnit4 and Espresso frameworks

## Release Configuration

### ProGuard/R8 Configuration
- Debug builds: Minification disabled
- Release builds: Configured with `proguard-rules.pro`

## Future Enhancements

Potential features for future versions:
- Video/Audio calling
- File sharing
- User profiles with avatars
- Message encryption
- Notification system
- Search and message filtering

## License

[Add your license information here]

## Support

For issues, bugs, or feature requests, please open an issue in the repository.

---

**Built with ❤️ using Kotlin and Jetpack Compose**
