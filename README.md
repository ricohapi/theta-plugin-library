# RICOH THETA Plugin Library

Version: 4.1.0  

> [!NOTE]  
> Plugin Library 4.0.0 and later supports AndroidX. Please use 3.3.0 if you want to use old Android support libraries.

> [!IMPORTANT]  
> Plugin Library 4.1.0 and later requires `compileSdk` 36 or later and Android Gradle Plugin 8.9.1 or later in your plugin project, because it depends on the latest AndroidX libraries. Please use 4.0.1 if you cannot update your build environment.

> [!NOTE]  
> If you have any questions or encounter any issues, please visit [Discussions](https://github.com/ricohapi/awesome-theta/discussions?discussions_q=) and create a new discussion thread.

## Contents

* [Terms of Service](#terms)
* [Files included in the archive](#files)
* [Technical requirements for development](#requirements)
* [Contents of the Library](#library)
* [How to Use](#how_to_use)
* [Trademark Information](#trademark)

<a name="terms"></a>
## Terms of Service

> You agree to comply with all applicable export and import laws and regulations applicable to the jurisdiction in which the Software was obtained and in which it is used. Without limiting the foregoing, in connection with use of the Software, you shall not export or re-export the Software  into any U.S. embargoed countries (currently including, but necessarily limited to, Crimea – Region of Ukraine, Cuba, Iran, North Korea, Sudan and Syria) or  to anyone on the U.S. Treasury Department’s list of Specially Designated Nationals or the U.S. Department of Commerce Denied Person’s List or Entity List.  By using the Software, you represent and warrant that you are not located in any such country or on any such list.  You also agree that you will not use the Software for any purposes prohibited by any applicable laws, including, without limitation, the development, design, manufacture or production of missiles, nuclear, chemical or biological weapons.

By using the RICOH THETA Plugin Library, you are agreeing to the above and the license terms, [LICENSE.txt](LICENSE.txt).

Copyright &copy; 2018 Ricoh Company, Ltd.

<a name="files"></a>
## Files included in the archive

```
├── README.md:            This file
├── LICENSE.txt:          Files concerning the contract
├── library:              Plugin library
├── build.gradle:         Android Studio build script
├── gradle:               Android Studio build script
├── gradle.properties:    Android Studio build script
├── gradlew:              Android Studio build script
├── gradlew.bat:          Android Studio build script
├── repository:           maven repository
└── settings.gradle:      Android Studio build script
```

<a name="requirements"></a>
## Technical requirements for development

This Library has been tested under the following conditions.

### Camera

#### Hardware

* RICOH THETA V
* RICOH THETA Z1
* RICOH THETA X

### Development Environment

This Library has been confirmed to operate under the following conditions.

#### Operating System

* Windows 11

#### Development environment

* Android&trade; Studio (a version that supports Android Gradle Plugin 9.5)
* JDK 17 or later (the JDK bundled with Android Studio is recommended)
* Android Gradle Plugin Version 9.5.1
* Gradle Version 9.8.2
* Android&trade; SDK (API Level 36)
* compileSdk 36
* minSdk 25
* targetSdk 29 (for tests and lint)
* Java 11 (sourceCompatibility / targetCompatibility)

#### Libraries

* androidx.core:core 1.18.0
* androidx.appcompat:appcompat 1.8.0
* androidx.annotation:annotation 1.11.0
* net.danlew:android.joda 2.15.1
* org.apache.sanselan:sanselan 0.97-incubator

<a name="library"></a>
## Contents of the Library

* This plugin library provides following features.
    * Get KeyEvent for THETA V/Z1
    * Terminate Plugin
    * Control LED/OLED
    * Control speaker
    * Simple method to send THETA specified broadcast intent, please refer to ricoh.api website for detail.
    * Implement Camera API & MediaRecorder API interface for THETA X
        * theta360.hardware.Camera
        * theta360.media.MediaRecorder
        * etc.
    * Also implement Factory class wrapping Camera & MediaRecorder of THETA V/Z1 and THETA X.
* See also [theta-api-specs](https://github.com/ricohapi/theta-api-specs/tree/main/ricoh-theta-plugin) for API references of development plugin.

<a name="how_to_use"></a>
## How to Use

### Add repository

*  Add the theta-plugin-library repository to your build file

```java
allprojects {
    repositories {
        ...
        maven { url 'https://github.com/ricohapi/theta-plugin-library/raw/master/repository' }
    }
}
```
### Download

```
dependencies {
    implementation 'com.theta360:pluginlibrary:4.1.0'
}
```

### Date, time and time zone on THETA Z1 firmware 3.80.2 or later

THETA Z1 firmware 3.80.2 and later sets the time zone configured on the camera to Android OS.
(Older firmware keeps Android OS in UTC and holds the local date and time as if it were UTC.)
Plugin Library 4.1.0 and later switches the following processing according to the THETA model and the firmware version.

* `CameraSettings.setDateTimeZone()` / `getDateTimeZone()` / `getDateTimeZoneISO()`
    * THETA Z1 3.80.2 or later: the date and time are held as the actual UTC time and are converted with the held time zone.
* Video metadata (`Box`)
    * THETA Z1 3.80.2 or later: the time zone shift of the MP4 timestamps (`mvhd` / `tkhd` / `mdhd`) is skipped, because the MP4 file already has the actual UTC time.

To determine it correctly, set the THETA model and the firmware version before calling `CameraSettings.setDateTimeZone()`.

```java
CameraSettings.setThetaModel(ThetaModel.getValue(ThetaInfo.getThetaModelName()));
CameraSettings.setThetaFirmwareVersion(ThetaInfo.getThetaFirmwareVersion(context));
CameraSettings.setDateTimeZone(dateTimeZone);
```

You can also check it with `ThetaInfo.isOsTimeZoneApplied(context)` or `CameraSettings.isOsTimeZoneApplied()`.

### Build and publish the library

```
./gradlew :library:assembleRelease
./gradlew :library:publishReleasePublicationToLocalRepository
```

The library is published to the `repository` directory.

<a name="trademark"></a>
## Trademark Information

The names of products and services described in this document are trademarks or registered trademarks of each company.

* Android, Nexus, Google Chrome, Google Play, Google Play logo, Google Maps, Google+, Gmail, Google Drive, Google Cloud Print and YouTube are trademarks of Google Inc.
* Apple, Apple logo, Macintosh, Mac, Mac OS, OS X, AppleTalk, Apple TV, App Store, AirPrint, Bonjour, iPhone, iPad, iPad mini, iPad Air, iPod, iPod mini, iPod classic, iPod touch, iWork, Safari, the App Store logo, the AirPrint logo, Retina and iPad Pro are trademarks of Apple Inc., registered in the United States and other countries. The App Store is a service mark of Apple Inc.
* Bluetooth Low Energy and Bluetooth are trademarks or registered trademarks of US Bluetooth SIG, INC., in the United States and other countries.
* Microsoft, Windows, Windows Vista, Windows Live, Windows Media, Windows Server System, Windows Server, Excel, PowerPoint, Photosynth, SQL Server, Internet Explorer, Azure, Active Directory, OneDrive, Outlook, Wingdings, Hyper-V, Visual Basic, Visual C ++, Surface, SharePoint Server, Microsoft Edge, Active Directory, BitLocker, .NET Framework and Skype are registered trademarks or trademarks of Microsoft Corporation in the United States and other countries. The name of Skype, the trademarks and logos associated with it, and the "S" logo are trademarks of Skype or its affiliates.
* Wi-Fi™, Wi-Fi Certified Miracast, Wi-Fi Certified logo, Wi-Fi Direct, Wi-Fi Protected Setup, WPA, WPA 2 and Miracast are trademarks of the Wi-Fi Alliance.
* The official name of Windows is Microsoft Windows Operating System.
* All other trademarks belong to their respective owners.
