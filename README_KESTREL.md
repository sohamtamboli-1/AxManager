# Kestrel Drop-In Setup (Titan_X_Labs)

All UI tokens, components, strings, and docs for **Kestrel** (`com.titanxlabs.kestrel`) are already committed to this repository:

- `manager/src/main/java/frb/axeron/manager/ui/theme/KestrelTokens.kt`
- `manager/src/main/java/frb/axeron/manager/ui/component/KestrelComponents.kt`
- `manager/src/main/java/frb/axeron/manager/ui/component/KestrelFloatingNavBar.kt`
- `manager/src/main/res/values/kestrel_strings.xml`
- `KESTREL_UI_SPEC.md`

## Final Step: Add the Build & Release Workflow

1. Create `.github/workflows/kestrel-build.yml` (paste from `kestrel-build.yml`).
2. Go to **Settings → Actions → General → Workflow permissions** and enable **Read and write permissions**.
3. Open **Actions → Build & Release Kestrel APK → Run workflow**.
   It rebrands `applicationId` to `com.titanxlabs.kestrel` and `app_name` to `Kestrel`, builds with JDK 21 / SDK 36 / NDK 29.0.14206865, and publishes `Kestrel-debug.apk` under **Releases**.
