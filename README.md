# NU Ordering System — Project Setup & Activity Report

## 1. Project Setup
I opened Android Studio, selected **Empty Views Activity**, and created a new project named **NUorderingsystem** using **Java** with Minimum SDK **API 24 (Android 7.0)**.

---

## 2. User Interface Design (`activity_main.xml`)
I designed the login screen in `res/layout/activity_main.xml`:
- **ScrollView & LinearLayout**: Wrapped the UI in a scrollable vertical container with centered layout gravity.
- **Header**: Added an `ImageView` for the NU Logo (`@drawable/nu_logo`), a bold title ("NU Ordering System" in `#09275F`), and a subtitle ("Welcome! Please login to continue." in `#555555`).
- **Input Fields**: Added `EditText` controls for Username and Password (`inputType="textPassword"`) with `#000000` text and `#555555` placeholder hints.
- **Login Button**: Created a capsule-shaped `MaterialButton` (`#08265F`) with white bold text ("LOGIN") and `app:cornerRadius="24dp"`.

---

## 3. Custom Button Shape (`rounded_button.xml`)
I created `res/drawable/rounded_button.xml` using a `<shape>` with `#08265F` solid background and `24dp` corner radius for rounded UI elements.

---

## 4. Activity Logic & Event Handling (`MainActivity.java`)
In `MainActivity.java`:
- Inflated the layout with `setContentView(R.layout.activity_main)` and referenced controls using `findViewById()`.
- Attached a `View.OnClickListener` to the Login button.
- Added input validation: displays a Toast (`"Please enter your username and password."`) if empty, or a Toast (`"Login interface is ready."`) when submitted.

---

## 5. Manifest & App Icon Configuration (`AndroidManifest.xml`)
In `AndroidManifest.xml`:
- Set `android:theme="@style/Theme.NUorderingsystem"` for Material 3 styling.
- Set `android:icon="@drawable/nu_logo"` and `android:roundIcon="@drawable/nu_logo"` so the NU Logo appears on the Android launcher screen.
- Registered `MainActivity` with `MAIN` and `LAUNCHER` intent filters.

---

## 6. Testing & Execution
I compiled and deployed the app on an Android Emulator:
- Confirmed the NU Logo icon displays on the device home screen.
- Verified the rounded button layout, colors, and text inputs render cleanly.
- Tested form validation Toasts when pressing the **LOGIN** button.
