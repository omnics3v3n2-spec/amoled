package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fsm.PixelStateMachine
import com.example.registry.SurfaceRegistry

@Composable
fun CockpitSuiteScreen(viewModel: CockpitViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val epochSec = System.currentTimeMillis() / 1000
    val shift = PixelStateMachine.computePixelShift(uiState.fsmStateId, epochSec)
    val resolved = PixelStateMachine.resolveBudgetAndPreempt(
        uiState.fsmStateId,
        uiState.injectedApl,
        if (uiState.fsmStateId == "S2") 0.5f else 2.5f
    )

    val activeRoute = SurfaceRegistry.ISMP_ROUTES[uiState.ismpCursor % SurfaceRegistry.ISMP_ROUTES.size]

    // Colors & Palettes (Duetertonal vs Tripitonal merge mode)
    val voidBlack = Color(0xFF000000)
    val phosphorCyan = Color(0xFF38BDF8)
    val sentinelAmber = Color(0xFFF59E0B)
    val guardedEmerald = Color(0xFF10B981)
    val revokeCrimson = Color(0xFFEF4444)
    val acrylicViolet = Color(0xFFA78BFA)
    
    // Merge color shift factors
    val shiftFactor = if (uiState.colorMode == "duetertonal") 0.5f else 0.86f
    
    val textMuted = Color(0xFF64748B)
    val textPrimary = Color(0xFFE2E8F0)
    val hairline = when (uiState.fsmStateId) {
        "S2", "S3" -> Color(0xFF1E293B)
        else -> Color(0x33FFFFFF)
    }

    if (uiState.activeAsset != null) {
        WebViewViewerScreen(
            assetFileName = uiState.activeAsset!!,
            title = if (uiState.activeAsset!!.contains("tacholo")) "TACHOLO EMIT-SCAN PROJECTOR" else "PHONE.EDGE SAFE SENSOR",
            onBack = { viewModel.openWebViewAsset(null) }
        )
        return
    }

    if (uiState.showCanvasDiagram) {
        PixelStateMachineCanvasScreen(viewModel = viewModel) {
            viewModel.toggleCanvasDiagram()
        }
        return
    }

    if (uiState.revoked || uiState.fsmStateId == "S4") {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(voidBlack)
                .clickable { viewModel.setState("S0") },
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "S4: REVOKE_TEARDOWN // BLACKOUT",
                    color = revokeCrimson,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Volatile buffers zeroed. C3=null. Tap anywhere to wake.",
                    color = textMuted,
                    fontSize = 11.sp
                )
            }
        }
        return
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(voidBlack)
    ) {
        // MSIP Diffuser Core: Duetertonal / Tripitonal Mesh Passage Overlay (APL Auditor)
        if (uiState.showHeatmap) {
            Canvas(modifier = Modifier.fillMaxSize().testTag("apl_auditor_mesh_overlay")) {
                val w = size.width
                val h = size.height
                // Dead-pixel void background strictly #000000
                drawRect(color = voidBlack)

                if (uiState.colorMode == "tripitonal") {
                    // Tri-band merge: Cyan, Amber, Violet
                    drawRect(color = acrylicViolet.copy(alpha = 0.22f * shiftFactor))
                    drawCircle(color = phosphorCyan.copy(alpha = 0.35f * shiftFactor), radius = w * 0.42f, center = Offset(w * 0.35f, h * 0.45f))
                    drawCircle(color = sentinelAmber.copy(alpha = 0.45f * shiftFactor), radius = w * 0.25f, center = Offset(w * 0.7f, h * 0.3f))
                } else {
                    // Duetertonal merge: Dual-channel cyan & amber palette
                    drawCircle(color = phosphorCyan.copy(alpha = 0.40f * shiftFactor), radius = w * 0.45f, center = Offset(w * 0.4f, h * 0.4f))
                    drawCircle(color = sentinelAmber.copy(alpha = 0.40f * shiftFactor), radius = w * 0.30f, center = Offset(w * 0.6f, h * 0.35f))
                }

                // P0 Critical Invariant Layer (Crimson) - invariant across color modes
                drawCircle(color = revokeCrimson.copy(alpha = 0.65f), radius = w * 0.12f, center = Offset(w * 0.5f, h * 0.15f))
            }
        }

        // Lattice stage shifted by (shift.dx, shift.dy)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .offset(x = shift.dx.dp, y = shift.dy.dp)
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Top Governor Strip
            Surface(
                modifier = Modifier.fillMaxWidth().testTag("gov_strip"),
                color = if (uiState.fsmStateId == "S3") voidBlack else Color(0x1A0F172A),
                border = BorderStroke(1.dp, hairline)
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "ADOnAI // ${resolved.state.id}: ${resolved.state.label}",
                            color = when (uiState.fsmStateId) {
                                "S2" -> sentinelAmber
                                "S3" -> guardedEmerald
                                else -> phosphorCyan
                            },
                            fontFamily = FontFamily.Monospace,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "APL ${resolved.measuredApl}% / ${resolved.state.ceiling}%",
                            color = if (resolved.measuredApl > resolved.state.ceiling) revokeCrimson else guardedEmerald,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "SHIFT (${shift.dx},${shift.dy}) · MAX ${resolved.clampedHz}Hz",
                            color = textMuted,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 10.sp
                        )
                        Text(
                            text = if (uiState.showHeatmap) "MSIP:${uiState.colorMode.uppercase()} (f=${shiftFactor})" else "TIERS [${resolved.activeTiers.joinToString(",")}]",
                            color = if (uiState.showHeatmap) sentinelAmber else acrylicViolet,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 9.5.sp
                        )
                    }

                    if (uiState.fsmStateId != "S3") {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("EXFIL: FALSE", color = textMuted, fontSize = 9.sp)
                            Text("PERSIST: FALSE", color = textMuted, fontSize = 9.sp)
                            Text("COMMIT: FALSE", color = textMuted, fontSize = 9.sp)
                            Text("C3: null", color = phosphorCyan, fontSize = 9.sp)
                        }
                    }
                }
            }

            // ISMP Bus Strip (hidden in S3)
            if (uiState.fsmStateId != "S3") {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0x140F172A),
                    border = BorderStroke(1.dp, hairline)
                ) {
                    Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("ISMP // INTER-SURFACE BUS", color = sentinelAmber, fontFamily = FontFamily.Monospace, fontSize = 9.5.sp, fontWeight = FontWeight.Bold)
                            Text("SEQ #${String.format("%02d", uiState.ismpCursor)}", color = textMuted, fontFamily = FontFamily.Monospace, fontSize = 9.5.sp)
                        }
                        Text(
                            text = "[${activeRoute.op}] ${activeRoute.src} -> ${activeRoute.dst} :: ${activeRoute.payload}",
                            color = textPrimary,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 9.5.sp,
                            maxLines = 1
                        )
                    }
                }
            }

            // Controls & Simulator Actions (hidden in S3)
            if (uiState.fsmStateId != "S3") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    listOf("S0", "S1", "S2", "S3").forEach { st ->
                        Button(
                            onClick = { viewModel.setState(st) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (uiState.fsmStateId == st) phosphorCyan.copy(alpha = 0.2f) else voidBlack,
                                contentColor = if (uiState.fsmStateId == st) phosphorCyan else textPrimary
                            ),
                            border = BorderStroke(1.dp, if (uiState.fsmStateId == st) phosphorCyan else hairline),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                            modifier = Modifier.testTag("btn_state_$st")
                        ) {
                            Text(st, fontSize = 10.sp, fontFamily = FontFamily.Monospace)
                        }
                    }

                    Button(
                        onClick = { viewModel.toggleColorMode() },
                        colors = ButtonDefaults.buttonColors(containerColor = voidBlack, contentColor = phosphorCyan),
                        border = BorderStroke(1.dp, phosphorCyan.copy(alpha = 0.5f)),
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp),
                        modifier = Modifier.testTag("btn_colormode")
                    ) {
                        Text(if (uiState.colorMode == "tripitonal") "TRI" else "DUET", fontSize = 10.sp, fontFamily = FontFamily.Monospace)
                    }

                    Button(
                        onClick = { viewModel.toggleHeatmap() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (uiState.showHeatmap) sentinelAmber.copy(alpha = 0.2f) else voidBlack,
                            contentColor = sentinelAmber
                        ),
                        border = BorderStroke(1.dp, sentinelAmber.copy(alpha = 0.7f)),
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp),
                        modifier = Modifier.testTag("btn_mesh_overlay")
                    ) {
                        Text(if (uiState.showHeatmap) "MESH:ON" else "MESH", fontSize = 10.sp, fontFamily = FontFamily.Monospace)
                    }

                    Button(
                        onClick = { viewModel.toggleCanvasDiagram() },
                        colors = ButtonDefaults.buttonColors(containerColor = voidBlack, contentColor = sentinelAmber),
                        border = BorderStroke(1.dp, sentinelAmber.copy(alpha = 0.7f)),
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp),
                        modifier = Modifier.testTag("btn_fsm_diagram")
                    ) {
                        Text("FSM 📊", fontSize = 10.sp, fontFamily = FontFamily.Monospace)
                    }

                    Button(
                        onClick = { viewModel.revokeAndRest() },
                        colors = ButtonDefaults.buttonColors(containerColor = voidBlack, contentColor = revokeCrimson),
                        border = BorderStroke(1.dp, revokeCrimson.copy(alpha = 0.7f)),
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp),
                        modifier = Modifier.testTag("btn_revoke")
                    ) {
                        Text("REVOKE", fontSize = 10.sp, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold)
                    }
                }

                // Synthetic APL Stress Slider
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 2.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("APL Stress:", color = textMuted, fontSize = 10.sp, fontFamily = FontFamily.Monospace)
                    Slider(
                        value = uiState.injectedApl,
                        onValueChange = { viewModel.setInjectedApl(it) },
                        valueRange = 0f..40f,
                        modifier = Modifier.weight(1.0f).height(24.dp).testTag("apl_stress_slider")
                    )
                    Text("${uiState.injectedApl.toInt()}%", color = phosphorCyan, fontSize = 10.sp, fontFamily = FontFamily.Monospace)
                }
            }

            // Honest Resolver Spec Drawer
            val detailSurface = uiState.detailSurfaceId?.let { id -> SurfaceRegistry.SURFACES.find { it.id == id } }
            if (detailSurface != null && uiState.fsmStateId != "S3") {
                Surface(
                    modifier = Modifier.fillMaxWidth().testTag("resolver_drawer"),
                    color = voidBlack,
                    border = BorderStroke(1.dp, phosphorCyan)
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(text = "${detailSurface.category} // ${detailSurface.title}", color = phosphorCyan, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            Text(text = "[X]", color = textMuted, modifier = Modifier.clickable { viewModel.inspectSurface(null) }, fontSize = 11.sp)
                        }
                        Text(text = "REGISTERED · REMASTER PENDING (Honest Adapter · No Fabricated Interior)", color = sentinelAmber, fontSize = 9.5.sp, fontFamily = FontFamily.Monospace)
                        Text(text = "ISMP: ${detailSurface.ismpPeer} · ${detailSurface.nicheGlyph}", color = acrylicViolet, fontSize = 10.sp, fontFamily = FontFamily.Monospace)
                        Text(text = detailSurface.contract, color = textPrimary, fontSize = 11.sp)
                    }
                }
            }

            // 8 Registered Surfaces Grid
            val allowedTiers = if (uiState.fsmStateId == "S3") listOf("P0") else listOf("P0", "P1")
            val visibleSurfaces = SurfaceRegistry.SURFACES.filter { allowedTiers.contains(it.tier) }

            LazyColumn(
                modifier = Modifier.fillMaxWidth().weight(1.0f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(visibleSurfaces) { surf ->
                    val isHot = uiState.fsmStateId != "S3" && (activeRoute.src == surf.id || activeRoute.dst == surf.id)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                if (surf.hiddenLink != null && (surf.hiddenLink.endsWith(".html"))) {
                                    viewModel.openWebViewAsset(surf.hiddenLink)
                                } else {
                                    viewModel.inspectSurface(surf.id)
                                }
                            }
                            .testTag("surface_card_${surf.id}"),
                        color = if (uiState.fsmStateId == "S3") voidBlack else Color(0x140F172A),
                        border = BorderStroke(1.dp, if (isHot) phosphorCyan else hairline)
                    ) {
                        Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(
                                    text = "${surf.tier} · ${surf.category}",
                                    color = when (surf.tier) {
                                        "P0" -> revokeCrimson
                                        "P1" -> sentinelAmber
                                        "P2" -> phosphorCyan
                                        else -> acrylicViolet
                                    },
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                if (uiState.fsmStateId != "S3") {
                                    Text(
                                        text = surf.status,
                                        color = textMuted,
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 8.5.sp
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = surf.title,
                                    color = when (uiState.fsmStateId) {
                                        "S3" -> textMuted
                                        "S2" -> Color(0xFFCBD5E1)
                                        else -> Color(0xFFF8FAFC)
                                    },
                                    fontSize = if (uiState.fsmStateId == "S3") 10.sp else 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                if (uiState.fsmStateId != "S2" && uiState.fsmStateId != "S3") {
                                    Text(
                                        text = if (surf.hiddenLink != null && surf.hiddenLink.endsWith(".html")) "AMOLED WEBVIEW →" else "DETAIL →",
                                        color = if (surf.hiddenLink != null) sentinelAmber else phosphorCyan,
                                        fontSize = 9.5.sp,
                                        fontFamily = FontFamily.Monospace,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Text(
                                text = surf.nicheGlyph,
                                color = if (uiState.fsmStateId == "S3") guardedEmerald else phosphorCyan,
                                fontFamily = FontFamily.Monospace,
                                fontSize = 10.sp
                            )
                            if (uiState.fsmStateId == "S0" || (uiState.fsmStateId == "S1" && isHot)) {
                                Text(
                                    text = surf.contract,
                                    color = Color(0xFF94A3B8),
                                    fontSize = 11.sp,
                                    maxLines = 2
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
