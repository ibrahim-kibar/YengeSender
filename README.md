# Yenge Sender

A lightweight Android tool that reads today's screen time and sends it to **KLWP**, **KWGT**, and **KLCK** every 5 minutes.

- Works offline; data stays on your device.
- Tracks the top 10 apps, total duration, and generates icon/chart PNGs.
- Includes a Quick Settings tile and a subtle icon mode.

## Setup

1. Download and install the latest APK from **Releases**.
2. Open the app and grant **Usage access**.
3. Paste the formula you need into Kustom:
   - `$br(yenge, total)$` — Total duration
   - `$br(yenge, min)$` — Total minutes
   - `$br(yenge, hr)$` — Hours part

## Build

The APK is built automatically with GitHub Actions and published under **Releases**.

- Android 8.0+ (`minSdk 26`, `targetSdk 34`, `compileSdk 35`)
