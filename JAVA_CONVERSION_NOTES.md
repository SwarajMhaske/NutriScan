# NutriScan — Java conversion

This project has been converted from Kotlin source to Java source.

## What changed
- Replaced the app's Kotlin source files with Java classes.
- Converted the nutrition API, Retrofit setup, repository, ViewModel and ViewModel factory.
- Converted the model/data classes into Java POJOs with Gson field mappings.
- Converted the Activities and Fragments, barcode scanner, additive adapter and utility functions.
- Removed Kotlin Gradle plugins and Kotlin/coroutines-specific dependencies.
- Kept the existing Android resources, layouts, navigation graph and manifest.

## Open in Android Studio
1. Extract this ZIP.
2. Open the `NutriScan-Java` folder in Android Studio.
3. Allow Gradle sync to complete.
4. Build using **Build > Make Project**, then run on a device/emulator.

## Verification note
A Gradle build was attempted in the conversion environment, but it could not download the Gradle 8.0 distribution because network/DNS access to `services.gradle.org` was unavailable. Therefore the project has not been build-verified in this environment. Please sync/build it in Android Studio; if it reports any errors, share the Build output and I can fix them.

## Existing project behavior
The original registration/login screens only performed local field validation and displayed success messages; they did not authenticate users with Firebase. This conversion preserves that existing behavior rather than introducing new authentication logic.
