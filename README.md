# CreativeSuite - All-in-one Creative Suite

## Overview
CreativeSuite is an all-in-one creative app that includes features similar to:
- Adobe Photoshop (image editing)
- Adobe Lightroom (photo management)  
- Adobe Illustrator (vector graphics)
- Adobe Premiere Pro (video editing)
- Adobe After Effects (motion graphics)

**Note: Renamed from AntiAdobe to avoid trademark issues.**

## Quick Install

### Linux (git clone)
```bash
git clone https://github.com/xdguyissocoo/creative-suite.git
cd creative-suite

# Run desktop launcher
./bin/creativesuite

# Or build from source
cargo build --release
./bin/creativesuite
```

### Android (APK)
```bash
bash build.sh

# Install via ADB
adb install -r CreativeSuite.apk
```

## Build From Source

### Prerequisites
- Rust: `rustup install 1.77+` 
- Android SDK: `aapt2`, `javac`, `d8`, `apksigner`
- Git

### Linux Build
```bash
cargo build --release           # Build Rust core
./bin/creativesuite             # Run desktop launcher
```

### Android Build
```bash
bash build.sh                    # Builds CreativeSuite.apk
```

## Project Structure
```
creative-suite/
├── src/              # Rust source (engine, ffi, adblock)
├── app/              # Android Java/Kotlin source
├── build.sh          # Android build script
├── Cargo.toml        # Rust dependencies
├── lib/              # Linux shared library (libantiadobe_core.so)
├── bin/              # Linux desktop launcher script
├── share/applications/ # Desktop entry file
├── share/pixmaps/    # Application icon
├── target/           # Rust build output
├── CreativeSuite.apk  # Android package (built)
└── README.md         # This file
```

## Features
- **Image Editing**: Select, Brush, Vector tools
- **Video Editing**: Timeline with seek, play/pause, cuts, frame export
- **Settings Persistence**: Theme, grid snap, keyboard shortcuts
- **Cross-platform**: Same Rust core for Android and Linux
- **No Python Flet**: Native Rust + Android toolchain

## License
MIT - Free and open source

## GitHub
https://github.com/xdguyissocoo/creative-suite
