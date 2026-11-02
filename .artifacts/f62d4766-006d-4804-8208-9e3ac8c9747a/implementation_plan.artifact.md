# Implementation Plan - Instrument MainActivity Lifecycle Callbacks

Instrument `MainActivity` with all six lifecycle callbacks (`onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, `onDestroy`) and Logcat logging using the tag `"TPIS1_LIFECYCLE"`, while strictly preserving all existing UI, functionality, and the accelerometer sensor implementation.

## User Review Required

> [!IMPORTANT]
> - No visual changes, color changes, layout changes, or UI component modifications will be made.
> - The accelerometer sensor implementation (`SensorAcelerometro`) will remain untouched.
> - All six lifecycle callbacks will be added to `MainActivity` with `Log.d(tag, ...)` calls in the correct order (`super` after for entry callbacks, `super` before for exit callbacks).

## Proposed Changes

### [app]

#### [MODIFY] [MainActivity.kt](file:///C:/Users/trued/AndroidStudioProjects/RegistrodeIncidencias/app/src/main/java/com/example/registrodeincidencias/MainActivity.kt)

- Add import `android.util.Log`.
- Add `private val tag = "TPIS1_LIFECYCLE"` inside `MainActivity`.
- Add `onStart`, `onResume`, `onPause`, `onStop`, and `onDestroy` override methods.
- Instrument `onCreate` and all other lifecycle callbacks with `Log.d(tag, "...")` respecting entry (`super` first) and exit (`super` last) orders.

## Verification Plan

### Automated Tests
- Build project using Gradle (`app:assembleDebug`) to ensure no compilation errors.

### Manual Verification
- Deploy app to an emulator or device.
- Check Logcat filtering by `TPIS1_LIFECYCLE` during app launch, pressing Home, returning to app, rotating device, and pressing Back.
