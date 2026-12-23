# Kestrel UI/UX Redesign Spec (Titan_X_Labs)

- **App Name:** Kestrel
- **Package ID (`applicationId`):** `com.titanxlabs.kestrel`
- **Internal Namespace:** `frb.axeron.manager` (kept for AxManager plugin & Shizuku-API compatibility)
- **Brand / Telegram:** Titan_X_Labs (`https://t.me/Titan_X_Labs`)
- **Upstream Base:** https://github.com/fahrez182/AxManager (Apache License 2.0)

## Visual System (SukiSU Nova-Inspired Material 3 Expressive)

- **Primary / Active Accent:** Steel Blue (`#3D6098` / `#4A6FA5`) — used on the Home hero status card (with concentric ring motif), About hero card, and floating bottom nav active pill.
- **Active Working State Card:** Soft Mint Green container with bold circular green checkmark badge.
- **Tag Pills:** Soft Lavender / Periwinkle with crisp uppercase micro-labels (`ADB`, `SHELL`, `SHIZUKU`, `WEBUI`, `UID 2000`).
- **Surfaces:** Cool off-white light surface (`#F7F7FA`) with tonal rounded cards (`20–24dp` corner radius) and dark-mode parity.

## Screen Mapping (Non-Root First)

1. **Bottom Navigation (`manager/src/main/java/frb/axeron/manager/ui/navigation/BottomBarDestination.kt`):**
   - Floating rounded capsule nav bar with 4 destinations: `Home`, `Privilege`, `Plugins` (with count badge), `Settings`.
   - Active tab rendered as a steel-blue pill with icon + label.
   - Optional toggle in Settings for the classic flat bottom bar.
2. **Home (`manager/src/main/java/frb/axeron/manager/ui/screen/Home.kt`):**
   - Large `Kestrel` header with top-left icon and top-right power/server action.
   - Hero status card (`Working` / `Stopped`), mode pill (`ADB` / `SHELL` / `ROOT`), version subtitle.
   - Two side-by-side rounded stat cards: privileged app count (`Apps`) and active module count (`Plugins`).
   - Grouped rounded info card: Manager version, server mode/version, Shizuku API status, device model, Android version/SDK, security patch, SELinux context, fingerprint.
3. **Privilege (`manager/src/main/java/frb/axeron/manager/ui/screen/Privilege.kt`):**
   - Pill-shaped search bar, `X of Y apps granted` count, dark active filter chips (`All`, `Allowed`, `Shizuku`, `System`).
   - Grouped rounded app rows with icon, name, package name, and lavender `SHELL` / `SHIZUKU` badge.
4. **App Profile (`manager/src/main/java/frb/axeron/manager/ui/screen/PrivilegeDetail.kt`):**
   - App header with icon, name, package name, and `UID` pill badge (e.g., `UID 2000`).
   - Toggle cards for access control, `Default` / `Custom` segmented pills, and non-root controls (force stop, clear cache, app-ops, runtime permissions).
5. **Plugins (`manager/src/main/java/frb/axeron/manager/ui/screen/plugin/Plugin.kt`, `PluginItem.kt`, `PluginList.kt`):**
   - Pill search bar, `X enabled · Y updatable` summary line.
   - Rounded plugin cards with toggle switch, `WEBUI` / `SHELL` tag pill, and `Uninstall` / `Action` pill buttons.
   - Extended `+ Install` FAB in soft periwinkle blue above the bottom bar.
6. **Flashing (`manager/src/main/java/frb/axeron/manager/ui/screen/Flash.kt`):**
   - Back bar with save-log icon, rounded monospace output card, custom **Kestrel** ASCII header.
7. **Settings & Extension Features (`manager/src/main/java/frb/axeron/manager/ui/screen/Settings.kt`, `Appearance.kt`, `Developer.kt`):**
   - Grouped tonal rounded cards with rounded-square icon containers (`UI Style`, `Language`, `Theme`, `Environment`, `Start on boot`, `Developer mode`, `About`).
   - Feature status pills (`Supported` / `Disabled`) adapted for non-root AxManager features (`AX-Stealth Mode`, `Shizuku API Compat`, `QuickShell`, `Settings Editor`).
8. **About (`manager/src/main/java/frb/axeron/manager/ui/screen/Settings.kt`):**
   - Steel-blue `Kestrel` hero card with icon and version badge.
   - Update toggle cards, `View source code at GitHub` (`https://github.com/sohamtamboli-1/AxManager`), and `Join our Telegram channel` (`https://t.me/Titan_X_Labs`).
