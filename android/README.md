# VocaBlock — Android App

A vocab word appears on your lockscreen every 4 hours.
Words lean toward interesting and usable English, with some whimsical/archaic ones mixed in.

## How it works

- A **notification** (not a widget) appears on your lockscreen showing the current word,
  pronunciation, part of speech, and definition.
- It sits alongside your existing clock, weather, and other notifications — nothing is replaced.
- The word updates every **4 hours** via WorkManager (battery-friendly, survives reboots).
- On Android 13+, you'll be asked for notification permission on first launch.

## Building & Installing

1. Open the `android/` folder in **Android Studio** (File → Open → select `android/`)
2. Let Gradle sync and download dependencies
3. Connect your Pixel phone via USB with developer mode on, or use a wireless ADB connection
4. Click **Run ▶** — the app installs and the first word appears immediately

## Lockscreen behavior

The notification uses `VISIBILITY_PUBLIC`, which means the **full word and definition are visible
on your lockscreen without unlocking**. It is an ongoing notification so it stays pinned, but
it can be hidden temporarily from the notification shade if you want a clean screen.

## Word list

50 curated words in `WordRepository.kt`. The mix is roughly:
- ~60% genuinely usable, beautiful English words (*ephemeral*, *insouciant*, *gossamer*)
- ~25% whimsical/fun but still understood from context (*flibbertigibbet*, *cattywampus*)
- ~15% archaic or rare but worth knowing (*apricity*, *psithurism*, *vellichor*)

Add or swap words freely in `WordRepository.kt`.
