<div align="center">

  <img src="media/ic_launcher_round_512.png" alt="LocalMood icon: a stacked cairn of colorful round stones topped by a smiling brown stone" height="300" width="300">
  <br>
  <img src="https://img.shields.io/github/downloads/Dozno/localmood/total?label=Downloads&style=for-the-badge&color=aac7ff&labelColor=0a305f">
  <br>
  <a href="https://github.com/Dozno/localmood/releases"><img alt="GitHub" src="https://user-images.githubusercontent.com/69304392/148696068-0cfea65d-b18f-4685-82b5-329a330b1c0d.png" height="80"/></a>

</div>

# LocalMood

> **Fork notice:** LocalMood is a modified fork of
> [Mood Cairns](https://github.com/lcdcode/mood-cairns) by lcdcode. This is no
> longer a purely visual reskin: some app behavior has changed as well. It adds
> a first-run setup screen (name and theme selection), three design themes with
> distinct home layouts and bottom navigation, and marks every plotted chart
> value with a visible dot so all logged scales stay clear. Data handling, encrypted backups, and
> the offline privacy contract remain unchanged. For the original project,
> releases, and issue tracker, visit
> **https://github.com/lcdcode/mood-cairns**.

A private, fully offline Android mood tracker. Log how you're feeling against your own scales, with your own tags, in your own time windows, on your own device. View charts to track your feelings over time. Nothing is ever uploaded to any cloud service and there is no tracking. Backup sync, if you want to, is your responsibility (Syncthing works well - encrypted exported backups can be found in `Documents/MoodCairns/`).

## What it does

- **Custom scales.** Five built-in scales (Happiness, Anxiety, Stress, Boredom,
  Pain), each numeric and color-tagged. Add your own; archive the ones you
  don't want.
- **Prompt windows.** Define time-of-day windows (e.g. morning 08:00–12:00,
  evening 18:00–20:00). The app fires one notification per window per day at
  a randomized time inside it. Tap the notification to jump straight to the
  log entry screen.
- **History and charts.** Browse past entries, see per-scale trends over time.
  Every plotted value is drawn with a dot so single-point and short series stay
  visible for every logged scale.
- **Personal setup and three themes.** First-run setup asks for your name and
  lets you pick a design theme: Retro RPG (monochrome), Vibrant Dark Dashboard,
  or Editorial Minimalist. Each theme has its own palette, typography, home
  layout, and bottom-navigation styling. You can switch themes and change your
  name later in Settings.
- **Bottom navigation.** Jump between Home, History, Charts, and Settings from a
  theme-styled bottom navigation bar; detail screens keep their back button.
- **Encrypted backups.** Manual export writes an AES-GCM-encrypted JSON file
  to `Documents/MoodCairns/`. The encryption key is derived from a backup
  passphrase you choose (minimum 8 characters) with PBKDF2-HMAC-SHA256 (600k
  iterations) and a fresh per-backup salt embedded in the envelope, so any
  install — including a fresh one — can decrypt with the same passphrase.
  Backups from older versions, which were encrypted with the app PIN, still
  import — just enter that PIN as the passphrase. Drop a file manager or
  Syncthing on that folder if you want off-device copies.
- **PIN + biometric lock.** PIN-gated app entry, with optional biometric
  unlock. The PIN is hashed (PBKDF2, 600k iterations) before being stored, and
  the database key is wrapped under a key derived from it. Biometric unlock uses
  a hardware-backed Android Keystore key that requires a strong (Class 3)
  biometric for every unlock.

## Privacy contract

The app declares **no network permissions**. Without `INTERNET` the process
literally cannot open a socket — phone-home is impossible regardless of what
any included library tries to do. The build enforces this:

```
./gradlew :app:verifyNoNetworkDebug
```

fails if any merged-manifest permission ever names `INTERNET`,
`ACCESS_NETWORK_STATE`, `ACCESS_WIFI_STATE`, `CHANGE_NETWORK_STATE`, or
`CHANGE_WIFI_STATE`. This task is wired into every `assemble*` build.

If you want backups synced off-device, point Syncthing (or any file manager
that can sync a folder) at `Documents/MoodCairns/`.

## Tech stack

- Kotlin + Jetpack Compose, Material 3
- Hilt for DI, Room for storage, WorkManager for the daily rollover task,
  AlarmManager for the actual prompt fires (WorkManager's delayed work isn't
  reliable enough under Doze)
- Vico for charts
- commonmark-java for parsing journal Markdown (rendered by the app's own Compose code)
- AndroidX Security Crypto (`EncryptedSharedPreferences`) for PIN material
- `kotlinx.serialization` for the backup JSON envelope

## License

Copyright (C) 2026 lcdcode (Mood Cairns)

LocalMood is a modified fork of Mood Cairns. It is free software: you can
redistribute it and/or modify it under the terms 
of the GNU General Public License as published by the Free Software Foundation, either 
version 3 of the License, or (at your option) any later version. It is distributed 
WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or 
FITNESS FOR A PARTICULAR PURPOSE.

See LICENSE for details.

Bundled third-party components and their licenses are listed in
[THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md), which is also shown in the app under
About > Open-source licenses.
