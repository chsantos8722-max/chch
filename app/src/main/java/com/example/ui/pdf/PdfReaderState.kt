package com.example.ui.pdf

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset

@Stable
class PdfReaderState(
    initialPage: Int = 1,
    initialNightMode: Boolean = true
) {
    var currentPage by mutableIntStateOf(initialPage.coerceAtLeast(1))
        private set

    var totalPages by mutableIntStateOf(809)
        internal set

    var scale by mutableFloatStateOf(1f)
        private set

    var offset by mutableStateOf(Offset.Zero)
        private set

    var isNightMode by mutableStateOf(initialNightMode)
        private set

    var isLoading by mutableStateOf(false)
        internal set

    var errorMessage by mutableStateOf<String?>(null)
        internal set

    val hasNextPage: Boolean
        get() = currentPage < totalPages

    val hasPrevPage: Boolean
        get() = currentPage > 1

    fun jumpToPage(page: Int) {
        val target = page.coerceIn(1, totalPages.coerceAtLeast(1))
        if (target != currentPage) {
            currentPage = target
            resetZoom()
        }
    }

    fun nextPage(): Boolean {
        if (hasNextPage) {
            currentPage++
            resetZoom()
            return true
        }
        return false
    }

    fun prevPage(): Boolean {
        if (hasPrevPage) {
            currentPage--
            resetZoom()
            return true
        }
        return false
    }

    fun toggleNightMode() {
        isNightMode = !isNightMode
    }

    fun applyNightMode(enabled: Boolean) {
        isNightMode = enabled
    }

    fun setZoom(newScale: Float, newOffset: Offset = Offset.Zero) {
        scale = newScale.coerceIn(1f, 4f)
        offset = if (scale == 1f) Offset.Zero else newOffset
    }

    fun updateTransform(zoomChange: Float, panChange: Offset) {
        val newScale = (scale * zoomChange).coerceIn(1f, 4f)
        scale = newScale
        if (newScale == 1f) {
            offset = Offset.Zero
        } else {
            // Constrain pan offset based on zoom factor
            val maxOffsetX = 500f * (newScale - 1f)
            val maxOffsetY = 800f * (newScale - 1f)
            val newX = (offset.x + panChange.x).coerceIn(-maxOffsetX, maxOffsetX)
            val newY = (offset.y + panChange.y).coerceIn(-maxOffsetY, maxOffsetY)
            offset = Offset(newX, newY)
        }
    }

    fun zoomIn() {
        val next = (scale + 0.5f).coerceAtMost(4f)
        setZoom(next, offset)
    }

    fun zoomOut() {
        val next = (scale - 0.5f).coerceAtLeast(1f)
        setZoom(next, if (next == 1f) Offset.Zero else offset)
    }

    fun resetZoom() {
        scale = 1f
        offset = Offset.Zero
    }

    fun toggleZoomQuick() {
        if (scale > 1.2f) {
            resetZoom()
        } else {
            setZoom(2.0f)
        }
    }
}

@Composable
fun rememberPdfReaderState(
    initialPage: Int = 1,
    initialNightMode: Boolean = true
): PdfReaderState {
    return remember(initialPage) {
        PdfReaderState(initialPage, initialNightMode)
    }
}
