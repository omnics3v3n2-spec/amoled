# ENGINEERING & ARCHITECTURAL REPORT // ADOnAI AMOLED TRUE-BLACK RENDERING & TACHOLO WEBVIEW INTEGRATION

## 1. Executive Summary
This report synthesizes the systems-level engineering analysis of the Android graphics stack, Framebuffer composition, Hardware Composer (HWC) optimization, and the integration of the **TACHOLO // Emit · Scan · Projector** and **ADOnAI // Phone.Edge Safe Sensor** HTML suites into the Jetpack Compose cockpit via Android WebView (`WebViewViewerScreen.kt`).

## 2. Key Architectural Findings
- **Dynamic Tonal Elevation Suppression:** Material 3 tonal elevation and Monet dynamic color HCT tones (`neutral1_900`) normally prevent true `#000000` output by blending grays. By overriding dynamic tokens and setting `surfaceTint = Color.Transparent`, true zero-luminance subpixel shutoff is achieved.
- **Hardware Composer & DPU Optimization:** Rendering full-screen `#000000` buffers enables HWC `SolidColor` plane optimizations, skipping DRAM memory fetches and maximizing OLED power savings.
- **WebView AMOLED Substrate Integration:** Embedded HTML5/WebGL visualization suites (`tacholo_projector.html` and `phone_edge.html`) are bundled in `app/src/main/assets/` and rendered with a forced `#000000` background in Android WebView.

## 3. Verification & Compliance
- **Compilation & Tests:** All Gradle builds, Kotlin compilation, and Robolectric test suites (`PixelFsmTest`) execute successfully.
- **Honesty & Provenance:** All surfaces retain their registered contracts while fully exposing interactive AMOLED option workflows.
