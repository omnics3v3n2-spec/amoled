# RESEARCH & ENGINEERING PROMPT BUNDLE // UNIVERSAL ANDROID GLOBAL AMOLED (#000000)

## Overview
This research bundle contains modular, ready-to-deploy system and task specifications for enforcing deterministic sRGB(0,0,0) pixel shutoff across all four layers of the Android graphics stack without breaking UI legibility or Hardware Composer (HWC) offload.

## How to Use This Bundle
- **Placeholders:** Replace bracketed variables like `[ANDROID_VERSION]`, `[OEM_SKIN]`, or `[PRIVILEGE_LEVEL]` before execution, or let the terminal/coding agent auto-detect.
- **Chaining:** Start with Prompt 1 (Master Diagnostic & Strategy) to audit a target device, then execute subsequent prompts corresponding to privilege level (No-Root ADB, Shizuku, Magisk, or KernelSU).

---

## Prompt 1: Master Device Diagnostic & Universal Strategy Generator (Any Android Device)
**Use case:** Audit a target Android device (OS version, OEM skin, privilege level) to generate an exact, zero-brick global `#000000` execution plan across Framework, App, Renderer, and HWC layers.

### Target Execution Invariants:
1. **Framework RROs:** Inspect / data / resource-cache / and Fabricated Runtime Resource Overlays (FRROs) targeting `android` and `com.android.systemui`.
2. **App Toolkit Tonal Suppression:** Verify Material 3 surfaceContainer and tonal elevation suppression (`surfaceTint = Color.Transparent`).
3. **Hardware Composer (HWC) Verification:** Query `dumpsys SurfaceFlinger` to confirm layers leverage `DEVICE` or `SOLID_COLOR` composition without unnecessary GPU client fallback.
