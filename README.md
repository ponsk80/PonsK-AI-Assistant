# PonsK AI Assistant — Android starter v0.2.0

## Included
- Refreshed premium-style dashboard: navy, teal and blue palette, rounded cards, cleaner spacing and system sans-serif typography.
- English/Tamil toggle and light/dark theme toggle.
- Existing personal stock watchlist.
- Sections for portfolio, Chennai gold/silver, regional/global news and local notifications.
- Local NotificationListenerService: notification text is stored in app SharedPreferences on-device only; no upload code is present.
- Daily reminder scheduling: choose a time for morning briefing and evening recap. Android AlarmManager schedules repeating local notifications; Android 13+ asks notification permission.
- Clear local notification history.

## Important current limitations
This is a starter Android Studio project, not a compiled APK. Live stock quotes, gold prices, news feeds and cloud AI summaries are not connected yet. The app labels these as pending rather than inventing data. Daily reminders currently notify that it is time to open the app; they do not yet fetch live data. Notifications require user-granted Notification Access in Android Settings and notification display permission on Android 13+.

## Build APK
Open this folder in Android Studio with JDK 17, Android SDK Platform 35 and Android Gradle Plugin 8.7.3. Sync Gradle, then Build > Build Bundle(s) / APK(s) > Build APK(s). Debug APK output: app/build/outputs/apk/debug/app-debug.apk.

## Privacy
Notification contents are processed and retained locally only. Do not add notification content to AI/cloud requests unless the user explicitly changes the privacy setting. Use secure backend key handling for future market/news/AI integrations; never embed secret API keys in a distributed APK.
