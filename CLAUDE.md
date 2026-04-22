# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

Single-module Android app (`:app`) written in **Java**, generated from the default Android Studio "Empty Views Activity" template. Package `com.example.myapplication`, `applicationId` the same. `minSdk = 24`, `targetSdk = 36`, `compileSdk = 36.1`. Java 11 source/target. No Kotlin, no Compose, no Hilt, no persistence layer — just AppCompat + Material + ConstraintLayout + Activity (edge-to-edge).

Because this is a fresh scaffold, there is no real architecture yet. When adding new screens/features, prefer placing code under `app/src/main/java/com/example/myapplication/` and layouts under `app/src/main/res/layout/`. The single `MainActivity` sets up edge-to-edge insets on the root view with id `@+id/main` — match that pattern if you add activities that should also draw under system bars.

## Build / test / run

All commands run from the repo root using the Gradle wrapper:

```bash
./gradlew assembleDebug            # build debug APK
./gradlew installDebug             # build + install on attached device/emulator
./gradlew test                     # JVM unit tests (app/src/test)
./gradlew testDebugUnitTest        # same, debug variant only
./gradlew connectedAndroidTest     # instrumented tests on device/emulator (app/src/androidTest)
./gradlew lint                     # Android Lint
./gradlew clean
```

Run a single JVM unit test:

```bash
./gradlew :app:testDebugUnitTest --tests "com.example.myapplication.ExampleUnitTest.addition_isCorrect"
```

Run a single instrumented test (requires a running device/emulator):

```bash
./gradlew :app:connectedDebugAndroidTest \
  -Pandroid.testInstrumentationRunnerArguments.class=com.example.myapplication.ExampleInstrumentedTest
```

## Dependencies

Dependencies are centralized in the Gradle **version catalog** at `gradle/libs.versions.toml`. Add new libraries there (a `[versions]` entry + a `[libraries]` entry) and reference them from `app/build.gradle.kts` as `libs.xxx` — do not hardcode coordinates in `build.gradle.kts`.

## Notes

- `local.properties` contains the machine-specific `sdk.dir` and is not checked in; if Gradle complains about missing SDK, verify it points at a valid Android SDK install.
- The repo is not currently a git repository (no `.git`). If the user wants commits/PRs, run `git init` first.
- A Korean-language Word document (`안드로이드 스튜디오.docx`) sits at the repo root; treat it as user notes, not source.
