# ShopEasy 🛒

**ShopEasy** is an e-commerce Android application built with **Kotlin** and **Jetpack Compose**. It was developed as the mobile client for a **Ktor-based backend server** that I built to provide the application's API and backend functionality.

The project was created to explore and implement the core functionality required by modern e-commerce platforms, including product browsing, shopping carts, user authentication, checkout, and order management.

## 🚀 Technologies

* **Kotlin**
* **Jetpack Compose**
* **Material 3**
* **Ktor** — Backend server
* **REST APIs**
* **Retrofit** — API communication
* **Room** — Local data storage
* **DataStore** — Local preferences and session data
* **MVVM / Clean Architecture**
* **Coroutines & Flow**
* **Git & GitHub**

## 📱 Features

* User registration and authentication
* Product browsing
* Product details
* Shopping cart management
* User profile management
* Address management
* Payment method management
* Checkout
* Order management
* Local data persistence
* Communication with a custom Ktor backend

## 🏗️ Architecture

The application follows a layered architecture designed to separate responsibilities and make the codebase easier to maintain and extend.

```text
UI / Presentation
       ↓
ViewModel
       ↓
Use Cases
       ↓
Repository
       ↓
Data Sources
   ↙        ↘
Remote      Local
(Ktor API)  (Room/DataStore)
```

The Android application communicates with the custom **Ktor server** through REST APIs.

## 🔗 Backend

ShopEasy is backed by a **Ktor server** developed specifically for this application.

The backend is responsible for functionality such as:


This project is actively being developed and improved as new features, UI improvements, and backend functionality are added.

---

**Built with Kotlin ❤️ and Jetpack Compose**
