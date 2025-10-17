# BreedsMVVMArchitectureProjectApp
- BreedsMVVMArchitectureProjectApp

## Main ScreenShot
<img width="234" height="500" alt="image" src="https://github.com/user-attachments/assets/4fdc7a22-de8b-46b5-a1d6-dab31a9221d0" />

---

## 🐶 Breeds MVVM Clean Architecture Android App
- This Android application demonstrates how to build a **Jetpack Compose**, **MVVM**, **Clean Architecture**, **Hilt Dependency Injection**, **Retrofit**, and **Kotlin Coroutines**, and **StateFlow**.
- The app fetches a list of dog breeds and their sub-breeds from the **Dog CEO API** — [https://dog.ceo/api/breeds/list/all](https://dog.ceo/api/breeds/list/all) — and displays them in a modern Compose UI.
- This project demonstrates how to structure an Android app following best practices for **separation of concerns**, **scalability**, and **testability**.

---

## 🚀 Overview
**Main Screen Displayed:** **`MainMessageList()`**  
- The app connects to a public REST API, retrieves JSON data, and displays them in a clean, declarative **Jetpack Compose UI**.
- It demonstrates:
- The core UI is the **`MainMessageList()`** composable, which presents data fetched from the API through multiple layers 
> — **data**, **domain**, and **presentation**.

> — adhering to **Clean Architecture** principles.

**Also it shows:**
- Clean separation between **UI, ViewModel, Repository, and Network layers**.
- State management using **Kotlin Flow** and **sealed classes**.
- Asynchronous operations using **Kotlin Coroutines**.
- Declarative UI with **Jetpack Compose**.

---

## 🏗️ Architecture
- The project follows the **Clean Architecture** with **MVVM** presentation logic.

```
App (Hilt Application)
│
├── *PRESENTATION LAYER (UI + ViewModel)*
│ ├── Jetpack Compose UI (MessageScreen, MainMessageList)
│ └── MessageViewModel (manages UiState using StateFlow)
│
├── *DOMAIN LAYER (Business Logic)*
│ ├── Use Case (GetBreedsUseCase)
│ └── Repository Interface (MessageRepository)
│
└── *DATA LAYER (API + Repository Implementation)*
│ ├── MessageRepositoryImpl (maps API data to domain models)
│ ├── MessageRemoteDataSource (fetches remote data)
│ ├── RetrofitAPI (network endpoints)
│ └── Data Models (MessageApiJsonData)
```

Each layer is **independent**:
- The **UI layer** only interacts with the **ViewModel**.
- The **ViewModel** depends on **UseCases** (domain logic).
- The **Domain layer** defines **interfaces**, not implementations.
- The **Data layer** provides actual implementations for repositories and data sources.

---

## 🧠 Key Features
- ✅ **Jetpack Compose** for declarative, reactive UI.  
- ✅ **MVVM + Clean Architecture** for clear separation of layers.  
- ✅ **Retrofit** for RESTful API calls and JSON parsing.  
- ✅ **Hilt** for dependency injection and lifecycle management.  
- ✅ **Coroutines + Flow** for asynchronous and reactive data flow.  
- ✅ **Sealed UI State Management** for clean, predictable UI updates.  
- ✅ **Domain-driven design** — use cases and repositories defined by contracts.  
- ✅ Fully modular layers: **Data**, **Domain**, **Presentation**.

---


## 🧩 Key Components
| Layer | Component | Description |
|--------|------------|-------------|
| **Presentation Layer** | **`MessageViewModel`**, **`UiState`**, **`MainMessageList()`** | UI rendering and reactive state management. |
| **Domain Layer** | **`MessageRepository`**, **`GetBreedsUseCase`**, **`Breed`** | Business logic and clean abstractions. |
| **Data Layer** | **`RetrofitAPI`**, **`MessageRemoteDataSource`**, **`MessageRepositoryImpl`** | Fetch and map network data. |
| **Dependency Injection** | **`AppModule`** | Provides instances of APIs, data sources, repositories, and use cases using Hilt. |
| **Application Setup** | **`BreedsMVVMCleanArchitectureProjectApp`** | Initializes Hilt and app-wide dependencies. |

---

## 🧠 Reactive State Management

The **`UiState`** sealed class manages state transitions:
```kotlin
sealed class UiState {
    object Loading : UiState()
    data class Success(val data: MessageApiJsonData) : UiState()
    data class Error(val message: String) : UiState()
}
```

The ViewModel exposes this state as a StateFlow, observed in Compose with **`collectAsState()`**:
- **`val state = viewModel.uiState.collectAsState()`**

---

## ⚙️ Dependencies
Add these to your **`build.gradle.kts`** (Kotlin DSL):

```
// Jetpack Compose
implementation("androidx.compose.ui:ui:1.7.0")
implementation("androidx.compose.material3:material3:1.3.0")
implementation("androidx.activity:activity-compose:1.9.0")
implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.3")

// Lifecycle + ViewModel + StateFlow
implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.3")
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.3")
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

// Retrofit + Gson
implementation("com.squareup.retrofit2:retrofit:2.9.0")
implementation("com.squareup.retrofit2:converter-gson:2.9.0")

// Hilt for Dependency Injection
implementation("com.google.dagger:hilt-android:2.51.1")
kapt("com.google.dagger:hilt-compiler:2.51.1")

// Compose Hilt Integration
implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

// Material Design
implementation("androidx.compose.material:material-icons-extended:1.7.0")

// Logging (Optional)
implementation("com.squareup.okhttp3:logging-interceptor:5.0.0-alpha.11")
```

In your top-level build.gradle.kts:

```
plugins {
    id("com.google.dagger.hilt.android") version "2.51.1" apply false
}
```

And in your app-level build.gradle.kts:

```
plugins {
    id("com.google.dagger.hilt.android")
    kotlin("kapt")
}
```

---


## 🛠️ Tech Stack
- Languages: Kotlin
- UI Framework: Jetpack Compose
- Architecture: MVVM + Clean Architecture
- Networking: Retrofit + Gson
- Dependency Injection: Hilt
- Reactive Streams: Kotlin Coroutines + StateFlow
- Design System: Material 3

## 📱 UI Showcase
The app displays:
- A list of dog breeds.
- Each breed card shows sub-breeds if available.
- A clean, Material 3 styled UI built entirely with Compose.

## 🧪 UI Flow
- App starts → MessageViewModel is created (via hiltViewModel()).
- ViewModel calls GetBreedsUseCase().
- UseCase calls MessageRepositoryImpl.
- Repository fetches data from the Dog CEO API via Retrofit.
- The JSON response is mapped to a list of Breed domain models.
- ViewModel updates UiState (Loading → Success/Error).
- MessageScreen() observes the state and re-renders UI dynamically.


## 🧭 Future Enhancements
- Offline caching using Room Database.
- Improved error handling and retry.
- Add pagination support.
- Add pull-to-refresh functionality.
- Add UI tests and ViewModel unit tests.


## 📚 References
- [Dog CEO API](https://dog.ceo/api).
- [Jetpack Compose Docs](https://developer.android.com/compose).
- [Retrofit Documentation](https://square.github.io/retrofit/).
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html).
