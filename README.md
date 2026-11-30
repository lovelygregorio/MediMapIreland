# MediMap Ireland

## Mobile Application Development — CA1

- **Student:** Lovely Gregorio
- **Programme:** Higher Diploma in Computer Science
- **Institution:** South East Technological University (SETU)
- **Release target:** v1.0.0
- **Platform:** Android (Kotlin)

## 1. Project Overview

MediMap Ireland is a native Android application that allows users to discover, record and manage healthcare facilities across Ireland. Users can browse hospitals, pharmacies, dental clinics and other healthcare facilities, search for services, apply filters and explore locations using Google Maps.

The project was inspired by my professional healthcare background and interest in healthcare technology and software development.

## 2. Application Features

- User registration, login and logout with form validation.
- Salted PBKDF2 password hashing and persistent local login sessions.
- Create, read, update and delete healthcare facility records.
- Search by facility name, description or healthcare services.
- Combined filters by county, facility type and ownership.
- Google Maps location selection, draggable markers and current device location.
- Custom map information windows with facility photographs and details.
- Gallery image selection and camera capture.
- Navigation drawer, toolbar Up navigation and system Back navigation.
- Android SplashScreen API.
- Unified JSON persistence and automatic one-time sample data import.
- Automated JUnit model testing.


## 3. Technologies Used

Kotlin, Android Studio, Android SDK, XML layouts, View Binding, Material Components, RecyclerView, Google Maps SDK for Android, Google Play Services Location, Gson, SharedPreferences, Activity Result API, Android SplashScreen API, JUnit, Gradle, Git and GitHub.

## 4. Application Architecture

The application follows a modular, store-based architecture inspired by the module's Placemark laboratory exercises.

| Package | Responsibility |
|---|---|
| `activities` | Application screens and user interactions |
| `adapters` | RecyclerView and custom map information windows |
| `models` | Data models, store interfaces, persistence and sample data |
| `helpers` | File handling, image storage, password hashing and sessions |
| `main` | Application initialisation and shared stores |

The `HealthcareFacilityStore` and `UserStore` interfaces separate storage operations from application screens. `MediMapJSONStore` manages persistent application data, while `HealthcareFacilityMemStore` supports in-memory model testing.

## 5. Data Persistence

Users and healthcare facilities are stored together in `medimap.json` using Gson. The application supports migration from the earlier separate user and facility JSON stores.

Photographs are copied into internal application storage and referenced by file paths. SharedPreferences stores the current login session.

## 6. Sample Healthcare Facilities

The application includes 11 predefined demonstration facilities with descriptions, services, coordinates and bundled photographs:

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

Sample records are imported once, preserving existing users and facilities. The import checks facility names to avoid duplicates and assigns unique IDs. Sample records can be edited and deleted using normal CRUD operations. Deletion persistence was tested by restarting the application and confirming that a deleted sample facility did not reappear.

Facility details and coordinates are illustrative and are not an independently verified healthcare directory.

## 7. Application Screenshots

Screenshots demonstrate authentication, the home screen, navigation drawer, facility creation, image and location selection, facility lists, filtering, Google Maps, custom information windows and automated testing.

[View All Application Screenshots](screenshots/)

## 8. Installation and Configuration

### Requirements

- Android Studio and the required Android SDK (compile SDK 37).
- Android device or emulator running Android 11 (API 30) or later.
- Internet access and a valid Google Maps API key.

Clone the repository:

```bash
git clone https://github.com/lovelygregorio/MediMapIreland.git
```

Open the project in Android Studio and synchronise Gradle. Add your own Google Maps API key to the root `local.properties` file:

```properties
MAPS_API_KEY=YOUR_API_KEY
```

Enable Maps SDK for Android in Google Cloud, configure billing as required and apply appropriate API and Android application restrictions. Do not commit `local.properties` or your API key.

Select a compatible device or emulator with Google Play services and click Run. Register a local account to access the application. Sample facilities are imported automatically when required.

## 9. Automated Unit Testing

Eight custom JUnit tests validate the healthcare facility in-memory store:

- `testEmptyStore`
- `testCreateFacility`
- `testFindAllFacilities`
- `testUpdateFacility`
- `testUpdateFacilityImage`
- `testDeleteFacility`
- `testUniqueFacilityIds`
- `testDeletePreservesOtherFacilities`

During development, a failing image update test identified a missing image path assignment in the in-memory store. This was corrected and the tests were rerun successfully.

Run the tests on Windows:

```powershell
.\gradlew.bat testDebugUnitTest --rerun-tasks
```

The HTML report is available at `app/build/reports/tests/testDebugUnitTest/index.html`.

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
| Success rate | 100% |

**BUILD SUCCESSFUL**

![Unit Testing Results](screenshots/testdebug.png)

These tests cover in-memory model behaviour, not comprehensive automated UI, authentication, JSON persistence or Google Maps integration testing.

## 10. Git and Version Control

A feature-based branching model was used throughout development. Individual features were developed on separate branches and integrated into `master`.

Feature branches include `feature/crud`, `feature/json-persistence`, `feature/dropdown-menus`, `feature/search-filtering`, `feature/google-maps`, `feature/facilities-map`, `feature/authentication`, `feature/unified-json`, `feature/image-support`, `feature/map-info-window`, `feature/advanced-navigation`, `feature/splash-screen`, `feature/unit-testing` and `feature/sample-data`.

The intended CA1 release is `v1.0.0`.

## 11. Known Limitations

- Authentication and data storage are local, with no cloud synchronisation.
- Healthcare facility records are shared between locally registered users.
- No role-based access control is implemented.
- Sample facility information is illustrative and not updated in real time.
- Google Maps requires internet access and valid API configuration.
- Camera capture uses preview-sized photographs.
- Intermittent emulator responsiveness issues were observed during map testing.
- Automated tests focus on in-memory model functionality.

MediMap Ireland is an academic prototype, not a medical advice or emergency guidance service.

## 12. Future Enhancements — CA2

Potential enhancements include Firebase Authentication, Google Sign-In, cloud database and image storage, MVVM architecture, bottom navigation, improved Material Design 3 styling, dark mode, sorting, swipe gestures, image caching and expanded automated testing.

## 13. Learning Outcomes

This project strengthened my understanding of Kotlin, Android activities, data models, interfaces, JSON persistence, authentication, RecyclerView, Google Maps, image handling, automated testing, debugging and Git branching. It provided practical experience integrating individual laboratory exercises into a functional healthcare directory application.

## 14. AI Usage Acknowledgement

OpenAI ChatGPT was used throughout the project for planning, programming explanations, code examples and implementation assistance, debugging, testing guidance, Git workflows and documentation. AI-assisted code was incorporated, adapted, compiled and tested in Android Studio during development.

## 17. References and Acknowledgements

- SETU Mobile Application Development lecture materials and Placemark laboratory exercises.
- [Android Developers](https://developer.android.com/)
- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
- [Google Maps SDK for Android](https://developers.google.com/maps/documentation/android-sdk)
- [Material Design](https://m3.material.io/)
- [Gson](https://github.com/google/gson)
- [JUnit](https://junit.org/junit4/)
- [Git](https://git-scm.com/doc)
- [GitHub Documentation](https://docs.github.com/)
- [OpenAI ChatGPT](https://chatgpt.com/)

### Image Acknowledgements

Third-party facility photographs are included for demonstration. Original image sources and reuse permissions still need to be documented and verified before public redistribution.

---

**MediMap Ireland — Connecting People with Healthcare Facilities.**
