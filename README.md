<div align="center">
  <img src="logo.png" width="180" alt="SimplyMusic logo">
  <h1>SimplyMusic</h1>
  A free and open-source music player for YouTube Music, for Android and Desktop.<br>
  Built with Compose Multiplatform.
  <br>
  <br>
  <a href="https://github.com/lenvora/SimplyMusic/releases"><img src="https://img.shields.io/github/v/release/lenvora/SimplyMusic"></a>
  <a href="https://github.com/lenvora/SimplyMusic/releases"><img src="https://img.shields.io/github/downloads/lenvora/SimplyMusic/total"></a>
  <a href="LICENSE"><img src="https://img.shields.io/github/license/lenvora/SimplyMusic"></a>
  <br>
</div>

## Features ✨

- Stream music from YouTube and YouTube Music, ad-free, with background playback
- **Albums as a single entry in a local playlist** — add a whole album as one row: tap to play it, double tap to open its page, drag or remove it as one item
- **Album count** shown beside the track count on local playlists
- **Any accent colour** — pick a custom colour instead of the presets
- **AMOLED theme** — pure black alongside System / Dark / Light
- Synced lyrics (word-by-word), translations and romanization
- SponsorBlock and Return YouTubeDislike
- Local playlists, downloads, smart downloads
- Sleep timer, crossfade, equalizer, delay/reverb effects
- Analytics, Wrapped year-in-review and listening receipts
- Android and Desktop (Windows, macOS, Linux) from one codebase

## Download

Grab the APK from the [Releases](https://github.com/lenvora/SimplyMusic/releases) page.

The app checks for its own updates on GitHub: when a new release is published, it offers to open the download page.

## Building from source

```bash
git clone https://github.com/lenvora/SimplyMusic.git
cd SimplyMusic
./gradlew assembleDebug
```

The Android APK lands in `androidApp/build/outputs/apk/debug/`.
For the Desktop app, see the Gradle tasks in `desktopApp`.

## Full or FOSS version

- **FOSS** (default): no tracking, no proprietary dependencies
- **Full**: adds Sentry crash reporting, Google Cast and Last.fm scrobbling — enabled with the `isFullBuild` Gradle property

## Legal Disclaimer & Terms of Use

SimplyMusic is a music player, not a music source. It streams from YouTube and
YouTube Music using unofficial APIs and is not affiliated with YouTube, Google or
YouTube Music. It hosts no copyrighted material, is strictly non-commercial and
is distributed in the hope that it will be useful, without any warranty.
Support the artists you listen to.

## License

This project is licensed under the [GPL-3.0](LICENSE).

Copyright (c) 2026 lenvora
Copyright (c) SimpMusic contributors

Based on [maxrave-dev/SimpMusic](https://github.com/maxrave-dev/SimpMusic), also GPL-3.0.
