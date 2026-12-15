package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fsm.PixelStateMachine

@Composable
fun PixelStateMachineCanvasScreen(
    viewModel: CockpitViewModel,
    onBackToCockpit: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val currentStateId = uiState.fsmStateId
    val currentSpec = PixelStateMachine.STATES[currentStateId] ?: PixelStateMachine.STATES["S0"]!!

    val voidBlack = Color(0xFF000000)
    val phosphorCyan = Color(0xFF38BDF8)
    val sentinelAmber = Color(0xFFF59E0B)
    val guardedEmerald = Color(0xFF10B981)
    val revokeCrimson = Color(0xFFEF4444)
    val acrylicViolet = Color(0xFFA78BFA)
    val hairline = Color(0x3338BDF8)

    val statesList = listOf("S0", "S1", "S2", "S3", "S4")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(voidBlack)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Top Header
        Surface(
            modifier = Modifier.fillMaxWidth().testTag("fsm_canvas_header"),
            color = Color(0xFF030A09),
            border = BorderStroke(1.dp, phosphorCyan.copy(alpha = 0.5f))
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "ETCH.VISUAL // IMPACTBLOCK STACKMAINFRAMING",
                        color = phosphorCyan,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "AMOLED Priority Pixel FSM & Node Inspector",
                        color = Color(0xFF94A3B8),
                        fontSize = 9.5.sp
                    )
                }
                Button(
                    onClick = onBackToCockpit,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0x2238BDF8), contentColor = phosphorCyan),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    modifier = Modifier.testTag("btn_back_cockpit")
                ) {
                    Text("← COCKPIT", fontFamily = FontFamily.Monospace, fontSize = 9.5.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        // Canvas State Machine Diagram (Impactblock Nodes & Transition Arcs)
        Surface(
            modifier = Modifier.fillMaxWidth().height(170.dp).testTag("fsm_canvas_diagram"),
            color = Color(0xFF010505),
            border = BorderStroke(1.dp, Color(0xFF24433D))
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Canvas(modifier = Modifier.fillMaxSize().testTag("canvas_fsm_nodes")) {
                    val w = size.width
                    val h = size.height
                    val n = statesList.size
                    val stepX = w / (n + 1)
                    val centerY = h * 0.5f

                    // Draw transition connection lines
                    for (i in 0 until n - 1) {
                        val x1 = stepX * (i + 1)
                        val x2 = stepX * (i + 2)
                        drawLine(
                            color = Color(0xFF24433D),
                            start = Offset(x1, centerY),
                            end = Offset(x2, centerY),
                            strokeWidth = 2f
                        )
                    }

                    // Draw nodes
                    statesList.forEachIndexed { idx, stId ->
                        val cx = stepX * (idx + 1)
                        val cy = centerY
                        val isSelected = (stId == currentStateId)
                        val spec = PixelStateMachine.STATES[stId]!!

                        val nodeColor = when (stId) {
                            "S0" -> phosphorCyan
                            "S1" -> sentinelAmber
                            "S2" -> acrylicViolet
                            "S3" -> guardedEmerald
                            else -> revokeCrimson
                        }

                        // Outer ring if selected
                        if (isSelected) {
                            drawCircle(
                                color = nodeColor,
                                radius = 26f,
                                center = Offset(cx, cy),
                                style = Stroke(width = 2.5f)
                            )
                        }

                        drawCircle(
                            color = if (isSelected) nodeColor else Color(0xFF071110),
                            radius = 20f,
                            center = Offset(cx, cy)
                        )
                        drawCircle(
                            color = nodeColor,
                            radius = 20f,
                            center = Offset(cx, cy),
                            style = Stroke(width = 1.5f)
                        )
                    }
                }

                // Overlay interactive tappable hit areas over canvas nodes
                Row(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    statesList.forEach { stId ->
                        val isSelected = (stId == currentStateId)
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clickable { viewModel.setState(stId) }
                                .testTag("canvas_node_$stId"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stId,
                                color = if (isSelected) voidBlack else phosphorCyan,
                                fontFamily = FontFamily.Monospace,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        // State Selector Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            statesList.forEach { stId ->
                val active = (stId == currentStateId)
                Button(
                    onClick = { viewModel.setState(stId) },
                    modifier = Modifier.weight(1f).height(32.dp).testTag("btn_node_sel_$stId"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (active) phosphorCyan.copy(alpha = 0.22f) else Color(0xFF030A09),
                        contentColor = if (active) phosphorCyan else Color(0xFF94A3B8)
                    ),
                    border = BorderStroke(1.dp, if (active) phosphorCyan else Color(0xFF24433D)),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(stId, fontFamily = FontFamily.Monospace, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        // Material 3 Node Inspector Card (Impactblock Stackmainframing)
        Surface(
            modifier = Modifier.fillMaxWidth().weight(1f).testTag("node_inspector_card"),
            color = Color(0xFF040B0A),
            border = BorderStroke(1.dp, phosphorCyan.copy(alpha = 0.6f))
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(
                            text = "NODE INSPECTOR // ${currentSpec.id} : ${currentSpec.label}",
                            color = phosphorCyan,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "APL CEILING: ${currentSpec.ceiling}%",
                            color = sentinelAmber,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                item {
                    Divider(color = Color(0xFF24433D), thickness = 1.dp)
                }

                item {
                    InspectorMetricRow("MAX OPTICAL PULSE", "${currentSpec.maxHz} Hz", Color(0xFF38BDF8))
                }
                item {
                    InspectorMetricRow("ACRYLIC MODE", currentSpec.acrylicMode, Color(0xFFA78BFA))
                }
                item {
                    InspectorMetricRow("ACTIVE PRIORITY TIERS", currentSpec.tiers.joinToString(" · "), Color(0xFF10B981))
                }
                item {
                    val shift = PixelStateMachine.computePixelShift(currentStateId, System.currentTimeMillis() / 1000)
                    InspectorMetricRow("BURN-IN LATTICE SHIFT", "dx=${shift.dx}px, dy=${shift.dy}px", Color(0xFFF59E0B))
                }
                item {
                    InspectorMetricRow("SUBSTRATE EMISSION", if (currentStateId == "S3") "AMOLED REST (1%)" else "ACTIVE EMIT", Color(0xFF73EAD4))
                }

                item {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "ETCH.VISUAL IMPACTBLOCK METADATA: Deterministic pixel-priority resolver ensures zero sub-threshold alpha bleed on #000000 void.",
                        color = Color(0xFF64748B),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 9.sp,
                        lineHeight = 13.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun InspectorMetricRow(label: String, value: String, valueColor: Color) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFF071110),
        border = BorderStroke(1.dp, Color(0xFF1E3832))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = label, color = Color(0xFF7E9A92), fontFamily = FontFamily.Monospace, fontSize = 9.5.sp)
            Text(text = value, color = valueColor, fontFamily = FontFamily.Monospace, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
    }
}
