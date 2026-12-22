# Medical Sentinel

A medication-safety prototype with an Android app and a website that use the same Firebase project.

| Folder | What it is |
|---|---|
| `android/` | Kotlin and Jetpack Compose app: reads prescriptions, checks medicine risks, keeps history |
| `web/` | Website: sign in, health dashboard, prescription upload |

## Add your Firebase config

The real config files are not in this repository. Copy the examples and fill in your own values from the Firebase console:

```
cp web/firebase-config.example.js web/firebase-config.js
cp android/app/google-services.json.example android/app/google-services.json
```

## Run the Android app

Open the `android` folder in Android Studio, let Gradle sync, then run it. See `android/README.md` and `android/BUILDING_APK.md`.

## Run the website

```
cd web
python -m http.server 5500
```

Then open http://localhost:5500. Prescription upload also needs the analysis server at `http://localhost:8000`, which is not in this repository.

## Known issues

- Web: sign in does not check the password, and the dashboard falls back to a shared demo user.
- Web: a new profile may not save before the page changes.
- Android: new medicines are not checked against saved history.
- Android: the repeated-antibiotic alert appears after any saved medicine.
- Android: dose frequency can be misread, and unknown medicines are not flagged as unchecked.
- The website and the app store medicines in different database paths.

This is a screening prototype. It does not diagnose or prescribe. A licensed clinician must review alerts.
