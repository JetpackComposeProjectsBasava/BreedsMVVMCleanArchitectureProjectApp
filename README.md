# BreedsMVVMCleanArchitectureProjectApp
- BreedsMVVMCleanArchitectureProjectApp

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
- The core UI is the **`MainMessageList()`** composable, which presents data fetched from the API through multiple layers.
    - **data**, **domain**, and **presentation**.
    - adhering to **Clean Architecture** principles.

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

---

# How this project follows Clean Architecture — clear comparison with the previous implementation
- Below I am explaining, step-by-step and with concrete examples from this code, how the **clean architecture** version improves structure, testability and maintainability compared to the previous (monolithic MVVM) implementation.

---

## High-level summary (one-liner)

**Previous Version: (https://github.com/JetpackComposeCrashCourse/BreedsMVVMArchitectureProjectApp/tree/main)**
- ViewModel directly constructed a concrete repository which directly used Retrofit singletons and concrete network models → tightly coupled, hard to test, responsibilities mixed.

**Clean architecture:**
- Responsibilities are split into layers (Presentation → Domain → Data).
- The ViewModel depends only on a use-case (domain abstraction).
- The data layer implements repository interfaces and provides Retrofit through DI.
- Dependencies point inward (toward domain abstractions).
- This enables easy testing, swapping implementations, and single-responsibility classes.

---

## Architectural diagram (flow)
```
UI / Composables
      ↓
MessageViewModel  (Presentation layer)
      ↓ (depends on)
GetBreedsUseCase   (Domain / UseCase layer)   ← business logic / orchestration
      ↓ (depends on)
MessageRepository (interface in Domain)
      ↑ (implemented by)
MessageRepositoryImpl (Data layer)
      ↓
MessageRemoteDataSource → RetrofitAPI → Network
```
---

## Concrete differences (old vs new)
### 1) Dependency direction & inversion
- **Old:**
```
class MessageRepository {
    private val retrofitAPI = RetrofitHelper.getInstance()?.create(RetrofitAPI::class.java)
    suspend fun fetchMessages(): Response<...>? = retrofitAPI?.getBreeds()
}
class MessageViewModel : ViewModel() {
    private val repository = MessageRepository()   // created directly here
}
```

- ViewModel constructs concrete repository which constructs Retrofit → **high coupling**.

- **New (Clean):**
    - Domain defines **`MessageRepository`** interface.
    - Data layer implements **`MessageRepositoryImpl`**.
    - ViewModel depends on **`GetBreeds UseCase`** (which depends on **`MessageRepository`**).
    - Dependencies are injected (via Hilt/AppModule) so ViewModel does **not** know about Retrofit or implementation details.
    - This implements **Dependency Inversion Principle**: high-level modules (ViewModel/UseCase) depend on abstractions.

### 2) Single Responsibility & Separation of Concerns
- **Old:**
    - Repository handled network creation + data fetch + mapping (mixed responsibilities).
- **New:**
    - **`RetrofitHelper`** → only builds Retrofit (if used).
    - **`MessageRemoteDataSource`** → encapsulates Retrofit API calls.
    - **`MessageRepositoryImpl`** → maps API models to domain models and decides data strategy (could add caching later).
    - **`GetBreedsUseCase`** → contains business logic / rules (e.g., filtering, transformation, retries if needed).
    - **`MessageViewModel`** → UI state orchestration and coroutine scope only.
- Each class now has one clear job.

### 3) Domain layer & business rules separation
- **Old:**
    - No clear domain layer; your business logic often lived in ViewModel or Repository.
- **New:**
    - **`GetBreedsUseCase`** is the domain boundary where business rules live.
    - Domain models (e.g., **`Breed`**) are independent of network DTOs.
    - This protects business rules from changing network shapes.

### 4) Model separation (Data vs Domain models)
- **Old:**
    - Used API models directly in UI (e.g., **`MessageApiJsonData`** shown in UI).
- **New:**
    - Data models (**`MessageApiJsonData`**) are in **`data/model`**.
    - Domain models (**`Breed`**) are in **`domain/model`**.
    - **`MessageRepositoryImpl`** transforms data models → domain models. UI consumes domain models only.
    - This avoids leaking network/serialization details into UI or domain logic.

### 5) Testability
- **Old:**
    - Hard to unit test **`MessageViewModel`** because it instantiates **`MessageRepository`** and **`Retrofit`** internally.
- **New:**
    - **`MessageViewModel`** depends on **`GetBreedsUseCase`** (constructor-injected). In tests you can supply a fake or mocked use case.
    - **`GetBreedsUseCase`** depends on **`MessageRepository`** (interface) — you can mock the repository and unit test the use case independently.
    - Data layer classes can be tested with real or fake **`Retrofit`** using **`MockWebServer`**.
    - With Hilt, you can swap modules for testing. All leads to **isolated, fast unit tests**.

### 6) Extensibility and swapping implementations
- Want to add caching, database, or fallback to another API?
    - Implement another **`MessageRepository`** or add a **`CombinedRepository`** that composes remote + local. UI and domain code remain unchanged.
- Want to change HTTP client? Swap data module—no UI/domain change.

### 7) Better error handling & explicit flows
- **New:**
    - UseCase can standardize error handling and map network errors to domain errors; ViewModel exposes **`UiState`** (**`Loading/Success/Error`**) as **`StateFlow`**, making UI reaction explicit and consistent.

### 8) Dependency Injection (Hilt)
- **New:**
    - **`AppModule`** provides Retrofit, API, RemoteDataSource, RepositoryImpl, UseCase. Hilt resolves and injects dependencies. This removes manual wiring and simplifies construction for production & tests.

---

### Example: how a request runs now (step-by-step)
1. UI triggers ViewModel (or ViewModel triggers on init).
2. **`MessageViewModel`** calls **`getBreedsUseCase()`** inside **`viewModelScope`**.
3. **`GetBreedsUseCase`** calls **`messageRepository.getAllBreeds()`**.
4. **`MessageRepositoryImpl`** calls **`MessageRemoteDataSource.fetchMessages()`** which calls Retrofit API.
5. The response DTO (**`MessageApiJsonData`**) is mapped into domain **`List<Breed>`**.
6. UseCase returns domain list; ViewModel updates **`MutableStateFlow<UiState>`**.
7. UI collects **`uiState`** and renders.

Dependencies always flow inward from outer layers to inner layer abstractions.

---

### Practical benefits you’ll notice immediately
- **Unit tests become trivial** (mock repository or usecase) — faster CI feedback.
- **Maintenance:** adding new features (caching, offline mode, logging) is localized to the data layer.
- **Swapability:** you can replace remote API with local DB or a fake for debugging without touching UI.
- **Readability:** small classes that do one job are easier to review and reason about.
- **Scalability:** as app grows, this structure prevents a “big ball of mud”.

---

### Quick comparison table

| **Concern** | **Old Implementation** | **Clean Architecture Implementation** |
|--------|------------|-------------|
| ViewModel dependencies | Constructs repository & Retrofit → tightly coupled | Injected use case; no Retrofit knowledge |
| Location of business logic | Spread across ViewModel/Repo | Centralized in UseCase/domain layer |
| Testability | Hard (many concrete constructions) | Easy (mock/intercept interfaces) |
| Model leakage | API models used in UI | API models mapped to domain models |
| Adding caching or new data sources | Hard, invasive changes | Implement repository alternative or extend data layer |
| Dependency management | Manual singletons | Hilt DI, modular providers |


---

### Final note — best practices to keep
- Keep domain models free from Android/framework types; they should be plain Kotlin data classes.
- Keep UseCases small and focused on a single business action.
- Keep data layer responsible for mapping and low-level details (serialization, caching).
- Test each layer in isolation:
    - Unit test UseCases with mocked repositories.
    - Unit test ViewModel with a fake UseCase.
    - Integration tests for the Data layer with **MockWebServer**.
- Use Hilt (or other DI) to wire modules for production and tests.
