# AI Food Tracker

An Android learning project exploring a Finnish chat interface for a local food diary. The screen understands one command, `makrot`. It reads entries from Room and shows today's protein, carbohydrates, fat and energy. The app uses a local command handler and has no AI model or cloud service.

## Try it

1. Open the project in Android Studio with Android SDK 36 installed.
2. Run the app on Android 7.0 (API 24) or later.
3. Enter `makrot`. A fresh install shows an empty day. The current screen has no food entry form, so use the unit tests to see examples with data.

## How it works

The Compose screen passes the command to a Hilt-injected view model. The repository translates its timestamp into two local midnights. Room selects entries from the first midnight up to, but excluding, the next. This also covers 23-hour and 25-hour days in Finland.

Run `sh gradlew :app:testDebugUnitTest` or `.\gradlew.bat :app:testDebugUnitTest` on Windows. The tests cover midnight, daylight saving changes, an empty day and fractional nutrient totals.
