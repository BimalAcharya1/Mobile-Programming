# Lab 1 - Layouts and Widgets

One Android Studio project (Java, minSdk 24, compileSdk 34). Open the `lab1` folder and run the app. The main menu opens each question:

| Button | Question | Screen |
|---|---|---|
| Q1 Relative | Login form using RelativeLayout | LoginActivity (activity_login_relative.xml) |
| Q1 Absolute | Login form using AbsoluteLayout | LoginActivity (activity_login_absolute.xml) |
| Q1 Constraint | Login form using ConstraintLayout | LoginActivity (activity_login_constraint.xml) |
| Q2 | Student data using TableLayout | TableActivity (activity_table.xml) |
| Q3 | Calculator with two EditTexts, an Add button, and a TextView | CalculatorActivity |

Notes:
- AbsoluteLayout is deprecated by Android. Android Studio shows a warning for it, but the layout still works.
- Login accepts any non-empty username and password and shows a welcome message.
- Q2 sample data follows the lab sheet: roll numbers 101, 102, 104 with their names and addresses. The sheet shows "geeta" in lowercase; the app shows "Geeta".
