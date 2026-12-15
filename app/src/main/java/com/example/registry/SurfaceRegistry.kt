package com.example.registry

data class RegisteredSurface(
    val id: String,
    val category: String,
    val title: String,
    val status: String = "REGISTERED · REMASTER PENDING",
    val tier: String,
    val ismpPeer: String,
    val nicheGlyph: String,
    val contract: String,
    val hiddenLink: String? = null
)

data class IsmpRoute(
    val seq: Int,
    val src: String,
    val dst: String,
    val op: String,
    val payload: String
)

object SurfaceRegistry {
    val SURFACES = listOf(
        RegisteredSurface(
            id = "tacholo",
            category = "AMOLED OPTION",
            title = "TACHOLO // Emit · Scan · Projector",
            tier = "P0",
            ismpPeer = "-> etch.engine",
            nicheGlyph = "AMOLED:0x00 | LASER:Z-SLICE",
            contract = "Volumetric emitter cone, tomographic laser sweep, Z0-Z4 virtual acrylic stack and persistent Z1 etch canvas in WebView.",
            hiddenLink = "tacholo_projector.html"
        ),
        RegisteredSurface(
            id = "phoneedge",
            category = "AMOLED OPTION",
            title = "ADOnAI // Phone.Edge Safe Sensor",
            tier = "P0",
            ismpPeer = "-> ForgeMonitor",
            nicheGlyph = "SENSOR:SAFE | PULSE:<=2.5Hz",
            contract = "Safe-sensor emit-scan membrane, opt-in ephemeral sensor buffers, TrustGate guardrails and #000000 AMOLED substrate.",
            hiddenLink = "phone_edge.html"
        ),
        RegisteredSurface(
            id = "autosui",
            category = "GAME / SIM",
            title = "AUTOSUI Arena + Assembly",
            tier = "P1",
            ismpPeer = "<- Exchange Synth",
            nicheGlyph = "HASH:7F3A9C02 | ΔΔ<=0.5Hz",
            contract = "Self-assembly game, film-feed multiplexer, natural hashing, ΔΔ color shift and unfolding acrylic environment."
        ),
        RegisteredSurface(
            id = "etch",
            category = "RENDER ENGINE",
            title = "etch.visual / etch.engine",
            tier = "P1",
            ismpPeer = "<- DeployGate (hidden)",
            nicheGlyph = "DENS3:0x00 | DELTA:LOCKED",
            contract = "Layered acrylic/glass visual computing, DENS3 scene semantics, DELTA mutation, material system and renderer adapters."
        ),
        RegisteredSurface(
            id = "reux",
            category = "COMPATIBILITY",
            title = "ReUX",
            tier = "P1",
            ismpPeer = "<- HERCULES Copilot",
            nicheGlyph = "ABI:[HOST|PROOT|APK]",
            contract = "Cross-platform compatibility HUD, live scan concepts and Android distro compatibility surface."
        ),
        RegisteredSurface(
            id = "deploygate",
            category = "BUILD / DEPLOY",
            title = "ADONAI LocalBuild / DeployGate",
            tier = "P0",
            ismpPeer = "-> etch.engine",
            nicheGlyph = "L1..L7:[1111111] | GUARDED",
            contract = "Seven-layer build dashboard, guarded pipeline, DeployGate validation, audit log and hidden etch.engine surface.",
            hiddenLink = "etch.engine"
        ),
        RegisteredSurface(
            id = "exchangesynth",
            category = "SYNTH / CONTROL",
            title = "Exchange Synth",
            tier = "P1",
            ismpPeer = "-> AUTOSUI mode",
            nicheGlyph = "ILOCK:1 | CCA:(0,0,0)",
            contract = "Exchange synthesizer UI with state control, interlocks, AutoSUI rendering mode and CCA axes work.",
            hiddenLink = "AUTOSUI rendering mode"
        ),
        RegisteredSurface(
            id = "phoneedge_native",
            category = "EDGE / SENSOR",
            title = "PHONE.EDGE (Native)",
            tier = "P0",
            ismpPeer = "-> ForgeMonitor",
            nicheGlyph = "OPT-IN:OFF | VOLATILE:CLEAN",
            contract = "Phone-as-edge environment, experiment manifest, sensor calibration and confidence logic."
        ),
        RegisteredSurface(
            id = "forgemonitor",
            category = "MONITORING",
            title = "ForgeMonitor + SystemPulse",
            tier = "P0",
            ismpPeer = "<- PHONE.EDGE",
            nicheGlyph = "PULSE:QUIET | HEADROOM:OK",
            contract = "Quiet-theme monitoring and cockpit surfaces originating from the game/simulation utility work."
        ),
        RegisteredSurface(
            id = "hercules",
            category = "COPILOT / HUB",
            title = "HERCULES Copilot",
            tier = "P0",
            ismpPeer = "-> ReUX [C3=null]",
            nicheGlyph = "C1+C2 | C3=null | READY",
            contract = "Copilot/renderer hub in the C1+C2, C3=null family, connected to recovery and operator-surface work."
        )
    )

    val ISMP_ROUTES = listOf(
        IsmpRoute(1, "deploygate", "etch", "HIDDEN_SURFACE_HANDSHAKE", "L1..L7=GUARDED -> DENS3:LOCKED"),
        IsmpRoute(2, "exchangesynth", "autosui", "AUTOSUI_MODE_INTERLOCK", "ILOCK=1 | CCA:(0,0,0) -> ΔΔ<=0.5Hz"),
        IsmpRoute(3, "phoneedge", "forgemonitor", "VOLATILE_CONFIDENCE_TICK", "OPT-IN:OFF | BUF:VOLATILE -> QUIET_PULSE"),
        IsmpRoute(4, "hercules", "reux", "RECOVERY_OPERATOR_LATCH", "C1+C2 | C3=null -> ABI:[HOST|PROOT|APK]")
    )
}
