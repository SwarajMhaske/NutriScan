# NutriScan

NutriScan is a modern Android application that helps you make smarter food choices by scanning barcodes and providing comprehensive details about food products—such as additives, allergens, and nutritional facts. With NutriScan, you can easily become more aware of what you are eating, keep track of frequently scanned products, and get AI-driven dietary insights.

---

## 🚀 Key Highlights (Why this stands out)

- **Offline-First Architecture:** Ensures users can access their scanned history and product details even without an internet connection using Room database and a Single Source of Truth strategy.
- **Modern Android Stack:** Actively transitioning from Java/XML to a **Kotlin-first** codebase, utilizing **Jetpack Compose** for declarative UI components.
- **AI-Powered Insights:** (In Progress) Integrates with Generative AI (Gemini) to provide personalized dietary recommendations based on the user's scanned ingredients.
- **Robust Engineering:** Built with production-ready practices including **Dependency Injection (Dagger Hilt)**, **Unit & UI Testing**, and an automated **CI/CD pipeline** via GitHub Actions.

---

## 🌟 Features

- **Blazing Fast Barcode Scanning:** Utilizes **Google ML Kit** for instantaneous, on-device barcode recognition (EAN-13, UPC-A, Code-128).
- **In-depth Product Information:** Get details on additives, allergens, ingredients, nutrition facts, and eco-score.
- **Personal Food Journal (Offline Support):** Frequently scanned items are cached locally using **Room Database** for instant load times and offline accessibility.
- **User Authentication:** Secure, frictionless sign-in with **Firebase Authentication**.
- **Reliable Data Source:** Fetches verified, crowd-sourced product information from the [Open Food Facts API](https://world.openfoodfacts.org/).

---

## 🛠️ Tech Stack & Architecture

- **Languages:** Kotlin & Java (Demonstrating seamless interoperability)
- **UI Toolkit:** Jetpack Compose (Modern declarative UI) & XML
- **Architecture:** MVVM (Model-View-ViewModel) + Clean Architecture principles
- **Asynchronous Programming:** Kotlin Coroutines & StateFlow for reactive, non-blocking data streams
- **Dependency Injection:** Dagger Hilt for decoupled, highly testable components
- **Networking:** Retrofit2 & OkHttp3
- **Local Persistence:** Room Database
- **Machine Learning:** Google ML Kit (On-device Barcode Scanning)
- **Backend & Auth:** Firebase (Authentication, Crashlytics)
- **Testing:** JUnit4, Mockito, Espresso (Ensuring UI and business logic reliability)
- **CI/CD:** GitHub Actions (Automated build and test pipelines)

---

## 📸 Screenshots

<p align="center">
  <img src="https://github.com/user-attachments/assets/27a68657-dc67-4504-af11-38d1e2941bfd" alt="Screenshot 1" width="220" /> &nbsp;
  <img src="https://github.com/user-attachments/assets/6fc04617-4179-472a-99d4-72a352cbc1d6" alt="Screenshot 2" width="220" /> &nbsp;
  <img src="https://github.com/user-attachments/assets/0996ca62-603b-4dc8-a002-96dc7daa4d8e" alt="Screenshot 3" width="220" />
</p>
<p align="center">
  <img src="https://github.com/user-attachments/assets/dbf08828-053b-4d3d-b865-898457931116" alt="Screenshot 4" width="220" /> &nbsp;
  <img src="https://github.com/user-attachments/assets/4d7b28b8-29c4-4a56-8913-bf6190fcc189" alt="Screenshot 5" width="220" /> &nbsp;
  <img src="https://github.com/user-attachments/assets/1cffc44f-335e-4775-be35-81af93843fa5" alt="Screenshot 7" width="220" />
</p>

---

## 🗺️ Roadmap / Future Improvements

- [ ] Complete 100% Kotlin migration
- [ ] Migrate legacy XML layouts to Jetpack Compose
- [ ] Finalize the "Dietary Persona" AI feature for customized recommendations
- [ ] Add comprehensive end-to-end (E2E) UI testing using Compose Test rules
