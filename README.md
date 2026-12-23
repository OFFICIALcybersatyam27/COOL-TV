# JARVIS SKYDIVE TV

Android TV launcher starter project for the Airtel Xstream 4K Box (XstreamlPTV2-SM), targeting a standard Android TV-compatible installation. Creator credit is included in the launcher footer and app identity:

**Created by OFFICIAL_cyber_satyam27**

## Current features
- Native Android Activity, not a web page wrapper.
- Android TV / Leanback launch intent plus HOME intent so Android may offer it as a home app where the device permits.
- Remote-friendly focusable app tiles.
- Lists launchable Leanback apps first, with standard launcher apps as fallback.
- Dark blue/purple Skydive-inspired interface.
- No root, ADB, Shizuku, firmware changes, or administrator-policy bypass.

## Important limitations
- This is source code, not a prebuilt APK. The current build environment did not include the Android SDK or Gradle, so an APK could not be compiled or tested here.
- Airtel may restrict third-party HOME apps or app visibility. The launcher cannot override those policies.
- Android package visibility and app launch behavior vary by firmware. The `QUERY_ALL_PACKAGES` declaration is used because a launcher needs to discover installed apps; some managed firmware may still filter results.
- It does not uninstall apps, clear system caches, change protected system settings, or enable debugging. Those actions require separate user/system permissions and should not be automated by a launcher.

## Build
1. Open this folder in Android Studio on a computer with Android SDK Platform 35 installed.
2. Let Android Studio sync Gradle.
3. Build > Build Bundle(s) / APK(s) > Build APK(s).
4. Install the resulting debug APK using a method supported by your TV. USB debugging is not required if you can install the APK through an allowed app-install method, but the TV may block sideloading.

Package: `com.officialcybersatyam27.jarvisskydive`
Min Android: API 23
Target SDK: API 28 (chosen to keep broad compatibility with older TV firmware; Android's package visibility behavior still applies on newer versions).


## Build an APK in GitHub Actions (no local Android SDK required)

1. Upload this project folder to a new GitHub repository.
2. Open the repository's **Actions** tab and allow workflows if GitHub asks.
3. Run **Build JARVIS SKYDIVE TV APK** (or push to `main` / `master`).
4. When the workflow finishes successfully, open its run, scroll to **Artifacts**, and download `JARVIS-SKYDIVE-TV-debug-apk`.
5. Extract the artifact to obtain `app-debug.apk`.

This workflow is included at `.github/workflows/build-android-tv.yml`. The APK still needs testing on the target Airtel box. The app does not bypass Airtel administrator restrictions or remove protected system apps.
