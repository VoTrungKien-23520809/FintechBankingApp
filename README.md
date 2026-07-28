# FintechBankingApp

A modern fintech banking application built with Kotlin Multiplatform and Compose Multiplatform.

## Overview

FintechBankingApp is a learning-focused project for exploring Kotlin Multiplatform while building a modern banking application architecture.

The application currently shares UI and business logic across Android, Desktop, and iOS-ready targets.

> This project uses mock financial data for learning purposes and does not process real money or real banking information.

## Current Features

- Modern light and dark themes
- Responsive home dashboard
- Account balance summary
- Recent transaction preview
- Main application navigation
- Home, Transactions, Cards, and Profile destinations
- Transaction domain models
- Repository abstraction
- Fake transaction data source
- Reactive data flow foundation with Kotlin Flow

## Platforms

- Android
- Desktop JVM
- iOS source support — requires macOS and Xcode to build

## Tech Stack

- Kotlin Multiplatform
- Compose Multiplatform
- Material 3
- Navigation Compose
- Kotlin Coroutines and Flow
- AndroidX Lifecycle and ViewModel
- Gradle Version Catalog

## Project Structure

```text
FintechBankingApp/
├── androidApp/   Android application entry point
├── desktopApp/   Desktop JVM application entry point
├── iosApp/       iOS application entry point
└── shared/       Shared UI, domain, and data code
```

The shared module is organized into:

```text
shared/src/commonMain/
├── data/         Repository implementations and data sources
├── domain/       Business models, repository contracts, and use cases
└── ui/           Shared Compose screens, components, theme, and navigation
```

## Running the Application

### Android

Run the `androidApp` configuration from IntelliJ IDEA, or build it with:

```powershell
.\gradlew.bat :androidApp:assembleDebug
```

### Desktop

Run the `desktopApp` configuration from IntelliJ IDEA, or use:

```powershell
.\gradlew.bat :desktopApp:run
```

For Compose Hot Reload:

```powershell
.\gradlew.bat :desktopApp:hotRun --auto
```

### iOS

Building the iOS application requires macOS and Xcode. Open the `iosApp` project in Xcode and run it using an iOS simulator or physical device.

## Development Status

The project is under active development. The current milestone focuses on transaction history, state management, ViewModel, and unidirectional data flow.

## Disclaimer

This application is an educational demonstration. All account balances and transactions are mock data. It must not be used to store real credentials, banking information, card details, or personal financial data.
