# LumaKey

[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg?style=flat-square)](./LICENSE)
[![Latest release](https://img.shields.io/github/v/release/Goblin-Mini/LumaKey?style=flat-square)](https://github.com/Goblin-Mini/LumaKey/releases)
[![GitHub stars](https://img.shields.io/github/stars/Goblin-Mini/LumaKey?style=flat-square)](https://github.com/Goblin-Mini/LumaKey/stargazers)
[![GitHub downloads](https://img.shields.io/github/downloads/Goblin-Mini/LumaKey/total?style=flat-square)](https://github.com/Goblin-Mini/LumaKey/releases)

**LumaKey** is an enhanced Android TV keyboard based on [LeanKeyboard](https://github.com/yuliskov/LeanKeyboard). It is designed for Android TV devices and set-top boxes, with remote-friendly navigation, voice input, clipboard tools, and additional customization options.

> **Original project:** [LeanKeyboard](https://github.com/yuliskov/LeanKeyboard)  
> The original project documentation is available in [READMEoriginal.md](./READMEoriginal.md).

## About LumaKey

LumaKey continues the LeanKeyboard-based project with additional features, compatibility improvements, and bug fixes while preserving its lightweight TV-oriented keyboard experience.

- **Project:** [Goblin-Mini/LumaKey](https://github.com/Goblin-Mini/LumaKey)
- **Original keyboard:** [yuliskov/LeanKeyboard](https://github.com/yuliskov/LeanKeyboard)
- **License:** MIT

---

## Screenshots

<p align="center">
  <img src="img/screenshots/settings.png" alt="LumaKey settings screen" width="48%">
  <img src="img/screenshots/layout.png" alt="LumaKey keyboard layout selection" width="48%">
</p>

<p align="center"><em>Settings and keyboard layout selection</em></p>

---

## Main features

- Designed for TV screens and Android TV devices
- Remote-control navigation
- Support for multiple keyboard languages
- Voice input
- Clipboard action buttons: Select All, Copy, Cut, Paste, and Clear
- Clipboard history
- Keyboard size adjustment and floating keyboard
- Light, dark, system, and Dynamic Color theme options
- Customizable keyboard layouts, including ABC layout
- Word learning and suggestions based on typing history
- Recent words and quick insertion of the last used word
- Accessibility options for handling text fields, physical keys, and remote voice buttons
- Compatibility options for older Android versions
- No root or Google Services required

## Additional features

- **Clipboard action row** with Select All, Copy, Cut, Paste, and Clear buttons
- **Clipboard history** to browse and insert recently copied or cut text
- **Learn Keyboard** learns words and word pairs while typing and uses them for suggestions
- **Last five words** for quick access to recently used words
- **Last word button** to insert the most recently used word
- **Clear word history** option in settings
- **Floating keyboard** and adjustable keyboard size
- **ABC layout** for supported languages
- **Japanese kana layouts:** hiragana and katakana, with kana transformation and Shift-layer characters
- **Theme options:** Light, Dark, System, and Dynamic Color (Android 12+)
- **Advanced settings** for troubleshooting
- **Legacy Android mode** for Android 4.4–6
- **Accessibility settings:**
  - **Text field detection** can show the keyboard when an application focuses a text field but does not request the input method
  - **Physical key detection** helps forward Enter, Alt, Shift, and Escape from an attached hardware keyboard
  - **Mic button interception** can start LumaKey voice input when the remote's voice/assist/search button is pressed while the keyboard is visible
- **Hide Activate Keyboard** and **Hide Accessibility** options to keep the main settings menu tidy

---

## Download and installation

Download the APK that matches your language from the [LumaKey Releases](https://github.com/Goblin-Mini/LumaKey/releases) page.

Available release variants:
- **EN** — English interface
- **EN+RU** — English and Russian
- **EN+UK** — English and Ukrainian

For installation over an existing version, use:

```bash
adb install -r LumaKey_EN+RU_v1.0.0_r.apk
```

You can also install the APK manually by opening it on your Android device. If Android blocks installation, allow installation from the app used to open the APK.

The **AAB** file in the release is intended for Google Play publishing. It cannot be installed directly like an APK.

## Tips

- Switch the keyboard language using the language button or by long-pressing the space bar.
- Long-press the language button to choose an available language.

---

## Accessibility setup

Accessibility features are optional and disabled by default.

1. Open **Settings → Accessibility** in LumaKey. Android's system Accessibility settings will open.
2. Find **LumaKey** in the list and enable its accessibility service.
3. Return to LumaKey's **Settings → Accessibility → Settings** and enable only the features you need.

Available options:
- **Text field detection** — shows the keyboard when a text field receives focus but the application does not request the keyboard.
- **Physical key detection** — forwards selected keys from an attached hardware keyboard when the system does not deliver them to the keyboard.
- **Intercept Mic Button** — while the keyboard is visible, uses the remote's voice/assist/search button to start LumaKey voice input. When the keyboard is hidden, the button retains its normal behavior.
- **Assign Mic Button** — captures the actual key code when a device's remote uses a non-standard microphone or AI button.

Disabling an individual option stops its behavior. Disabling the LumaKey accessibility service in Android stops all accessibility features.

---

## Debug logging

Debug logging is disabled by default.

1. Open **Settings → Misc → Advanced → Debug logging** in LumaKey and enable it.
2. Reproduce the issue.
3. Collect logs over ADB:

```bash
adb logcat -s LbImeService LeanbackImeService LbKbContainer LbKbController LbSuggestionsFactory LbCompat
```

Turn debug logging off when finished.

---

## Legacy Android mode

Legacy Android mode is intended for Android 4.4–6 and is disabled by default. If the keyboard crashes while typing or does not appear on an older device, open **Settings → Misc → Advanced** and enable **Legacy Android mode**.

The practical minimum is Android 4.4 (API 19). The setting takes effect the next time the keyboard is opened.

---

## Changelog

See [LumaKey Releases](https://github.com/Goblin-Mini/LumaKey/releases) for release notes and downloads.

## Credits

- **Original project:** [LeanKeyboard](https://github.com/yuliskov/LeanKeyboard) by [yuliskov](https://github.com/yuliskov)
- **Original contributors:** [aglt](https://github.com/aglt) (Icelandic language), [rabin111](https://github.com/rabin111) (Thai language)
- **Community history:** [LeanKeyboardF XDA thread](https://xdaforums.com/t/leankeyboardf.4799086/)
