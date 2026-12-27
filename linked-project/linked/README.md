# Linked — Android Link Automation (Consent-Based)

A deployable starter for a shareable web link that opens an Android app using Android App Links.
This starter is intentionally transparent: the app displays the requested action and requires an
explicit user tap. It does not silently execute shell/ADB commands, collect device data, or run
background commands.

## Stack
- Android: Kotlin, AndroidX, Material 3, Gradle
- Web landing: static HTML/CSS/JS, deployable to Vercel
- App link: HTTPS `/.well-known/assetlinks.json` (replace placeholders)

## Repository layout
See `PROJECT_TREE.md`.

## Build Android
1. Install Android Studio (current stable) and JDK 17.
2. Open `android/` in Android Studio.
3. Replace `com.example.linked` with your own application ID consistently.
4. Set your signing config for release (never commit private keystore credentials).
5. Build: `./gradlew assembleDebug`; release: `./gradlew bundleRelease`.

## Deploy the web link to Vercel
1. Import the `web/` directory as the project root, or deploy it with Vercel CLI:
   `cd web && npx vercel`
2. Add your deployed domain to `android/app/src/main/AndroidManifest.xml` intent filter.
3. Update `web/.well-known/assetlinks.json` with Android package name and SHA-256 signing certificate fingerprint.
4. Deploy again. Verify Android App Links in Android Studio / device settings.

## App Link flow
- `https://YOUR_DOMAIN/action?task=demo` opens the app if installed and domain verification succeeds.
- Otherwise the landing page explains the app and offers an install/open guidance.
- The Android app validates task identifiers against an allowlist and shows a confirmation screen.
- Implement only actions that are transparent, user-authorized, and supported by Android APIs.

## Release checklist
- [ ] Replace package/domain placeholders.
- [ ] Add production signing certificate fingerprint to assetlinks.
- [ ] Review privacy notice and data handling.
- [ ] Test link with app installed and not installed.
- [ ] Test Android versions/device manufacturers you support.
- [ ] Build signed AAB and publish through a trusted distribution channel.
- [ ] Do not add hidden execution, accessibility abuse, device-admin abuse, or unauthorized shell actions.
