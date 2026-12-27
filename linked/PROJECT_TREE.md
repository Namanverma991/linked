# Project tree

```text
linked/
├── README.md
├── PROJECT_TREE.md
├── .gitignore
├── android/
│   ├── settings.gradle.kts
│   ├── build.gradle.kts
│   ├── gradle.properties
│   ├── app/
│   │   ├── build.gradle.kts
│   │   └── src/main/
│   │       ├── AndroidManifest.xml
│   │       ├── java/com/example/linked/
│   │       │   ├── MainActivity.kt
│   │       │   ├── LinkTask.kt
│   │       │   └── SafeActionRunner.kt
│   │       └── res/values/
│   │           ├── strings.xml
│   │           └── themes.xml
│   └── app/src/test/java/com/example/linked/
│       └── LinkTaskTest.kt
└── web/
    ├── index.html
    ├── styles.css
    ├── app.js
    ├── vercel.json
    └── .well-known/
        └── assetlinks.json
```

## Component architecture

```text
HTTPS share link
      │
      ├── App installed + domain verified ──> Android MainActivity
      │                                        │
      │                                        ├── Parse & validate task ID
      │                                        ├── Show action details
      │                                        └── User taps Confirm
      │                                                │
      │                                                └── SafeActionRunner allowlist
      │
      └── App not installed / browser fallback ──> Web landing page
```
