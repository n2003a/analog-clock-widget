# Analog Clock Widget

A home screen widget for Android 12 and newer: a round analog clock with a white face, silver
rim, black numerals 1–12, minute tick marks, black hour and minute hands, a thin black second
hand that ticks every second, and a small gold centre pin.

Everything is drawn as vector drawables, so it stays sharp at any widget size.

## Download and install

1. Open the [Releases page](../../releases) and download `analog-clock-widget-debug.apk` from the
   **Debug build (latest)** release.
2. Open the APK on the phone and allow "Install unknown apps" for the app you used to open it
   (Chrome, Files, …) if Android asks.
3. Install, then long-press an empty spot on the home screen → **Widgets** → **Analog Clock
   Widget** → drag **Analog clock** onto the home screen.
4. Resize it by long-pressing the widget and dragging its corners. It stays circular at any size.
5. Tap the clock to open the phone's clock app (its alarms screen), when one is installed.

## What is inside

| Path | Purpose |
| --- | --- |
| `app/src/main/java/com/n2003a/analogclockwidget/ClockWidgetProvider.kt` | The `AppWidgetProvider`: sends the layout to the home screen and sets the tap action. |
| `app/src/main/res/layout/widget_clock.xml` | The widget layout: a single `AnalogClock` with the four custom drawables. |
| `app/src/main/res/drawable/clock_dial.xml` | Vector dial: silver bezel, white face, minute ticks, numerals 1–12. |
| `app/src/main/res/drawable/hand_hour.xml` | Vector hour hand. |
| `app/src/main/res/drawable/hand_minute.xml` | Vector minute hand. |
| `app/src/main/res/drawable/hand_second.xml` | Vector second hand (thin needle, small diamond near the tip, gold centre pin). |
| `app/src/main/res/xml/clock_widget_info.xml` | Widget size, resize rules and preview. |
| `.github/workflows/build.yml` | Builds and lints the app on every push, then publishes the debug APK. |

## How it ticks without a service or an alarm

`AnalogClock` reads the phone's clock itself and redraws when the time changes. On Android 12 and
newer it also draws a second hand (the `android:hand_second` attribute) and re-draws it once per
second on its own. The widget therefore asks for no permissions at all — no internet, no
foreground service, no repeating alarm — and sets `updatePeriodMillis` to 0 so the system does not
wake the app on a schedule.

## Build it yourself

```bash
./gradlew assembleDebug     # APK in app/build/outputs/apk/debug/app-debug.apk
./gradlew lintDebug         # Android lint report in app/build/reports/
```

You need JDK 17 and the Android SDK (compile SDK 34, build-tools 34.0.0).

## Test it on the phone (checklist)

The widget has not been run on a real phone by the author of the code, so check these:

1. Install the APK and add the widget from the Widgets list — it appears with a clock preview.
2. The face matches the reference photo: white dial, silver rim, black 1–12, minute ticks, gold pin.
3. The second hand jumps once per second and stays in step with the clock in the status bar.
4. The hour and minute hands show the correct time.
5. Resize the widget smaller and larger — it stays round and the hands stay centred.
6. Tap the clock — the clock app's alarms screen opens (nothing happens if no clock app is installed).
7. Reboot the phone — the widget comes back on the home screen and still ticks.
8. Change the phone's time zone — the widget follows it.
