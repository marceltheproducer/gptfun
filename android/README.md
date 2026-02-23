# VocaBlock — Android App

A vocab word is drawn directly onto your lockscreen wallpaper every 4 hours —
the same layer as your background image, not a notification bubble.

## How it works

- On first launch you pick your lockscreen background (your current wallpaper, or any photo).
- The app draws the word, pronunciation, and part of speech directly onto that image using an
  elegant serif italic font and the teal color (`#00D4C8`) that matches your Pixel's clock.
- The resulting composite is set as your **lockscreen-only wallpaper** using `FLAG_LOCK`.
  Your home screen wallpaper is **never touched**.
- Every **4 hours**, WorkManager advances the word and redraws the lockscreen wallpaper quietly
  in the background — no notification, no alert, no interruption.

## Building & Installing

1. Open the `android/` folder in **Android Studio** (File → Open → select `android/`)
2. Let Gradle sync
3. Connect your Pixel (developer mode on, or wireless ADB)
4. Click **Run ▶**

## First launch flow

1. Tap **"Use my current wallpaper"** — VocaBlock tries to read your current wallpaper image.
   - If you use a live wallpaper (KLWP etc.), this won't work — use "Pick from gallery" instead.
2. Tap **"Pick a photo from gallery"** — select the image you use as your lockscreen background.
3. The word is composed onto the image and applied immediately.
4. Done — it updates every 4 hours automatically.

## Text appearance on lockscreen

The word sits at ~78% down the screen (lower quarter), centered, with:
- **Word** — large bold italic serif, white, strong text shadow for readability
- **Pronunciation** — smaller italic serif, teal
- **Part of speech** — small italic serif, faint white
- Thin teal rules above and below the text block

The text shadow ensures it reads cleanly over any background, light or dark.

## Word list

50 curated words in `WordRepository.kt`:
- ~60% usable and beautiful (*ephemeral*, *insouciant*, *gossamer*, *liminal*)
- ~25% whimsical but self-explanatory (*flibbertigibbet*, *cattywampus*, *lollygag*)
- ~15% archaic/rare but worth knowing (*apricity*, *psithurism*, *vellichor*, *aubade*)

Add or swap words freely — just edit the `words` list in `WordRepository.kt`.
