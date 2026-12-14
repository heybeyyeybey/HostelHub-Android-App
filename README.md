# HostelHub - Smart Hostel Management Android Application

**HostelHub** is a student residence companion and management Android application built for Mobile Application Development (Assignments 2, 3 & 4). The application provides a modern, intuitive, student-friendly interface for managing room information, submitting and tracking complaints, viewing official hostel notices, checking weekly mess menus and dining schedules, accessing user profile details, and interacting with live online web services and local SQLite storage.

---

## 🛠️ Technology Stack
- **Language:** Java (JDK 11)
- **UI Architecture:** Native Android XML Layouts & Material Design Components
- **Framework:** Android SDK (minSdk: 24, targetSdk: 36)
- **Offline Storage & Database:**
  - `SharedPreferences` (`SessionManager.java`) for persistent user login sessions and app preferences.
  - `SQLite` via `SQLiteOpenHelper` (`DatabaseHelper.java`) for local database storage of hostel complaints.
- **Networking & Web Services:**
  - **Retrofit 2** (`2.11.0`) + **Gson Converter** (`2.11.0`) for REST API web services integration.
  - `NetworkUtils` (`ConnectivityManager`) for real-time network state detection and offline/online syncing.
- **Embedded Web Engine:**
  - `WebView` (`WebViewActivity.java`) with `WebViewClient`, `WebChromeClient`, progress indicator, custom error handling, and web page history back navigation.
- **UI Components:**
  - `ConstraintLayout`, `LinearLayout`, `GridLayout`, `CardView`
  - `RecyclerView` + Custom Adapters (`ComplaintAdapter`, `NoticeAdapter`, `MessAdapter`)
  - `ViewPager2` + `TabLayout` (`TabPagerAdapter`)
  - `DrawerLayout` + `NavigationView` + `Toolbar`
- **Menu Systems:**
  - **Options Menu:** Profile, Settings, About, Hostel Website, Logout.
  - **Context Menu:** Long-press complaint items (View, Edit, Delete).
  - **Popup Menu:** 3-dot button on complaint items (View, Edit, Delete).

---

## 💾 Assignment 4 Features (Detailed)

### 1. Offline Support (`SharedPreferences` + `SQLiteOpenHelper` + Sync)
- **Session Management (`SessionManager.java`):**
  - Saves active student login sessions, user credentials, room details, push notification preferences, dark theme settings, and configurable website URL in `SharedPreferences`.
  - Enables persistent login state across app restarts.
- **SQLite Database (`DatabaseHelper.java`):**
  - Implements `SQLiteOpenHelper` with database `hostelhub.db` and table `complaints`.
  - **Table Schema:**
    - `id` (INTEGER PRIMARY KEY)
    - `title` (TEXT)
    - `description` (TEXT)
    - `category` (TEXT)
    - `date` (TEXT)
    - `status` (TEXT: Pending, In Progress, Resolved)
    - `priority` (TEXT: High, Medium, Low)
    - `student_name` (TEXT)
    - `room_no` (TEXT)
    - `is_synced` (INTEGER: 0 = local unsynced, 1 = synced with REST API)
  - Loads saved complaints directly from SQLite database on application startup.
  - All Add, Edit, and Delete operations perform immediate CRUD operations on the local SQLite database.
- **Offline-First Synchronization:**
  - When internet is unavailable, complaints are safely saved locally in SQLite without data loss.
  - When internet connectivity is restored, `ApiClient.syncOfflineComplaints()` automatically uploads pending unsynced complaints (`is_synced = 0`) to the online REST API and updates their status to `is_synced = 1` in SQLite upon HTTP 200/201 success response.

---

### 2. Web Services and Postman API Testing (Retrofit 2 + Gson)
- **REST API Integration (`ApiClient.java` & `ApiService.java`):**
  - Integrated Retrofit 2 networking library with Gson Serialization/Deserialization.
  - **Configurable Base URL:** `https://jsonplaceholder.typicode.com/`
- **GET Online Notices / Information:**
  - `GET /posts`: Retrieves live online notices or announcements from the REST API endpoint and dynamically updates `NoticesFragment`.
- **POST Complaint Submission:**
  - `POST /posts`: Submits new hostel complaints to the web service REST endpoint with JSON request payload containing title, description/body, student ID, category, and priority.
- **Connectivity & Error Handling:**
  - Handles network timeouts, 4xx/5xx HTTP server errors, and offline states gracefully without crashing or faking server success.

#### 📮 Postman API Testing Guide
You can test the exact REST endpoints used by HostelHub in Postman:

##### Request 1: GET Online Notices / Hostel Info
- **HTTP Method:** `GET`
- **Endpoint URL:** `https://jsonplaceholder.typicode.com/posts`
- **Headers:** `Accept: application/json`
- **Expected Response Code:** `200 OK`
- **Sample Response Body:**
  ```json
  [
    {
      "userId": 1,
      "id": 1,
      "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
      "body": "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nnostrum rerum est autem sunt rem eveniet architecto"
    }
  ]
  ```

##### Request 2: POST Submit New Complaint
- **HTTP Method:** `POST`
- **Endpoint URL:** `https://jsonplaceholder.typicode.com/posts`
- **Headers:**
  - `Content-Type: application/json`
  - `Accept: application/json`
- **Sample Request Body:**
  ```json
  {
    "title": "Air Conditioner Not Cooling",
    "body": "The split AC unit in Room B-302 is blowing warm air since yesterday afternoon.",
    "userId": 105,
    "category": "Electrical / Maintenance",
    "priority": "High"
  }
  ```
- **Expected Response Code:** `201 Created`
- **Sample Response Body:**
  ```json
  {
    "title": "Air Conditioner Not Cooling",
    "body": "The split AC unit in Room B-302 is blowing warm air since yesterday afternoon.",
    "userId": 105,
    "category": "Electrical / Maintenance",
    "priority": "High",
    "id": 101
  }
  ```

---

### 3. WebView Portal (`WebViewActivity.java`)
- **Hostel Student Web Portal:**
  - Embedded in-app browser opening official hostel portal web pages.
  - Accessible via the **Hostel Portal** card on the main dashboard, Options Menu, or Navigation Drawer.
- **Technical Capabilities:**
  - **Permissions:** `<uses-permission android:name="android.permission.INTERNET" />` and `ACCESS_NETWORK_STATE` declared in `AndroidManifest.xml`.
  - **WebSettings:** JavaScript enabled (`setJavaScriptEnabled(true)`), DOM storage enabled (`setDomStorageEnabled(true)`), wide viewport & zoom control.
  - **Progress Indicator:** Top horizontal `ProgressBar` tracking page loading progress (`WebChromeClient`).
  - **Error Handling:** Custom `WebViewClient` intercepting `onReceivedError` to display a user-friendly error layout with a **Retry** button when offline or when page loading fails.
  - **Back Navigation:** Implements `OnBackPressedCallback` to navigate back in web browser history (`webView.canGoBack()`) before finishing the Activity.
  - **Configurable URL:** Configurable via `SessionManager` or string resource `config_hostel_website_url`.

---

## 📁 Project Architecture & Directory Structure

```text
com.example.hostelhub/
├── activities/
│   ├── SplashActivity.java          # Launch splash screen & auto-login check
│   ├── LoginActivity.java           # User login authentication
│   ├── RegisterActivity.java        # New student registration
│   ├── ForgotPasswordActivity.java  # Email recovery simulation
│   ├── ResetPasswordActivity.java   # Password update screen
│   ├── MainActivity.java            # Dashboard, Drawer, Options Menu, Tabs, Sync trigger
│   ├── RoomActivity.java            # Room details & amenities
│   ├── ScheduleActivity.java        # Hostel gate & facility hours
│   ├── ProfileActivity.java         # User profile info & logout
│   ├── SettingsActivity.java        # App settings & preferences
│   ├── AboutActivity.java           # App assignment details
│   └── WebViewActivity.java         # [NEW] Embedded WebView portal with error handling & progress
├── adapters/
│   ├── ComplaintAdapter.java        # Custom RecyclerView adapter for complaints
│   ├── NoticeAdapter.java           # Custom RecyclerView adapter for notices
│   ├── MessAdapter.java             # Custom RecyclerView adapter for mess menu
│   └── TabPagerAdapter.java         # FragmentStateAdapter for ViewPager2 tabs
├── data/
│   ├── DataManager.java             # Main data orchestrator
│   ├── DatabaseHelper.java          # [NEW] SQLiteOpenHelper for local complaint CRUD & sync status
│   └── SessionManager.java          # [NEW] SharedPreferences manager for login sessions & preferences
├── fragments/
│   ├── NoticesFragment.java         # Notices fragment with Retrofit GET integration
│   ├── ComplaintsFragment.java      # Complaints list with SQLite CRUD & REST API POST
│   └── MessFragment.java            # Weekly mess menu fragment
├── models/
│   ├── User.java                    # User model
│   ├── Complaint.java               # Complaint model
│   ├── Notice.java                  # Notice model
│   └── MessItem.java                # Mess menu item model
├── network/                         # [NEW] Web Services package
│   ├── ApiClient.java               # Retrofit singleton & background sync engine
│   ├── ApiService.java              # Retrofit GET/POST interface definition
│   ├── ComplaintApiRequest.java     # POST request payload DTO
│   ├── ComplaintApiResponse.java    # POST response DTO
│   └── NoticeApiResponse.java       # GET response DTO
└── utils/                           # [NEW] Utilities package
    └── NetworkUtils.java            # Real-time internet connectivity manager
```

---

## 📷 Screenshots Recommended for Assignment Submission

For your instructor's report, capture the following screenshots from the running app / Postman:

1. **Offline & SQLite Storage:**
   - **Screenshot 1:** Main Dashboard showing initial complaints loaded from SQLite.
   - **Screenshot 2:** "Raise New Complaint" dialog & Toast notification confirming local SQLite saving.
   - **Screenshot 3:** Device in Airplane Mode adding a complaint (showing offline Toast confirmation).
2. **Web Services & Postman Testing:**
   - **Screenshot 4:** Notices tab displaying online notices fetched via Retrofit `GET` API.
   - **Screenshot 5:** Postman `GET https://jsonplaceholder.typicode.com/posts` request & `200 OK` response.
   - **Screenshot 6:** Postman `POST https://jsonplaceholder.typicode.com/posts` request payload & `201 Created` response.
3. **WebView Portal:**
   - **Screenshot 7:** Main Dashboard showing the **Hostel Portal** card.
   - **Screenshot 8:** `WebViewActivity` loading website with top progress bar.
   - **Screenshot 9:** `WebViewActivity` offline error screen showing the Retry button.

---

## 💻 How to Run & Demonstrate to Teacher

1. Open project in Android Studio and run `./gradlew assembleDebug` or click **Run 'app'**.
2. **Demonstrate Session Persistence:** Login once, close app, reopen — automatically bypasses Login screen.
3. **Demonstrate SQLite CRUD & Offline Support:** Add a complaint while Airplane mode is ON. It saves locally to SQLite. Turn Airplane mode OFF, tap refresh or add another complaint — notice auto-sync with REST API.
4. **Demonstrate Web Services:** Open Notices tab — observe live online notices fetched via Retrofit `GET`. Show Postman API test requests.
5. **Demonstrate WebView:** Tap **Hostel Portal** card on Dashboard — opens embedded web browser with progress bar, back navigation, and error handling.
