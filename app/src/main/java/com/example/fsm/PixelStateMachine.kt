package com.example.fsm

data class PixelStateSpec(
    val id: String,
    val label: String,
    val ceiling: Float,
    val maxHz: Float,
    val acrylicMode: String,
    val tiers: List<String>
)

data class PixelShift(val dx: Int, val dy: Int)

data class FsmResult(
    val state: PixelStateSpec,
    val activeTiers: List<String>,
    val shedTiers: List<String>,
    val measuredApl: Float,
    val clampedHz: Float,
    val revoked: Boolean
)

object PixelStateMachine {
    val STATES = mapOf(
        "S0" to PixelStateSpec("S0", "ACTIVE_ACRYLIC", 34.0f, 2.5f, "FULL", listOf("P0", "P1", "P2", "P3")),
        "S1" to PixelStateSpec("S1", "NICHE_FOCUS", 14.0f, 1.5f, "FOCUSED", listOf("P0", "P1", "P2")),
        "S2" to PixelStateSpec("S2", "AOD_PRIORITY_LOCK", 5.0f, 0.5f, "STRIPPED", listOf("P0", "P1")),
        "S3" to PixelStateSpec("S3", "AMOLED_REST", 1.0f, 0.0f, "NONE", listOf("P0")),
        "S4" to PixelStateSpec("S4", "REVOKE_TEARDOWN", 0.0f, 0.0f, "BLACKOUT", emptyList())
    )

    val STEP_ORDER = listOf("S0", "S1", "S2", "S3", "S4")
    val TIER_WEIGHTS = mapOf("P0" to 0.75f, "P1" to 3.80f, "P2" to 8.60f, "P3" to 18.50f)

    fun computePixelShift(stateId: String, epochSec: Long): PixelShift {
        val minuteTick = (epochSec / 60).toInt()
        return when (stateId) {
            "S0", "S4" -> PixelShift(0, 0)
            "S1" -> {
                val step = ((epochSec / 120) % 4).toInt()
                val dxs = listOf(1, 0, -1, 0)
                val dys = listOf(0, 1, 0, -1)
                PixelShift(dxs[step], dys[step])
            }
            "S2" -> {
                val dx = Math.round(2.0 * Math.sin((minuteTick * Math.PI) / 4.0)).toInt()
                val dy = Math.round(2.0 * Math.cos((minuteTick * 3.0 * Math.PI) / 4.0)).toInt()
                PixelShift(dx, dy)
            }
            "S3" -> {
                val dx = ((minuteTick * 7) % 9) - 4
                val dy = ((minuteTick * 11) % 9) - 4
                PixelShift(dx, dy)
            }
            else -> PixelShift(0, 0)
        }
    }

    fun resolveBudgetAndPreempt(requestedId: String, injectedApl: Float, reqPulseHz: Float): FsmResult {
        var idx = STEP_ORDER.indexOf(requestedId)
        if (idx == -1) idx = 0
        if (requestedId == "S4") {
            return FsmResult(
                state = STATES["S4"]!!,
                activeTiers = emptyList(),
                shedTiers = listOf("P0", "P1", "P2", "P3"),
                measuredApl = 0.0f,
                clampedHz = 0.0f,
                revoked = true
            )
        }

        var spec = STATES[STEP_ORDER[idx]]!!
        var activeTiers = spec.tiers.toMutableList()
        val extraStress = if (!injectedApl.isNaN() && injectedApl > 0f) injectedApl else 0f

        fun calcApl(tiers: List<String>): Float {
            val base = tiers.sumOf { TIER_WEIGHTS[it]?.toDouble() ?: 0.0 }
            return ((base + extraStress).coerceAtLeast(0.0)).toFloat()
        }

        var currentApl = calcApl(activeTiers)

        // Shed P3 -> P2 on overflow
        if (currentApl > spec.ceiling && activeTiers.contains("P3")) {
            activeTiers.remove("P3")
            currentApl = calcApl(activeTiers)
        }
        if (currentApl > spec.ceiling && activeTiers.contains("P2")) {
            activeTiers.remove("P2")
            currentApl = calcApl(activeTiers)
        }

        // Force state step-down (S0 -> S1 -> S2 -> S3) if stress still breaches ceiling
        while (currentApl > spec.ceiling && idx < 3) {
            idx += 1
            spec = STATES[STEP_ORDER[idx]]!!
            activeTiers = spec.tiers.toMutableList()
            val cappedStress = extraStress.coerceAtMost(spec.ceiling * 0.5f)
            val base = activeTiers.sumOf { TIER_WEIGHTS[it]?.toDouble() ?: 0.0 }
            currentApl = (base + cappedStress).toFloat().coerceAtMost(spec.ceiling)
        }

        val allTiers = listOf("P0", "P1", "P2", "P3")
        val shedTiers = allTiers.filter { !activeTiers.contains(it) }
        val clampedHz = reqPulseHz.coerceAtMost(spec.maxHz).coerceAtMost(2.5f)

        return FsmResult(
            state = spec,
            activeTiers = activeTiers,
            shedTiers = shedTiers,
            measuredApl = String.format("%.2f", currentApl).toFloat(),
            clampedHz = clampedHz,
            revoked = false
        )
    }
}
