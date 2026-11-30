
# MediMap Ireland

## Mobile Application Development — CA1

- **Student:** Lovely Gregorio
- **Programme:** Higher Diploma in Computer Science
- **Institution:** South East Technological University (SETU)
- **Release:** v1.0.0
- **Platform:** Android (Kotlin)

## 1. Project Overview

MediMap Ireland is a native Android application designed to help users discover, explore and manage healthcare facilities across Ireland.

Users can browse hospitals, pharmacies, dental clinics and other healthcare facilities, search for healthcare services, apply combined filters and explore facility locations using Google Maps.

The project was inspired by my professional healthcare background and interest in healthcare technology and software development.

Rather than simply displaying placemarks on a map, the application extends the concepts introduced in the module's Placemark laboratory exercises to provide a more interactive, healthcare-specific experience.

## 2. Application Features

- User registration, login and logout with form validation.
- Salted PBKDF2 password hashing and persistent local login sessions.
- Create, read, update and delete (CRUD) healthcare facility records.
- Search by facility name, description or healthcare services.
- Combined filters by county, facility type and ownership.
- Google Maps location selection and draggable markers.
- Current device location integration.
- Custom map information windows with facility photographs and details.
- Gallery image selection and camera capture.
- Image loading and previews using Picasso.
- Navigation drawer, Toolbar Up and system Back navigation.
- Android SplashScreen API.
- Unified JSON persistence.
- Automatic one-time sample data import.
- Automated JUnit model testing.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Primary programming language |
| Android Studio | Application development and debugging |
| Android SDK | Native Android functionality |
| XML | User interface layouts |
| View Binding | Accessing layout components |
| Material Components | User interface design |
| RecyclerView | Healthcare facility lists |
| Picasso | Image loading and display |
| Google Maps SDK | Interactive maps and facility markers |
| Google Play Services Location | Current device location |
| Gson | JSON serialisation and deserialisation |
| SharedPreferences | Local session management |
| Activity Result API | Image selection and activity results |
| Android SplashScreen API | Application launch screen |
| JUnit | Automated unit testing |
| Gradle | Build and dependency management |
| Git and GitHub | Version control and repository management |

## 4. Application Architecture and Code Foundation

The Placemark laboratory exercises and teaching materials provided throughout the SETU Mobile Application Development module were the primary source and foundation of the application's code and architecture.

The laboratory implementations were adapted and extended to meet the healthcare-specific requirements of MediMap Ireland.

The application follows a modular, store-based architecture.

| Package | Responsibility |
|---|---|
| `activities` | Application screens and user interactions |
| `adapters` | RecyclerView and custom map information windows |
| `models` | Data models, store interfaces, persistence and sample data |
| `helpers` | File handling, image storage, password hashing and sessions |
| `main` | Application initialisation and shared stores |

The `HealthcareFacilityStore` and `UserStore` interfaces separate storage operations from application screens.

`MediMapJSONStore` manages persistent application data, while `HealthcareFacilityMemStore` supports in-memory storage and model testing.

Additional functionality was developed to extend the original laboratory implementations, including healthcare-specific search and filtering, authentication, unified JSON storage, sample data import and custom map information windows.

## 5. Data Persistence

Users and healthcare facilities are stored together in `medimap.json` using Gson.

The application supports migration from the earlier separate user and facility JSON stores.

Photographs are copied into internal application storage and referenced using file paths. SharedPreferences is used to maintain the current login session.

Facility records remain available after closing and restarting the application.

## 6. Sample Healthcare Facilities

The application includes 11 predefined demonstration facilities with descriptions, healthcare services, coordinates and bundled photographs.

| Facility | County | Type |
|---|---|---|
| Beacon Hospital | Dublin | Hospital |
| Blackrock Clinic | Dublin | Hospital |
| Boots Pharmacy | Dublin | Pharmacy |
| McCabes Pharmacy | Dublin | Pharmacy |
| Smiles Dental | Dublin | Dental Clinic |
| St James's Hospital | Dublin | Hospital |
| St Vincent's University Hospital | Dublin | Hospital |
| Tallaght University Hospital | Dublin | Hospital |
| Truly Dental | Dublin | Dental Clinic |
| Cork University Hospital | Cork | Hospital |
| University Hospital Galway | Galway | Hospital |

Sample records are imported once, preserving existing users and facilities. The import checks facility names to avoid duplicates and assigns unique IDs.

Sample records can be edited and deleted using normal CRUD operations.

Deletion persistence was tested by restarting the application and confirming that a deleted sample facility did not reappear.

Facility information and coordinates are illustrative and do not represent an independently verified healthcare directory.

## 7. Application Screenshots

Application screenshots demonstrate:

- Registration and login
- Splash screen and home screen
- Navigation drawer
- Healthcare facility creation and editing
- Gallery image selection and camera capture
- Location selection
- Healthcare facility lists
- Search and combined filtering
- Google Maps integration
- Custom map information windows
- Automated unit testing results

[View All Application Screenshots](screenshots/)

## 8. Application Demonstration

The CA1 video presentation provides an overview and practical demonstration of MediMap Ireland.
[Watch the MediMap Ireland CA1 Video Presentation](https://youtu.be/Iq7lbwNVGm0)

The presentation covers:

- Project background and objectives
- Application features and technologies
- User registration and authentication
- Healthcare facility management
- Search and combined filtering
- Image handling
- Google Maps integration
- Data persistence
- Automated unit testing
- Git and version control
- AI usage and acknowledgements
- Potential future enhancements

The demonstration highlights how the original Placemark laboratory exercises were adapted and extended into a healthcare-specific Android application.

## 9. Installation and Configuration

### Requirements

- Android Studio
- Required Android SDK (compile SDK 37)
- Android device or emulator running Android 11 (API 30) or later
- Google Play services
- Internet access
- Valid Google Maps API key

### Installation

Clone the repository:

```bash
git clone https://github.com/lovelygregorio/MediMapIreland.git
```

Open the project in Android Studio and synchronise Gradle.

Add your own Google Maps API key to the root `local.properties` file:

```properties
MAPS_API_KEY=YOUR_API_KEY
```

Enable Maps SDK for Android in Google Cloud, configure billing as required and apply appropriate API and Android application restrictions.

Do not commit `local.properties` or your API key to GitHub.

Select a compatible Android device or emulator and click Run.

Register a local account to access the application. Sample healthcare facilities are imported automatically when required.

## 10. Automated Unit Testing

Eight custom JUnit tests were implemented to validate the healthcare facility in-memory store:

- `testEmptyStore`
- `testCreateFacility`
- `testFindAllFacilities`
- `testUpdateFacility`
- `testUpdateFacilityImage`
- `testDeleteFacility`
- `testUniqueFacilityIds`
- `testDeletePreservesOtherFacilities`

During development, a failing image update test identified a missing image path assignment in the in-memory store. This was corrected and the tests were rerun successfully.

### Running the Tests

On Windows:

```powershell
.\gradlew.bat testDebugUnitTest --rerun-tasks
```

On macOS or Linux:

```bash
./gradlew testDebugUnitTest --rerun-tasks
```

The HTML test report is available at:

`app/build/reports/tests/testDebugUnitTest/index.html`

### Final Test Results — 30 November 2026

| Metric | Result |
|---|---|
| Total tests | 9 |
| Custom model tests | 8 |
| Default example test | 1 |
| Passed | 9 |
| Failures | 0 |
| Skipped | 0 |
| Duration | 1.517 seconds |
| Test success rate | 100% |

**BUILD SUCCESSFUL**

![Unit Testing Results](screenshots/testdebug.png)

These results represent a 100% test pass rate, not 100% code coverage.

Automated tests focus on in-memory model behaviour rather than comprehensive UI, authentication, JSON persistence or Google Maps integration testing.

## 11. Git and Version Control

A feature-based branching approach was used throughout development.

Individual features were developed on separate branches and integrated into the `master` branch.

Feature branches include:

- `feature/crud`
- `feature/json-persistence`
- `feature/dropdown-menus`
- `feature/search-filtering`
- `feature/google-maps`
- `feature/facilities-map`
- `feature/authentication`
- `feature/unified-json`
- `feature/image-support`
- `feature/map-info-window`
- `feature/advanced-navigation`
- `feature/splash-screen`
- `feature/unit-testing`
- `feature/sample-data`

Incremental commits were used to document development progress, feature implementation, bug fixes, testing and documentation.

### CA1 Version

- **Version:** v1.0.0
- **Date:** 30 November 2026
- **Main branch:** `master`
- **Status:** Completed, tagged and pushed to GitHub

[View GitHub Repository](https://github.com/lovelygregorio/MediMapIreland)

[View Version v1.0.0](https://github.com/lovelygregorio/MediMapIreland/tree/v1.0.0)

## 12. Known Limitations

- Authentication and data storage are local, with no cloud synchronisation.
- Healthcare facility records are shared between locally registered users.
- Role-based access control is not implemented.
- Sample healthcare facility information is illustrative and not updated in real time.
- Google Maps requires internet access and valid API configuration.
- Camera capture uses preview-sized photographs.
- Intermittent emulator responsiveness issues were observed during map testing and demonstration.
- Automated tests focus primarily on in-memory model functionality.

MediMap Ireland is an academic prototype and is not intended to provide medical advice, emergency guidance or verified healthcare facility information.

## 13. Future Enhancements — CA2

Potential enhancements include:

- Firebase Authentication
- Google Sign-In
- Cloud database and image storage
- MVVM architecture
- Bottom navigation
- Improved Material Design 3 styling
- Dark mode
- Distance-based facility searching
- Sorting and swipe gestures
- Improved image caching and performance
- Expanded healthcare facility information
- Expanded automated unit and UI testing

These enhancements are proposed for future development and are not part of the current CA1 implementation.

## 14. Learning Outcomes

This project strengthened my understanding of:

- Kotlin and native Android application development
- Android activities and navigation
- Data models, interfaces and modular architecture
- JSON persistence and data migration
- Local authentication and session management
- RecyclerView and custom adapters
- Google Maps and location services
- Image selection, capture and storage
- Automated unit testing and debugging
- Git branching and version control

The project provided practical experience in adapting and integrating individual laboratory exercises into a functional healthcare directory application.

It also allowed me to combine my professional healthcare experience with the software development concepts introduced throughout the module.

## 15. Code Sources and AI Usage Acknowledgement

### Primary Code Source

The SETU Mobile Application Development lecture materials and Placemark laboratory exercises were the primary source of code, architectural patterns and implementation techniques used throughout this project.

The laboratory code was adapted, extended and integrated to support the healthcare-specific functionality of MediMap Ireland.

### AI-Assisted Development

OpenAI ChatGPT was used as a supplementary development support tool for:

- Project planning and feature development
- Programming explanations and code examples
- Adapting and extending laboratory implementations
- Implementation assistance for additional functionality
- Debugging and troubleshooting
- Unit testing guidance
- Git and version control workflows
- README and project documentation

AI-assisted suggestions and code were reviewed, adapted, integrated, compiled and tested in Android Studio during development.

The Placemark laboratory exercises remained the primary technical foundation of the application.

## 16. References and Acknowledgements

### Primary Learning Resources

- SETU Mobile Application Development lecture materials.
- SETU Mobile Application Development Placemark laboratory exercises.

### Additional Technical Resources

- [Android Developers](https://developer.android.com/)
- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
- [Google Maps SDK for Android](https://developers.google.com/maps/documentation/android-sdk)
- [Material Design](https://m3.material.io/)
- [Gson](https://github.com/google/gson)
- [Picasso](https://square.github.io/picasso/)
- [JUnit](https://junit.org/junit4/)
- [Git](https://git-scm.com/doc)
- [GitHub Documentation](https://docs.github.com/)
- [OpenAI ChatGPT](https://chatgpt.com/)

### Image Acknowledgements

Third-party healthcare facility photographs are included for academic demonstration purposes.


---

**MediMap Ireland — Connecting People with Healthcare Facilities.**
