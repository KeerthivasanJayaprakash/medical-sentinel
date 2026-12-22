# Medical Sentinel Kotlin Android MVP

This is a beginner-friendly native Android app for the medication-safety problem statement. It includes Firebase authentication and persistence, image/PDF OCR, confirmation before saving, risk analysis, medication history, and clinician review.

## Flow

1. Register or sign in.
2. Upload an image or PDF prescription, or use **Use demo extraction** for the stable hackathon demo.
3. ML Kit extracts prescription text.
4. Review and correct extracted medicine rows.
5. Confirm medicines and run duplicate, allergy, interaction, and antibiotic-use analysis.
6. Save the confirmed medication history and risk alerts to Firebase.
7. Open Clinician to review the authenticated patient record.

## Open in Android Studio

1. Install Android Studio Koala or newer.
2. Open this folder as an existing Gradle project.
3. Let Gradle sync.
4. Run on an Android emulator or physical Android phone.

## Firebase setup

1. Create or open the Firebase project `medicalsentinel-a33a0`.
2. Add an Android app with package name `com.medical.sentinel`.
3. Download `google-services.json`.
4. Copy it into `app/google-services.json`.
5. Enable Email/Password Authentication and Realtime Database.
6. Add authenticated-user database rules from the web project, adapting paths for the app.

The included `FirebaseRepository` persists patient profiles, medications, and alerts in Realtime Database. `google-services.json` is not in this repository (see `google-services.json.example`). Add the real Android file before Firebase login and persistence can work.

## OCR implementation note

ML Kit Text Recognition is included in `app/build.gradle.kts`. Image files are read with `InputImage.fromFilePath`. PDF files use Android `PdfRenderer` to render the first page as a bitmap before OCR. The parser maps recognized lines to the `Medication` model, and the review screen requires confirmation before saving. The demo button is included so the seven-hour presentation remains reliable if OCR is slow or the image is unclear.

This is a screening prototype. It does not diagnose, prescribe, or prove antibiotic resistance. A licensed clinician must review alerts.
