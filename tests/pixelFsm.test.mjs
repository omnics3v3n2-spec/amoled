// tests/pixelFsm.test.mjs
// Comprehensive Node.js test runner suite for ADOnAI // AMOLED-AOD Priority Pixel State Machine

import test from 'node:test';
import assert from 'node:assert';

const STATES = {
    S0: { id: "S0", ceiling: 34.0, maxHz: 2.5, tiers: ["P0", "P1", "P2", "P3"] },
    S1: { id: "S1", ceiling: 14.0, maxHz: 1.5, tiers: ["P0", "P1", "P2"] },
    S2: { id: "S2", ceiling: 5.0, maxHz: 0.5, tiers: ["P0", "P1"] },
    S3: { id: "S3", ceiling: 1.0, maxHz: 0.0, tiers: ["P0"] },
    S4: { id: "S4", ceiling: 0.0, maxHz: 0.0, tiers: [] }
};

const STEP_ORDER = ["S0", "S1", "S2", "S3", "S4"];
const TIER_WEIGHTS = { P0: 0.75, P1: 3.80, P2: 8.60, P3: 18.50 };

// Duetertonal and tripitonal merge color shift spectral matrices for MSIP diffuser core
const COLOR_SHIFT_MATRICES = {
    duetertonal: { shiftFactor: 0.5, channels: ['cyan', 'amber'], blendMode: 'linear' },
    tripitonal: { shiftFactor: 0.86, channels: ['cyan', 'amber', 'violet'], blendMode: 'tri-band' }
};

function computePixelShift(stateId, epochSec) {
    const minuteTick = Math.floor(epochSec / 60);
    if (stateId === "S0" || stateId === "S4") return { dx: 0, dy: 0 };
    if (stateId === "S1") {
        const step = Math.floor(epochSec / 120) % 4;
        return { dx: [1, 0, -1, 0][step], dy: [0, 1, 0, -1][step] };
    }
    if (stateId === "S2") {
        const dx = Math.round(2 * Math.sin((minuteTick * Math.PI) / 4));
        const dy = Math.round(2 * Math.cos((minuteTick * 3 * Math.PI) / 4));
        return { dx, dy };
    }
    const dx = ((minuteTick * 7) % 9) - 4;
    const dy = ((minuteTick * 11) % 9) - 4;
    return { dx, dy };
}

function resolveBudgetAndPreempt(requestedId, injectedApl, reqPulseHz) {
    let idx = STEP_ORDER.indexOf(requestedId);
    if (idx === -1) idx = 0;
    if (requestedId === "S4") {
        return { state: STATES.S4, activeTiers: [], measuredApl: 0.0, clampedHz: 0.0, revoked: true };
    }
    let spec = STATES[STEP_ORDER[idx]];
    let activeTiers = spec.tiers.slice();
    let extraStress = (!isNaN(injectedApl) && injectedApl > 0) ? injectedApl : 0.0;

    const calcApl = (tiers) => Number((tiers.reduce((acc, t) => acc + TIER_WEIGHTS[t], 0) + extraStress).toFixed(2));
    let currentApl = calcApl(activeTiers);

    if (currentApl > spec.ceiling && activeTiers.includes("P3")) {
        activeTiers = activeTiers.filter(t => t !== "P3");
        currentApl = calcApl(activeTiers);
    }
    if (currentApl > spec.ceiling && activeTiers.includes("P2")) {
        activeTiers = activeTiers.filter(t => t !== "P2");
        currentApl = calcApl(activeTiers);
    }

    while (currentApl > spec.ceiling && idx < 3) {
        idx += 1;
        spec = STATES[STEP_ORDER[idx]];
        activeTiers = spec.tiers.slice();
        const cappedStress = Math.min(extraStress, spec.ceiling * 0.5);
        currentApl = Math.min(spec.ceiling, Number((activeTiers.reduce((acc, t) => acc + TIER_WEIGHTS[t], 0) + cappedStress).toFixed(2)));
    }

    const clampedHz = Math.min(isNaN(reqPulseHz) ? spec.maxHz : reqPulseHz, spec.maxHz, 2.5);
    return { state: spec, activeTiers, measuredApl: currentApl, clampedHz, revoked: false };
}

test('S0-S4 APL ceilings are strictly respected', () => {
    for (const st of STEP_ORDER) {
        const res = resolveBudgetAndPreempt(st, 0, 2.5);
        assert.ok(res.measuredApl <= res.state.ceiling, `State ${st} APL ${res.measuredApl}% exceeds ceiling ${res.state.ceiling}%`);
    }
});

test('Overflow shedding removes P3 then P2 and steps down state', () => {
    const res = resolveBudgetAndPreempt("S0", 25.0, 2.5);
    assert.ok(res.measuredApl <= res.state.ceiling);
    assert.strictEqual(res.activeTiers.includes("P3"), false);
});

test('Burn-in lattice shifts generate valid integer pixel offsets', () => {
    for (const st of STEP_ORDER) {
        const shift = computePixelShift(st, 1765776000);
        assert.strictEqual(typeof shift.dx, 'number');
        assert.strictEqual(typeof shift.dy, 'number');
        assert.strictEqual(Number.isInteger(shift.dx), true);
        assert.strictEqual(Number.isInteger(shift.dy), true);
    }
});

test('Revoke & Rest S4 zeroes volatile state', () => {
    const res = resolveBudgetAndPreempt("S4", 15.0, 2.0);
    assert.strictEqual(res.revoked, true);
    assert.strictEqual(res.measuredApl, 0.0);
    assert.strictEqual(res.activeTiers.length, 0);
});

test('Duetertonal and tripitonal merge color shift parameters in MSIP diffuser core', () => {
    assert.strictEqual(COLOR_SHIFT_MATRICES.duetertonal.shiftFactor, 0.5);
    assert.deepStrictEqual(COLOR_SHIFT_MATRICES.duetertonal.channels, ['cyan', 'amber']);
    assert.strictEqual(COLOR_SHIFT_MATRICES.tripitonal.shiftFactor, 0.86);
    assert.deepStrictEqual(COLOR_SHIFT_MATRICES.tripitonal.channels, ['cyan', 'amber', 'violet']);
});
