# ADOnAI // AMOLED-AOD PRIORITY PIXEL STATE MACHINE SUITE & TACHOLO WEBVIEW INTEGRATION

## Executive Summary & Provenance Invariant
This research report documents the architecture, finite state machine (FSM) telemetry governor, Surface Registry mapping, and Android WebView integration for the **ADOnAI // AMOLED-AOD Priority Pixel State Machine Suite**.

All registered project surfaces—including the newly integrated **TACHOLO // Emit · Scan · Projector** and **ADOnAI // Phone.Edge Safe Sensor Emit-Scan**—adhere strictly to the `acrylic · AMOLED · niche · resolver` shared grammar.

---

## 1. Shared Grammar Specifications
1. **AMOLED (Substrate):** True `#000000` (`rgb(0,0,0)`) dead-pixel void baseline. Zero full-screen gray washes, zero ambient drop-shadows on void regions, and zero sub-threshold alpha bleed (`alpha < 0.04` snaps to `#000000`).
2. **Acrylic (Active Plane):** Thin, high-contrast hairline borders (`1px`), refractive specular edge highlights, and layered translucent cards permitted only within active pixel emission ceilings.
3. **Niche (Scoped Slot):** Bounded functional micro-surfaces (1-bit glyphs, status pips, CCA axis ticks, deploy-gate latches) that survive state step-downs when surrounding acrylic planes are shed.
4. **Resolver (Deterministic Governor):** Pure state-machine arbiter measuring real-time lit-pixel ratio / Average Picture Level (APL), enforcing priority preemption (`P0` > `P1` > `P2` > `P3`), scheduling burn-in pixel-shift offsets, and resolving `DETAIL →` inspection routes.

---

## 2. Finite State Machine (FSM) Specification
| State | Lit-Pixel / APL Ceiling | Max Optical Pulse | Acrylic Planes | Burn-In Lattice Shift | Active Priority Tiers |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **`S0: ACTIVE_ACRYLIC`** | `<= 34.0%` | `<= 2.5 Hz` | Full layered acrylic + borders | `0px` (locked grid) | `P0, P1, P2, P3` |
| **`S1: NICHE_FOCUS`** | `<= 14.0%` | `<= 1.5 Hz` | Focused card only; peers collapse to 1px rails | `±1px` / 120s | `P0, P1, P2` |
| **`S2: AOD_PRIORITY_LOCK`** | `<= 5.0%` | `<= 0.5 Hz` | Stripped (`#000000` fill, wireframe/glyphs only) | `±2px` Lissajous / 60s | `P0, P1` |
| **`S3: AMOLED_REST`** | `<= 1.0%` | `0.0 Hz` (static) | None; monochrome sentinel pips + clock/hash | `±4px` prime-step / 60s | `P0` only |
| **`S4: REVOKE_TEARDOWN`** | `0.0%` (`#000000`) | `0.0 Hz` | Zeroed volatile buffers; immediate blackout | N/A | None (halted) |

---

## 3. WebView Integration of Tacholo & Phone.Edge AMOLED Options
The Android application has been patched to include **TACHOLO // Emit · Scan · Projector** (`tacholo_projector.html`) and **ADOnAI // Phone.Edge Safe Sensor** (`phone_edge.html`) as first-class AMOLED WebView options.

- **Embedded Android WebView (`WebViewViewerScreen.kt`)**: Configured with true `#000000` AMOLED background, hardware acceleration, full JavaScript and DOM storage support, and zero-margin asset loading (`file:///android_asset/...`).
- **Surface Registry & Cockpit Launch**: Both HTML suites are fully integrated into `SurfaceRegistry` and can be launched instantly from the cockpit suite cards or quick action buttons.

---

## 4. APK Packaging & Security Invariants
- `NETWORK_EXFIL = false`
- `STORAGE_PERSIST = false` (volatile in-memory state buffer only)
- `CLIENT_COMMIT = false`
- **TrustGate & REVOKE & REST**: Zeroes volatile telemetry/sensor ring buffers and transitions unconditionally to `S4: REVOKE_TEARDOWN`.
