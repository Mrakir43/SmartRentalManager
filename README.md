# Smart Rental Manager

A modular, Clean Architecture Android application for managing rental properties, tenants, and payments.

## Features
- **Authentication**: Landlord and Tenant login/registration.
- **Tenant Management**: Add, view, and delete tenants.
- **Financials**: Track payments, calculate bills, and generate invoices.
- **Dashboard**: Role-specific dashboards for Landlords and Tenants.

## Architecture
- **MVVM**: Model-View-ViewModel pattern.
- **Clean Architecture**: Separated into `core`, `domain`, `data`, and `feature` modules.
- **Tech Stack**: Kotlin, Jetpack Compose, Hilt, Room, Coroutines, Retrofit.

## How to Run
1.  **Open in Android Studio**: Open this folder (`SmartRentalManager`) in Android Studio.
2.  **Sync Gradle**: Android Studio should detect the build files and ask to sync. It may also generate the missing Gradle Wrapper files.
3.  **Build & Run**: Select the `app` configuration and run on an emulator or device.

## Modules
- `:app`: Main application entry point.
- `:core`: Common utilities and base classes.
- `:domain`: Business logic and models.
- `:data`: Database and Network implementations.
- `:feature:auth`: Login and Registration.
- `:feature:dashboard`: Dashboards.
- `:feature:tenant`: Tenant management.
- `:feature:financial`: Payment and Billing.
