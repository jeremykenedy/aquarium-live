<p align="center">
    <picture>
        <source media="(prefers-color-scheme: dark)" srcset="art/banner-dark.svg">
        <source media="(prefers-color-scheme: light)" srcset="art/banner-light.svg">
        <img src="art/banner-light.svg" alt="aquarium-live" width="800">
    </picture>
</p>

<p align="center">A silent, offline aquarium for Fire TV, Android TV and Google TV. Watch real reef fish in full HD, with an optional moving clock.</p>

<p align="center"><strong><a href="https://github.com/jeremykenedy/fire-tv-toolkit#desktop-app">Install with Fire TV Toolkit</a></strong><br>Download Toolkit for macOS, Windows or Linux, connect your TV and open <a href="https://github.com/jeremykenedy/fire-tv-toolkit/blob/main/docs/DESKTOP.md#install-all-screensavers">Screensavers</a>.</p>

<p align="center">
    <a href="https://github.com/jeremykenedy/aquarium-live/releases/latest"><img src="https://img.shields.io/github/v/release/jeremykenedy/aquarium-live?label=Release" alt="Latest release"></a>
    <a href="https://github.com/jeremykenedy/aquarium-live/releases"><img src="https://img.shields.io/github/downloads/jeremykenedy/aquarium-live/total?label=Downloads" alt="Total release downloads"></a>
    <a href="https://github.com/jeremykenedy/aquarium-live/actions/workflows/tests.yml"><img src="https://github.com/jeremykenedy/aquarium-live/actions/workflows/tests.yml/badge.svg" alt="Tests"></a>
    <a href="https://github.com/jeremykenedy/aquarium-live/actions/workflows/style.yml"><img src="https://github.com/jeremykenedy/aquarium-live/actions/workflows/style.yml/badge.svg" alt="Code style"></a>
    <a href="https://github.com/jeremykenedy/aquarium-live/actions/workflows/docs.yml"><img src="https://github.com/jeremykenedy/aquarium-live/actions/workflows/docs.yml/badge.svg" alt="Documentation"></a>
    <a href="https://github.com/jeremykenedy/aquarium-live/actions/workflows/security.yml"><img src="https://github.com/jeremykenedy/aquarium-live/actions/workflows/security.yml/badge.svg" alt="Security"></a>
    <a href="LICENSE"><img src="https://img.shields.io/badge/License-MIT-yellow.svg" alt="License: MIT"></a>
</p>

<p align="center">
    <a href="https://github.com/jeremykenedy"><img src="https://img.shields.io/github/followers/jeremykenedy?label=Follow%20me&amp;style=social" alt="Follow me on GitHub"></a>
    <a href="https://github.com/jeremykenedy/aquarium-live" title="Open the repository and click Star"><img src="https://img.shields.io/badge/Star-this%20repo-yellow?logo=github&amp;style=social" alt="Star this repo"></a>
    <a href="https://github.com/jeremykenedy/aquarium-live/stargazers"><img src="https://img.shields.io/github/stars/jeremykenedy/aquarium-live?style=social" alt="Star aquarium-live on GitHub"></a>
    <a href="https://github.com/sponsors/jeremykenedy" title="Sponsor jeremykenedy"><img src="https://img.shields.io/badge/Sponsor-jeremykenedy-ea4aaa?logo=githubsponsors&amp;logoColor=white" alt="Sponsor jeremykenedy"></a>
</p>

## Table of Contents

- [Features](#features)
- [Screenshots](#screenshots)
- [Requirements](#requirements)
- [Installation](#installation)
- [Platform support](#platform-support)
- [Documentation](#documentation)
- [License](#license)

## Features

| Feature | What it does | Guide |
| --- | --- | --- |
| Filmed reef | Plays a silent 61-second loop at 1080p and 24 frames per second, entirely offline. | [Footage](docs/FOOTAGE.md) |
| Opening shot | Start with clownfish, bannerfish, a porcupinefish or a yellowbar angelfish, or choose Random. | [Playback](docs/CONFIGURATION.md#filmed-reef) |
| Display | Dim the picture or turn on a moving clock. | [Display](docs/CONFIGURATION.md#display) |
| Simulated tank | Turn off Filmed reef to use the original tank with your saved settings. | [Scenes](docs/CONFIGURATION.md#scenes) |

## Screenshots

<table>
  <tr>
    <td><a href="art/screenshots/reef-clownfish-1920.png"><img src="art/screenshots/reef-clownfish-1920.png" alt="Clownfish swimming among coral on Fire TV"></a><br>Clownfish on Fire TV</td>
    <td><a href="art/screenshots/reef-porcupinefish-1920.png"><img src="art/screenshots/reef-porcupinefish-1920.png" alt="Porcupinefish above the reef with a clock"></a><br>Optional clock</td>
    <td><a href="art/screenshots/reef-settings-1920.png"><img src="art/screenshots/reef-settings-1920.png" alt="Filmed reef controls on Google TV"></a><br>Playback settings</td>
  </tr>
</table>

[Download the full loop](https://raw.githubusercontent.com/jeremykenedy/aquarium-live/main/res/raw/reef.mp4) or see the [footage credits](docs/FOOTAGE.md). The clock and settings captures are from the Google TV emulator.

## Requirements

Use a Fire TV, Android TV or Google TV running Android 5.1 or later with H.264 playback at 1080p and OpenGL ES 2.0. To sideload the APK, enable debugging and connect [adb](https://developer.android.com/tools/adb) to the TV.

## Installation

Download the signed APK and checksum from the [latest release](https://github.com/jeremykenedy/aquarium-live/releases/latest). With one TV connected, run

```sh
shasum -a 256 -c aquarium-live.apk.sha256
adb install -r aquarium-live.apk
```

Open **Aquarium Live > Preview**. Press a remote button to return. **Filmed reef** starts on, including after an upgrade. [Set Aquarium Live as the idle screensaver](docs/INSTALLATION.md#4-set-it-as-the-screensaver) when ready.

## Platform support

| Platform | Filmed reef verification |
| --- | --- |
| Fire OS 7 and 8 | Preview and looping on physical TVs |
| Google TV 14 | Settings, preview and automatic idle activation on an emulator |
| Other Android TV devices | The new video mode has yet to be verified on those devices |

## Documentation

| Guide | Covers |
|-------|--------|
| [Installation](docs/INSTALLATION.md) | Downloading and checking a release, installing, setting the screensaver, upgrading, uninstalling |
| [Configuration](docs/CONFIGURATION.md) | Every setting, Random and Surprise me, schools and sea-life numbers, recipes, settings screenshots |
| [Troubleshooting](docs/TROUBLESHOOTING.md) | When it does not start, install errors, smoothness, brightness |
| [Architecture](docs/ARCHITECTURE.md) | How the simulation, art, rendering and frame pacing work |
| [Building](docs/BUILDING.md) | Building and signing the APK without Gradle |
| [Testing](docs/TESTING.md) | The automated tests, coverage and device testing |
| [Releasing](docs/RELEASING.md) | Publishing a release with its checksum |
| [CI](docs/CI.md) | The GitHub Actions workflows, their secrets, and the code-quality services |
| [Footage](docs/FOOTAGE.md) | Sources, edits and CC BY-SA 4.0 terms for the reef film and stills |
| [Integrations](docs/INSTALLATION.md#integrations) | Android screensaver, TV launcher and release downloads |
| [Changelog](CHANGELOG.md) | Changes by version |

## License

This package is open-sourced software licensed under the [MIT license](LICENSE).
