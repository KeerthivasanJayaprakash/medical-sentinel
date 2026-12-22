# Exporting the APK without build errors

## Fastest debug APK

1. Open the `MedicalSentinel-Kotlin` folder in Android Studio.
2. Wait for Gradle sync to finish.
3. Select **Build → Make Project**.
4. Select **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. The APK will be at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

The project no longer requires the Google Services Gradle plugin when the included placeholder Firebase file is present. This prevents the common `google-services.json is missing` or invalid-client error during the first APK build.

## Firebase-enabled APK

Before running authentication or database persistence:

1. In Firebase Console, open the `medicalsentinel-a33a0` project.
2. Add an Android app with package name:

```text
com.medical.sentinel
```

3. Download the real `google-services.json`.
4. Replace:

```text
app/google-services.json
```

5. Sync Gradle again.
6. Build the APK using the same menu.

The Gradle file automatically enables the Google Services plugin only when the replacement file is real. Do not rename the file and do not put it in the project root; it belongs inside the `app` folder.

## If Android Studio still shows an old error

Use **File → Invalidate Caches / Restart**, then:

1. Close Android Studio.
2. Delete the project `.gradle` folder if it exists.
3. Reopen the project.
4. Select **Sync Project with Gradle Files**.
5. Build again.

## Expected requirements

- Android Studio Koala or newer
- JDK 17 selected in Android Studio
- Android SDK 35 installed
- Internet connection for the first Gradle sync

The APK can be built without Firebase credentials, but login and Firebase persistence require the real Android Firebase configuration file.

## Not responding / app closing fix

Prescription PDF rendering and image preparation now run on a background executor instead of the Android main thread. The screen shows a progress bar and disables the upload buttons while OCR is running. This prevents large prescription files from blocking the UI and prevents repeated OCR launches.

If the app still closes on a device, capture the first red `FATAL EXCEPTION` line from **Logcat**. The exact exception is required to diagnose device-specific problems; do not repeatedly reinstall without checking Logcat.
