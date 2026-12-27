# Linked — Android action links

A deployable starter for a shareable web link that opens an Android app using verified Android App Links.
The current `demo` task is harmless. The app shows the requested task and requires an explicit tap
before an allowlisted action can run. A web page cannot silently run commands on a visitor's device.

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
2. Set the Android App Link host when building, for example `./gradlew assembleDebug -PlinkHost=links.example.com`.
3. Update `web/.well-known/assetlinks.json` with Android package name and SHA-256 signing certificate fingerprint.
4. Deploy again. Verify Android App Links in Android Studio / device settings.

## App Link flow
- `https://YOUR_DOMAIN/action?task=demo` opens the app if installed and domain verification succeeds.
- Otherwise the landing page explains the requested task and offers an app-open link.
- The Android app validates task identifiers against an allowlist and shows a confirmation screen.
- Unknown task IDs are rejected. Add only transparent, user-authorized actions supported by Android APIs.

## Current implementation

- Browser fallback displays the task name for `?task=demo` and rejects unknown task IDs.
- Android handles verified HTTPS links at `/action`, displays a confirmation screen, and runs only the harmless demo response.
- No backend is included. If future work needs commands, implement the operation on a server you control and expose a narrow, authenticated API; never accept shell command text from a link.

## Release checklist
- [ ] Replace the package name if needed and set `linkHost` to your production domain.
- [ ] Add production signing certificate fingerprint to assetlinks.
- [ ] Review privacy notice and data handling.
- [ ] Test link with app installed and not installed.
- [ ] Test Android versions/device manufacturers you support.
- [ ] Build signed AAB and publish through a trusted distribution channel.
- [ ] Do not add hidden execution, accessibility abuse, device-admin abuse, or unauthorized shell actions.
