# HostelHub - Smart Hostel Management Android Application

**HostelHub** is a student residence companion and management Android application built for Mobile Application Development (Assignments 2 & 3). The application provides a modern, intuitive, student-friendly interface for managing room information, submitting and tracking complaints, viewing official hostel notices, checking weekly mess menus and dining schedules, and accessing user profile details.

---

## 🛠️ Technology Stack
- **Language:** Java (JDK 11)
- **UI Architecture:** Native Android XML Layouts & Material Design Components
- **Framework:** Android SDK (minSdk: 24, targetSdk: 36)
- **UI Components:**
  - `ConstraintLayout`, `LinearLayout`, `GridLayout`, `CardView`
  - `RecyclerView` + Custom Adapters (`ComplaintAdapter`, `NoticeAdapter`, `MessAdapter`)
  - `ViewPager2` + `TabLayout` (`TabPagerAdapter`)
  - `DrawerLayout` + `NavigationView` + `Toolbar`
- **Menu Systems:**
  - **Options Menu:** Available in the top toolbar (Profile, Settings, About, Logout)
  - **Context Menu:** Long-press action on complaint items (View, Edit, Delete)
  - **Popup Menu:** 3-dot overflow button on complaint items (View, Edit, Delete)
- **Data Persistence:** In-memory local runtime `ArrayList` data source (`DataManager` singleton)
- **Zero Third-Party Dependencies:** No Kotlin, Jetpack Compose, Firebase, or external backend required.

---

## 📋 Assignment 2 Features
1. **Splash Screen (`SplashActivity`):**
   - Branded splash layout with HostelHub logo, app tagline, and smooth auto-navigation (or click to proceed) via explicit `Intent` to `LoginActivity`.
2. **Login Screen (`LoginActivity`):**
   - Input fields for Email/Username and Password with validation (non-empty check).
   - Links to Register and Forgot Password screens.
   - Explicit `Intent` to `MainActivity` upon successful credential validation against `DataManager`.
3. **Register Screen (`RegisterActivity`):**
   - Fields for Full Name, Email, Password, Confirm Password, Room Number, and Phone.
   - Comprehensive validation: empty checks, email pattern matching (`Patterns.EMAIL_ADDRESS`), minimum password length (>= 6), password match verification, and email uniqueness check.
   - Registers new user into `DataManager` local list and returns to `LoginActivity`.
4. **Forgot Password Screen (`ForgotPasswordActivity`):**
   - Email input with validation.
   - Verifies registered email address in `DataManager` and navigates via explicit `Intent` to `ResetPasswordActivity`.
5. **Reset Password Screen (`ResetPasswordActivity`):**
   - New Password and Confirm Password inputs with validation.
   - Updates user password in `DataManager` and navigates back to `LoginActivity` with clean back-stack flags.
6. **Main Dashboard (`MainActivity`):**
   - Styled with a **GridLayout** featuring 6 interactive cards:
     - 🏠 **My Room:** Opens `RoomActivity` via explicit Intent.
     - 🛠️ **Complaints:** Switches view to Complaints Tab.
     - 📢 **Notices:** Switches view to Notices Tab.
     - 🍱 **Mess Menu:** Switches view to Mess Menu Tab.
     - ⏰ **Schedule:** Opens `ScheduleActivity` via explicit Intent.
     - 👤 **Profile:** Opens `ProfileActivity` via explicit Intent.
7. **Profile Screen (`ProfileActivity`):**
   - Displays student information (Full Name, Email, Room, Block, Phone, Role).
   - Includes a functional Logout button that clears session state and finishes activities.

---

## 🚀 Assignment 3 Features
1. **RecyclerView + Custom Adapters:**
   - **`ComplaintAdapter`:** Custom `RecyclerView.Adapter` displaying complaints with dynamic status badges (Pending, In Progress, Resolved), priority indicators (High, Medium, Low), room info, and 3-dot overflow menu.
   - **`NoticeAdapter`:** Displays official announcements with category badges, date, and publisher info.
   - **`MessAdapter`:** Displays day-wise dining menus (Breakfast, Lunch, Snacks, Dinner) and meal timings.
2. **Local Data Source (`DataManager`):**
   - Centralized singleton storing in-memory `ArrayList<User>`, `ArrayList<Complaint>`, `ArrayList<Notice>`, and `ArrayList<MessItem>`.
   - Pre-populated with rich mock data for instant testing.
3. **Options Menu (`main_options_menu.xml`):**
   - Integrated into the `MainActivity` Toolbar:
     - **Profile:** Navigates to `ProfileActivity`.
     - **Settings:** Opens `SettingsActivity` with app preference toggles and clear cache option.
     - **About:** Opens `AboutActivity` detailing application features and tech stack.
     - **Logout:** Clears session and returns to `LoginActivity`.
4. **Context Menu (`complaint_context_menu.xml`):**
   - Activated by **long-pressing** any complaint item in the RecyclerView:
     - 👁️ **View Details:** Opens modal dialog with complete complaint information.
     - ✏️ **Edit Complaint:** Opens dialog pre-filled with complaint details for modification.
     - 🗑️ **Delete Complaint:** Confirms and removes complaint from `ArrayList` and updates RecyclerView.
5. **Popup Menu (`complaint_popup_menu.xml`):**
   - Activated by tapping the **3-dot overflow button** on any complaint item card:
     - 👁️ **View Details**
     - ✏️ **Edit Complaint**
     - 🗑️ **Delete Complaint**
6. **Tab Navigation (`TabPagerAdapter`):**
   - `TabLayout` + `ViewPager2` integration with 3 tabs:
     - **Tab 1:** Notices (`NoticesFragment`)
     - **Tab 2:** Complaints (`ComplaintsFragment`)
     - **Tab 3:** Mess Menu (`MessFragment`)
7. **Navigation Drawer (`drawer_menu.xml`):**
   - `DrawerLayout` + `NavigationView` with header (`nav_header_main.xml`) showing logged-in user info:
     - 🏠 Home
     - 🚪 My Room
     - 🛠️ Complaints
     - 📢 Notices
     - 🍱 Mess Menu
     - ⏰ Schedule
     - 👤 Profile
     - 🚪 Logout
8. **Full Complaint CRUD Operations:**
   - **Add Complaint:** Floating Action Button (FAB) opens custom dialog to enter title, description, category, and priority.
   - **Edit Complaint:** Modifies existing complaint details in runtime `ArrayList`.
   - **Delete Complaint:** Prompt confirmation before deleting from `ArrayList` and refreshing UI.

---

## 📁 Package & Project Structure

```text
com.example.hostelhub/
├── activities/
│   ├── SplashActivity.java          # Launch splash screen
│   ├── LoginActivity.java           # User authentication
│   ├── RegisterActivity.java        # New account creation
│   ├── ForgotPasswordActivity.java  # Email recovery simulation
│   ├── ResetPasswordActivity.java   # Password update screen
│   ├── MainActivity.java            # Main Dashboard, Drawer, Options Menu, Tabs
│   ├── RoomActivity.java            # Room details & amenities
│   ├── ScheduleActivity.java        # Hostel gate & facility hours
│   ├── ProfileActivity.java         # User profile info & logout
│   ├── SettingsActivity.java        # App settings & preferences
│   └── AboutActivity.java           # App assignment details
├── adapters/
│   ├── ComplaintAdapter.java        # Custom RecyclerView adapter for complaints
│   ├── NoticeAdapter.java           # Custom RecyclerView adapter for notices
│   ├── MessAdapter.java             # Custom RecyclerView adapter for mess menu
│   └── TabPagerAdapter.java         # FragmentStateAdapter for ViewPager2 tabs
├── data/
│   └── DataManager.java             # In-memory ArrayList singleton data engine
├── fragments/
│   ├── NoticesFragment.java         # Notices list fragment
│   ├── ComplaintsFragment.java      # Complaints list & FAB fragment
│   └── MessFragment.java            # Weekly mess menu fragment
└── models/
    ├── User.java                    # User data model
    ├── Complaint.java               # Complaint data model
    ├── Notice.java                  # Notice data model
    └── MessItem.java                # Mess menu item data model
```

---

## 📱 Navigation Flow

```mermaid
graph TD
    A[SplashActivity] -->|2.5s Delay / Click| B[LoginActivity]
    B -->|Register Link| C[RegisterActivity]
    C -->|Success / Back| B
    B -->|Forgot Password| D[ForgotPasswordActivity]
    D -->|Verify Email| E[ResetPasswordActivity]
    E -->|Reset Success| B
    B -->|Login Success| F[MainActivity]
    
    F -->|Card / Drawer| G[RoomActivity]
    F -->|Card / Drawer| H[ScheduleActivity]
    F -->|Card / Drawer / Options| I[ProfileActivity]
    F -->|Options| J[SettingsActivity]
    F -->|Options| K[AboutActivity]
    
    F -->|Tab 1| L[NoticesFragment]
    F -->|Tab 2| M[ComplaintsFragment]
    F -->|Tab 3| N[MessFragment]
    
    I & J & K & G & H -->|Back Button| F
    F & I -->|Logout| B
```

---

## 💻 How to Run the Project

1. **Prerequisites:**
   - Android Studio (Ladybug 2024.2.1 / 2026.1+ recommended).
   - Android SDK with API 34+ installed.
   - Java Development Kit (JDK 11 or JDK 17).

2. **Opening & Running:**
   - Open Android Studio and choose **Open Project**.
   - Navigate to the project root directory and select `android-login-app-master`.
   - Allow Gradle to sync project dependencies.
   - Select an Android Virtual Device (AVD Emulator) or connect a physical Android device via USB Debugging.
   - Click the **Run 'app'** button (or press `Shift + F10`).

3. **Sample Credentials for Login:**
   - **Email:** `student@hostelhub.com` (or username `alex`)
   - **Password:** `password123`
   - Alternatively, use the **Register** screen to create a new account!

---

## ✅ Final Verification Checklist
- [x] Builds completely without errors (`./gradlew assembleDebug`).
- [x] All layout resources, IDs, vector drawables, menus, and strings properly linked.
- [x] Explicit Intents between all Activities.
- [x] Comprehensive input validation for Login, Register, Forgot & Reset Password.
- [x] Custom `RecyclerView` Adapters for Complaints, Notices, and Mess Menu.
- [x] Options Menu, Context Menu (long-press), and Popup Menu (3-dot button) working.
- [x] ViewPager2 Tabs and Navigation Drawer fully integrated.
- [x] Add, Edit, Delete complaints dynamically updating runtime `ArrayList`.
- [x] Dark mode color palette included in `values-night/colors.xml`.
- [x] Back-stack handling and Logout functionality properly cleared (`FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK`).
- [x] Ready to push to GitHub.
