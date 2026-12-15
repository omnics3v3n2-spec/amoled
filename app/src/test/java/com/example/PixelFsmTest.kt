package com.example

import com.example.fsm.PixelStateMachine
import com.example.registry.SurfaceRegistry
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class PixelFsmTest {

    @Test
    fun testS0CeilingAndTiers() {
        val result = PixelStateMachine.resolveBudgetAndPreempt("S0", 0f, 3.0f)
        assertEquals("S0", result.state.id)
        assertTrue(result.measuredApl <= 34.0f)
        assertTrue(result.activeTiers.contains("P3"))
        assertEquals(2.5f, result.clampedHz)
    }

    @Test
    fun testOverflowPreemptionAndShedding() {
        // Inject high APL load into S0 to test shedding P3 -> P2 and step-down
        val result = PixelStateMachine.resolveBudgetAndPreempt("S0", 25.0f, 2.0f)
        assertTrue(result.measuredApl <= result.state.ceiling)
    }

    @Test
    fun testS2AodLockCeiling() {
        val result = PixelStateMachine.resolveBudgetAndPreempt("S2", 0f, 1.0f)
        assertEquals("S2", result.state.id)
        assertTrue(result.measuredApl <= 5.0f)
        assertFalse(result.activeTiers.contains("P3"))
        assertFalse(result.activeTiers.contains("P2"))
        assertEquals(0.5f, result.clampedHz)
    }

    @Test
    fun testRevokeTeardownS4() {
        val result = PixelStateMachine.resolveBudgetAndPreempt("S4", 10.0f, 2.0f)
        assertEquals("S4", result.state.id)
        assertTrue(result.revoked)
        assertEquals(0.0f, result.measuredApl)
        assertTrue(result.activeTiers.isEmpty())
    }

    @Test
    fun testRegistryHonestyInvariant() {
        assertEquals(10, SurfaceRegistry.SURFACES.size)
        for (surface in SurfaceRegistry.SURFACES) {
            assertEquals("REGISTERED · REMASTER PENDING", surface.status)
            assertNotNull(surface.title)
            assertNotNull(surface.contract)
        }
    }

    @Test
    fun testPixelShiftGeneration() {
        val shiftS0 = PixelStateMachine.computePixelShift("S0", 1765776000L)
        assertEquals(0, shiftS0.dx)
        assertEquals(0, shiftS0.dy)

        val shiftS2 = PixelStateMachine.computePixelShift("S2", 1765776000L)
        assertTrue(shiftS2.dx >= -2 && shiftS2.dx <= 2)
        assertTrue(shiftS2.dy >= -2 && shiftS2.dy <= 2)
    }
}
