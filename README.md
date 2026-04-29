# CurrencyGo

An Android currency converter app built with Kotlin and Jetpack Compose.

![App Screenshot](images/AppScreenshot.png)

## Features

- **Currency Converter** — convert between 32 world currencies with live exchange rates
- **Currency List** — browse all available currencies with country flags
- **Currency Detail** — view detailed info for any individual currency
- **Favorites** — save frequently used currency pairs and load them instantly into the converter
- **Settings** — set a default base currency

## Tech Stack

| Layer | Library |
|---|---|
| UI | Jetpack Compose + Material 3 |
| Navigation | Navigation Compose |
| State management | ViewModel + StateFlow |
| Networking | Ktor (Android client) |
| Local database | Room |
| Image loading | Coil |
| Serialization | kotlinx.serialization |

## Architecture

The app follows a standard MVVM pattern:

```
UI Screens → CurrencyViewModel → CurrencyRepository → CurrencyApiService / Room DB
```

- **`CurrencyApiService`** — fetches live exchange rates from the [Frankfurter API](https://frankfurter.dev)
- **`CurrencyRepository`** — single source of truth; coordinates between the API and the local Room database
- **`CurrencyViewModel`** — holds all UI state via `StateFlow`; the screens only interact with the ViewModel

## Getting Started

### Requirements

- Android Studio Hedgehog or newer
- Android SDK 24+ (minSdk 24, targetSdk 36)
- Internet connection (for live exchange rates)

### Running the app

1. Clone the repo
2. Open the `finalproject/` folder in Android Studio
3. Let Gradle sync finish
4. Run on an emulator or physical device

## API

Exchange rates are fetched from **[Frankfurter](https://frankfurter.dev)** — a free, open-source API backed by the European Central Bank. All rates are relative to USD as the base currency.

Flags are loaded from **[flagcdn.com](https://flagcdn.com)** using the ISO 3166-1 alpha-2 country codes.

## Supported Currencies

USD, EUR, GBP, JPY, AUD, CAD, CHF, CNY, SEK, NZD, MXN, SGD, HKD, NOK, KRW, TRY, INR, RUB, BRL, ZAR, PLN, DKK, THB, MYR, IDR, HUF, CZK, ILS, PHP, RON, ISK, BGN
