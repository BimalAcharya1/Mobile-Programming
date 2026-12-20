# Lab-6: ListView, GridView, and RecyclerView (Single Combined Android Studio Project)

All five questions from **Lab-6 (ListView, GridView and RecyclerView)** are combined into **one single Android Studio project** (`com.example.lab6views`) with a launcher menu (`MainActivity`).

## Included Screens
1. **Q1 — BCA Subjects ListView (`Q1SubjectsActivity`)**
   - Displays 10 BCA subjects using a `ListView` and `ArrayAdapter`.
2. **Q2 — Student ListView + Custom Dialog (`Q2StudentsActivity`)**
   - Displays student names in a `ListView`.
   - Clicking any student opens a **Custom Dialog** showing Roll No., Name, and Address.
3. **Q3 — 10 Fruits GridView (2 Columns) + Toast (`Q3FruitsActivity`)**
   - Displays 10 fruits in a 2-column `GridView` using a custom `BaseAdapter`.
   - Clicking a fruit displays its name in a `Toast`.
   - Uses custom vector drawables (`ic_fruit_*.xml`) so the project compiles and runs out-of-the-box without missing image errors! You can replace them with real PNG/JPG photos in `res/drawable/` anytime.
4. **Q4 — Social Apps GridView + WebView Activity (`Q4AppsActivity` & `WebViewActivity`)**
   - Displays app names and logos (YouTube, Facebook, Twitter/X, Instagram, LinkedIn, GitHub) in a `GridView`.
   - Clicking an item opens its website inside `WebViewActivity` (uses `INTERNET` permission).
5. **Q5 — 5 Employees RecyclerView (`Q5EmployeesActivity`)**
   - Displays ID, Name, Address, and Salary of 5 employees using `RecyclerView` with a custom `EmployeeAdapter` and `ViewHolder`.

## How to Open in Android Studio
1. Extract `Lab6_ListView_GridView_RecyclerView.zip`.
2. Open **Android Studio → Open** and select the extracted folder `Lab6_ListView_GridView_RecyclerView`.
3. Wait for Gradle Sync to finish.
4. Click **Run** on an Emulator or physical Android device.
