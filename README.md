# Smart Appointment Booking

## Project Information
- **Student Name:** Hassaam Shahid
- **Registration Number:** 2023-CS-79
- **Section:** B
- **Instructor:** Rabeeya Saleem
- **Subject:** Mobile Application Development (MAD)
- **Semester:** 6
- **Date:** March 9, 2026

## Project Description
Smart Appointment Booking is an Android application developed in Kotlin that allows users to easily book medical appointments with various specialists. The app provides a user-friendly interface for selecting appointment types, dates, times, and entering personal information with comprehensive form validation.

## Features
- **Splash Screen:** Welcome screen with 2.5-second delay
- **Main Dashboard:** Clean welcome interface with appointment booking access
- **Appointment Booking Form:** Comprehensive form including:
  - Personal information (Name, Phone, Email)
  - Appointment type selection (Doctor Consultation, Dentist, Eye Specialist, etc.)
  - Date and time picker
  - Gender selection
  - Terms and conditions acceptance
- **Form Validation:** Real-time validation for all required fields
- **Confirmation Screen:** Summary of booking details
- **Material Design:** Modern UI with Material Design components
- **Responsive Layout:** Edge-to-edge design with proper insets handling

## Technologies Used
- **Language:** Kotlin
- **Platform:** Android
- **Build System:** Gradle (KTS)
- **Architecture:** Activity-based
- **UI Framework:** AndroidX, Material Design 3
- **Minimum SDK:** API 24 (Android 7.0)
- **Target SDK:** API 36 (Android 16)
- **Dependencies:**
  - AndroidX Core KTX
  - AndroidX AppCompat
  - Material Components
  - AndroidX Activity
  - AndroidX ConstraintLayout
  - JUnit 4
  - Espresso

## Installation and Setup
1. **Prerequisites:**
   - Android Studio (latest version recommended)
   - JDK 11 or higher
   - Android SDK with API 24+ support

2. **Clone/Download the Project:**
   ```bash
   git clone <repository-url>
   cd Appointment_Booking_Application
   ```

3. **Open in Android Studio:**
   - Launch Android Studio
   - Select "Open an existing Android Studio project"
   - Navigate to the project directory and select it

4. **Build the Project:**
   - Wait for Gradle sync to complete
   - Build → Make Project (Ctrl+F9)

5. **Run the Application:**
   - Connect an Android device or start an emulator
   - Run → Run 'app' (Shift+F10)

## Usage
1. **Launch the App:** The splash screen appears for 2.5 seconds
2. **Main Screen:** Tap "Book Appointment" to proceed
3. **Fill the Form:**
   - Enter your full name
   - Provide phone number and email
   - Select appointment type from dropdown
   - Choose date and time using pickers
   - Select gender
   - Accept terms and conditions
4. **Confirm Booking:** Review details and confirm
5. **Booking Summary:** View confirmation details

## Project Structure
```
app/
├── src/main/
│   ├── AndroidManifest.xml          # App manifest with activities
│   ├── java/com/example/quiz/       # Kotlin source files
│   │   ├── SplashActivity.kt        # Splash screen
│   │   ├── MainActivity.kt          # Main dashboard
│   │   ├── BookAppointmentActivity.kt # Booking form
│   │   └── ConfirmationActivity.kt  # Booking confirmation
│   └── res/                        # Resources
│       ├── layout/                  # XML layouts
│       ├── values/                  # Strings, colors, themes
│       └── mipmap/                  # App icons
├── build.gradle.kts                # App-level build configuration
└── proguard-rules.pro              # ProGuard rules
```

## Key Components
- **Activities:** Four main activities handling different screens
- **Form Validation:** Comprehensive client-side validation
- **Date/Time Pickers:** Native Android date and time selection dialogs
- **Intent Passing:** Data transfer between activities using Intent extras
- **Material Design:** Consistent theming and component usage

## Testing
- **Unit Tests:** JUnit 4 for unit testing
- **Instrumentation Tests:** Espresso for UI testing
- Run tests: Run → Run 'All Tests' (Ctrl+Shift+F10)

## APK Generation
- **Debug APK:** Build → Build Bundle(s)/APK(s) → Build APK(s)
- **Release APK:** Configure signing and build release variant

## Future Enhancements
- Database integration for appointment persistence
- User authentication and profiles
- Push notifications for reminders
- Calendar integration
- Multiple language support
- Dark mode support

## License
This project is developed as part of the Mobile Application Development course curriculum.

## Contact
For any queries regarding this project, please contact:
- **Student:** Hassaam Shahid (2023-CS-79)
- **Instructor:** Rabeeya Saleem