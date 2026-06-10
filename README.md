# labo13_cross_platform

Kotlin Multiplatform (Compose Multiplatform) project for **Лабораторна робота №12**.
Continuation of Lab 11 — adds a **GET request whose result is shown on screen as plain text**,
on top of the **Ktor** + **Koin** networking layer introduced in Lab 11.

Targets: **Android**, **Desktop (JVM)**, **iOS** (iOS builds require macOS + Xcode).

Test API: [jsonplaceholder.typicode.com](https://jsonplaceholder.typicode.com/).

## What Lab 12 adds

1. **Raw GET call** — `ApiService.getPostsRawText()` performs `GET /posts` and returns the
   response body verbatim via Ktor's `bodyAsText()`, without deserializing it.
2. **Repository method** — `PostRepository.getPostsText()` wraps that call in a `NetworkResult`
   so success and failure are handled uniformly.
3. **"GET as text" screen** (`ui/gettext/`) — `GetTextPage` + `GetTextViewModel`. The screen
   fires the GET automatically on first display (and again via the **GET** button), shows a
   progress indicator while the call is in flight, and renders the raw response body on screen
   as plain text (or an error message on failure).
4. **Navigation** — new `Screen.GetText` route, a Home-screen button, and the matching
   `composable` entry in `AppNavHost`.

## Carried over from earlier labs

- Ktor client + kotlinx.serialization networking layer and `NetworkResult` (Lab 11), the
  GET/POST/PUT/DELETE test screen (`ui/network/`), custom theme (`ui/theme/`, `labo13Theme`),
  Koin DI, Multiplatform Settings (About-screen visit stats), SQLDelight reminders, Kermit
  logging, and `expect class Platform` for system info.

## Run

Android:

```
.\gradlew.bat :composeApp:assembleDebug
```

Desktop (JVM):

```
.\gradlew.bat :composeApp:run
```

iOS: open the project on macOS and run the `iosApp` target.

> Note: this project was set up on Windows. Android and Desktop targets build on Windows;
> the iOS target requires macOS. Android requires the `INTERNET` permission (already declared
> in the manifest).
