# labo13_cross_platform

Kotlin Multiplatform (Compose Multiplatform) project for **Лабораторна робота №13**.
Continuation of Lab 12 — adds a **POST request whose result is shown on screen as plain text**,
on top of the **Ktor** + **Koin** networking layer introduced in Lab 11.

Targets: **Android**, **Desktop (JVM)**, **iOS** (iOS builds require macOS + Xcode).

Test API: [jsonplaceholder.typicode.com](https://jsonplaceholder.typicode.com/).

## What Lab 13 adds

1. **Raw POST call** — `ApiService.createPostRawText(title, body)` performs `POST /posts` with a
   JSON body and returns the response body verbatim via Ktor's `bodyAsText()`, without
   deserializing it.
2. **Repository method** — `PostRepository.createPostText(title, body)` wraps that call in a
   `NetworkResult` so success and failure are handled uniformly.
3. **"POST as text" screen** (`ui/posttext/`) — `PostTextPage` + `PostTextViewModel`. The screen
   sends the POST automatically on first display (and again via the **POST** button), shows a
   progress indicator while the call is in flight, and renders the raw response body on screen
   as plain text (or an error message on failure).
4. **Navigation** — new `Screen.PostText` route, a Home-screen button, and the matching
   `composable` entry in `AppNavHost`.

## Carried over from earlier labs

- The Lab 12 **"GET as text"** screen (`ui/gettext/`), Ktor client + kotlinx.serialization
  networking layer and `NetworkResult` (Lab 11), the GET/POST/PUT/DELETE test screen
  (`ui/network/`), custom theme (`ui/theme/`, `labo13Theme`), Koin DI, Multiplatform Settings
  (About-screen visit stats), SQLDelight reminders, Kermit logging, and `expect class Platform`
  for system info.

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
