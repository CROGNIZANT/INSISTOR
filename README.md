# INSISTOR

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0)
[![APK](https://github.com/CROGNIZANT/INSISTOR/actions/workflows/apk.yml/badge.svg)](https://github.com/CROGNIZANT/INSISTOR/actions/workflows/apk.yml)

**INSISTOR** is a free, open-source personal finance and money manager app for Android.
It is written entirely in Kotlin with Jetpack Compose and is designed to make tracking
income, expenses, budgets, accounts and transfers simple.

The project is a rebranded continuation of an open-source wallet codebase, distributed
under the GPL-3.0 license. See [LICENSE](LICENSE) for the full license text.

## Features

- Quick manual transaction entry with widgets and a quick-settings tile
- Accounts, categories and budgets
- Planned payments and loans
- Reports, search and recurring transactions
- Offline-first storage on your device
- Optional exchange-rate updates
- Material You inspired, highly customizable UI

## Screenshots

| | | | |
|:--:|:--:|:--:|:--:|
| ![1](https://user-images.githubusercontent.com/5564499/189540998-4d6cdcd3-ab4d-40f7-85d4-c82fe8a017d1.png) | ![2](https://user-images.githubusercontent.com/5564499/189541011-1ebbd8b6-50fe-432a-91e2-59206efe99ce.png) | ![3](https://user-images.githubusercontent.com/5564499/189541023-35e7f163-d639-4466-9a91-c56890d5a28e.png) | ![4](https://user-images.githubusercontent.com/5564499/189541027-d352314c-fd5c-43eb-82ad-4aba14c7b0fa.png) |
| ![5](https://user-images.githubusercontent.com/5564499/189541030-1a0d7948-33af-420b-b126-936d0211c93f.png) | ![6](https://user-images.githubusercontent.com/5564499/189541035-621c4511-5ec7-4d3f-b08e-925d8da95472.png) | ![7](https://user-images.githubusercontent.com/5564499/189541127-7adf5bfa-0652-461c-80f1-076b7179eb6c.png) | ![8](https://user-images.githubusercontent.com/5564499/189541040-7cab633e-be4c-40b2-a2c6-890a15edf805.png) |

## Download

A ready-to-install debug APK is included in [`apk/`](apk/) in this repository.

## Build from source

Requirements:

- JDK 17 or newer
- Android SDK platforms 35 and 36 with build-tools 35.0.0 or newer

```bash
export ANDROID_HOME=/path/to/android-sdk
./gradlew :app:assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Tech stack

- Kotlin, Coroutines and Flow
- Jetpack Compose and Material 3
- Hilt, Room and DataStore
- Ktor and Kotlinx Serialization
- Gradle Kotlin DSL with version catalogs

## Documentation

- [Terms](docs/terms.md)
- [Privacy policy](docs/privacy.md)

## License

INSISTOR is licensed under the [GNU General Public License v3.0](LICENSE).
Original copyright notices from the upstream project are retained in the source and license files.
