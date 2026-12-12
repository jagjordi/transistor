README
======

# Transistor - Simple Radio App
<img src="https://codeberg.org/y20k/transistor/raw/branch/master/metadata/en-US/images/icon.png" width="192" />

**Version 4.3.x ("The Width of a Circle")**

Transistor is an app with a minimalistic approach for listening to radio programs over the internet, which may not be to everyone's liking. It has no radio station discovery feature. Transistor only offers a very simple search option and it imports audio streaming links when you tap them in a web browser.

Transistor is free software. It is published under the [MIT open source license](https://opensource.org/licenses/MIT). Want to help? Please check out the notes in [CONTRIBUTE.md](https://codeberg.org/y20k/transistor/src/branch/master/CONTRIBUTE.md) first.

## Install Transistor
You can install Transistor via F-Droid or IzzyOnDroid.

[<img src="https://fdroid.gitlab.io/artwork/badge/get-it-on.png" alt="Get it on F-Droid" height="80">](https://f-droid.org/repository/browse/?fdid=org.y20k.transistor) [<img src="https://gitlab.com/IzzyOnDroid/repo/-/raw/master/assets/IzzyOnDroid.png" alt="Get it on IzzyOnDroid" height="80">](https://apt.izzysoft.de/packages/org.y20k.transistor/)

### This fork (with timeshift)
F-Droid and IzzyOnDroid carry the original app. To install this fork and get its updates, add it to [Obtainium](https://obtainium.imranr.dev/):

[<img src="https://raw.githubusercontent.com/ImranR98/Obtainium/main/assets/graphics/badge_obtainium.png" alt="Get it on Obtainium" height="80">](https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/jagjordi/transistor)

Or add `https://github.com/jagjordi/transistor` as an app source in Obtainium by hand. The fork uses the same app ID as the original but a different signing key, so uninstall the F-Droid or IzzyOnDroid version first.

APKs published on this fork's [GitHub Releases](https://github.com/jagjordi/transistor/releases) are built by GitHub Actions and signed with the following certificate.

```
SHA-256: 7E:2D:93:E3:0D:25:4A:CE:69:B5:A8:1B:30:4B:D3:06:AC:D1:B5:72:26:3A:E9:8E:D2:7E:96:7F:CC:22:BA:A7
```

### Android Auto
This fork lists your stations in Android Auto (and Android Automotive) under a "Stations" tab, with station images, search, and voice requests like "play Byte FM". Streams that can be rewound get a seek bar, buttons for 30 seconds back and forward, start of the hour and back to live, and show how far behind live they are playing.

Android Auto hides apps that were not installed from Google Play. To see Transistor in the car, open the Android Auto settings on the phone, tap "Version" ten times to unlock the developer settings, and enable "Unknown sources" there. (Obtainium users with Shizuku can instead enable "Set Google Play as installation source".)

## Verify APK
APKs published on Codeberg Releases are signed with the following certificate.

```
SHA-256: 61:05:14:5F:84:E5:CB:D6:97:F0:F6:E1:2C:97:77:04:2E:9B:2D:B6:67:A7:FF:0D:A4:12:F6:74:35:31:6D:D8
```

## Frequent Questions

### How can I add a radio station?
There are three ways to add a radio station to Transistor: Use Search, add playlist file address (M3U, PLS), enter a raw stream address.

### Where do the radio station search results come from?
Transistor searches the [radio-browser.info](http://www.radio-browser.info/) online database. You can help out the radio-browser.info community by [adding the missing station](http://www.radio-browser.info/gui/#!/add) to their database.

### Which audio formats are supported?
Transistor can play back streams encoded in MP3, AAC and Ogg/Opus. It also has experimental support for HLS streams.

### How can I curate the radio station list?
Use the swipe gesture to delete a radio station from the list. Further editing options can be enabled in Settings. If enabled, tap and hold a radio station to edit its name, image or streaming link.

## Screenshots (v4.3)
[<img src="https://codeberg.org/y20k/transistor/raw/branch/master/metadata/en-US/images/phoneScreenshots/01-transistor.png" width="360">](https://codeberg.org/y20k/transistor/raw/branch/master/metadata/en-US/images/phoneScreenshots/01-transistor.png)
[<img src="https://codeberg.org/y20k/transistor/raw/branch/master/metadata/en-US/images/phoneScreenshots/02-transistor.png" width="360">](https://codeberg.org/y20k/transistor/raw/branch/master/metadata/en-US/images/phoneScreenshots/02-transistor.png)

[<img src="https://codeberg.org/y20k/transistor/raw/branch/master/metadata/en-US/images/phoneScreenshots/03-transistor.png" width="360">](https://codeberg.org/y20k/transistor/raw/branch/master/metadata/en-US/images/phoneScreenshots/03-transistor.png)
[<img src="https://codeberg.org/y20k/transistor/raw/branch/master/metadata/en-US/images/phoneScreenshots/04-transistor.png" width="360">](https://codeberg.org/y20k/transistor/raw/branch/master/metadata/en-US/images/phoneScreenshots/04-transistor.png)

[<img src="https://codeberg.org/y20k/transistor/raw/branch/master/metadata/en-US/images/phoneScreenshots/05-transistor.png" width="360">](https://codeberg.org/y20k/transistor/raw/branch/master/metadata/en-US/images/phoneScreenshots/05-transistor.png)
[<img src="https://codeberg.org/y20k/transistor/raw/branch/master/metadata/en-US/images/phoneScreenshots/06-transistor.png" width="360">](https://codeberg.org/y20k/transistor/raw/branch/master/metadata/en-US/images/phoneScreenshots/06-transistor.png)