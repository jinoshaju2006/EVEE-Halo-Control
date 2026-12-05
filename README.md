# EVEE Halo Control

An independent Android companion project for researching and controlling the Active Halo lighting on the Infinix Note 50s 5G (X6870).

## Current status

**Prototype / hardware driver not verified.** Infinix lists Active Halo Lighting on the Note 50s 5G, but this project does not yet have a confirmed third-party interface for controlling the physical LEDs. The app deliberately reports this limitation instead of pretending that UI changes operate the rear light.

## Planned features

- Manual Halo on/off and lighting presets (only after a compatible driver is verified)
- Music-reactive lighting
- Camera/video-recording lighting mode
- Gaming mode and app-aware rules
- Custom lighting duration and automatic rules
- Android 16 compatibility
- Debug APK built by GitHub Actions

## Build

The GitHub Actions workflow **Android APK** builds a debug APK on pushes and manual runs. Download it from the workflow run's Artifacts section.

## Device target

- Infinix Note 50s 5G, model X6870
- Android 16 / XOS (firmware-dependent)

## Important

Hardware control is firmware-specific and may require a supported system service or a user-authorized bridge. No root access, hidden permission bypass, or unsupported system modification is assumed. Until the hardware interface is verified on the target phone, the app remains in a clearly labelled compatibility/prototype state.

## License

MIT

Build workflow trigger checked: Android APK builds on pushes to `main`.
