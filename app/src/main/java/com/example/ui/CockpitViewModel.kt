package com.example.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class CockpitUiState(
    val fsmStateId: String = "S0",
    val injectedApl: Float = 0f,
    val ismpCursor: Int = 0,
    val msipClamp: Boolean = false,
    val showHeatmap: Boolean = false,
    val colorMode: String = "tripitonal", // "duetertonal" or "tripitonal"
    val detailSurfaceId: String? = null,
    val revoked: Boolean = false,
    val activeAsset: String? = null,
    val showCanvasDiagram: Boolean = false
)

class CockpitViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CockpitUiState())
    val uiState: StateFlow<CockpitUiState> = _uiState.asStateFlow()

    fun setState(stateId: String) {
        _uiState.update {
            it.copy(
                fsmStateId = stateId,
                revoked = (stateId == "S4"),
                injectedApl = if (stateId == "S4") 0f else it.injectedApl
            )
        }
    }

    fun setInjectedApl(apl: Float) {
        _uiState.update { it.copy(injectedApl = apl) }
    }

    fun stepIsmp() {
        _uiState.update { it.copy(ismpCursor = it.ismpCursor + 1) }
    }

    fun toggleMsipClamp() {
        _uiState.update { it.copy(msipClamp = !it.msipClamp) }
    }

    fun toggleHeatmap() {
        _uiState.update { it.copy(showHeatmap = !it.showHeatmap) }
    }

    fun toggleCanvasDiagram() {
        _uiState.update { it.copy(showCanvasDiagram = !it.showCanvasDiagram) }
    }

    fun toggleColorMode() {
        _uiState.update {
            it.copy(colorMode = if (it.colorMode == "tripitonal") "duetertonal" else "tripitonal")
        }
    }

    fun inspectSurface(surfaceId: String?) {
        _uiState.update { it.copy(detailSurfaceId = surfaceId) }
    }

    fun openWebViewAsset(asset: String?) {
        _uiState.update { it.copy(activeAsset = asset) }
    }

    fun revokeAndRest() {
        _uiState.update {
            it.copy(
                fsmStateId = "S4",
                injectedApl = 0f,
                ismpCursor = 0,
                detailSurfaceId = null,
                revoked = true,
                activeAsset = null
            )
        }
    }
}
