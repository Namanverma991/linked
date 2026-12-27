# Linked — Android Action Links

A deployable starter for a shareable HTTPS link that opens an Android app via verified Android App Links, with a static web fallback landing page.

The included `demo` task is harmless: the Android app displays the requested task and requires an explicit user tap before running an allowlisted action.

## Repository Layout

- [`linked/android/`](linked/android/) — Kotlin / AndroidX / Material 3 Android app (`MainActivity`, `LinkTask`, `SafeActionRunner`, unit tests)
- [`linked/web/`](linked/web/) — Static HTML/CSS/JS fallback landing page, `vercel.json`, and `.well-known/assetlinks.json`
- [`linked/README.md`](linked/README.md) — Detailed setup, Android build, Vercel deployment, and release checklist
- [`linked/PROJECT_TREE.md`](linked/PROJECT_TREE.md) — Full file tree and component architecture

## Quick Start

### Android
1. Open `linked/android/` in Android Studio (JDK 17).
2. Replace `com.example.linked` with your application ID if needed.
3. Build debug APK:
   ```bash
   cd linked/android
   ./gradlew assembleDebug
   ```
   Optionally pass your App Link host: `-PlinkHost=links.example.com`.

### Web (Vercel)
1. Update `linked/web/.well-known/assetlinks.json` with your Android package name and release SHA-256 signing certificate fingerprint.
2. Deploy `linked/web/` to Vercel:
   ```bash
   cd linked/web
   npx vercel
   ```
