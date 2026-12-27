# Testing

The template includes a layered Android test stack. Prefer the lowest layer that proves the behavior reliably.

| Layer | Tool | Example | Command |
|---|---|---|---|
| Domain | JUnit 4 | Invariants and use cases | `./gradlew :core:domain:test` |
| Data | JUnit + coroutine test | Repository behavior and mapping | `./gradlew :core:data:test` |
| Presentation | JUnit + coroutine test + Turbine | ViewModel state flows and errors | `./gradlew :feature:home:testDebugUnitTest` |
| UI on JVM | Robolectric + Compose test | Screen behavior without an emulator | `./gradlew :feature:home:testDebugUnitTest` |
| Android integration | AndroidX Test + Compose/Espresso | Activity and critical flows | `./gradlew :app:connectedDebugAndroidTest` |
| Reproducible device CI | Gradle build-managed device | Clean API 35 emulator | `./gradlew pixel2Api35DebugAndroidTest` |

On Windows, replace `./gradlew` with `gradlew.bat`.

## Standard verification

```bash
./gradlew testAll
./gradlew staticAnalysis
./gradlew koverHtmlReport koverVerify
./gradlew :app:assembleDebug :app:assembleRelease
```

`./gradlew verify` combines local tests, static analysis, coverage verification, and a debug APK. Release assembly is kept explicit so signing or shrinker failures remain visible in delivery checks.

Coverage HTML is written below `build/reports/kover/html`. Coverage is a signal, not a goal by itself: assert behavior and boundaries rather than implementation details.

## Test design

- Use fakes for domain and ViewModel tests; avoid mocking framework internals.
- Test state transitions, not delay timing.
- Preserve and test coroutine cancellation where recovery logic catches exceptions.
- Use Robolectric for isolated UI behavior; use a device for system UI, permissions, process death, WebView, hardware, and true rendering integration.
- Give Compose nodes stable semantics through visible labels, roles, content descriptions, or test tags only when user-facing semantics are insufficient.
- Keep device tests deterministic and independent of real services, accounts, time, and locale unless those are the behavior under test.

## Manual checks for UI changes

Check compact and expanded widths, portrait and landscape where relevant, dark theme, large font scale, screen-reader semantics, focus order, and minimum touch targets. Record which configurations were actually checked in the PR.
