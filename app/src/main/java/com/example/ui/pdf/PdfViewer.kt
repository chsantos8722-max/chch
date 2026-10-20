package com.example.ui.pdf

import android.graphics.Bitmap
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.PoliceGold
import kotlinx.coroutines.launch

// ColorMatrix that inverts RGB colors for night reading mode (dark background with clear light text)
private val NightInvertMatrix = ColorMatrix(
    floatArrayOf(
        -0.85f, 0f, 0f, 0f, 230f,
        0f, -0.85f, 0f, 0f, 230f,
        0f, 0f, -0.85f, 0f, 230f,
        0f, 0f, 0f, 1f, 0f
    )
)

@Composable
fun PdfViewer(
    documentManager: PdfDocumentManager,
    state: PdfReaderState,
    modifier: Modifier = Modifier
) {
    var currentBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var isPageRendering by remember { mutableStateOf(false) }
    var renderError by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current

    // Reload page whenever currentPage changes
    LaunchedEffect(state.currentPage, documentManager.isReady) {
        if (!documentManager.isReady) return@LaunchedEffect

        isPageRendering = true
        renderError = null
        try {
            val targetWidth = with(density) { 1080 }
            val bitmap = documentManager.renderPage(state.currentPage, targetWidth)
            if (bitmap != null) {
                currentBitmap = bitmap
                renderError = null
                // Prefetch adjacent pages in background for instant responsiveness
                documentManager.prefetchPages(state.currentPage, targetWidth)
            } else {
                renderError = "Não foi possível carregar a página ${state.currentPage}."
            }
        } catch (e: Exception) {
            renderError = "Erro ao renderizar: ${e.message}"
        } finally {
            isPageRendering = false
        }
    }

    val transformState = rememberTransformableState { zoomChange, panChange, _ ->
        state.updateTransform(zoomChange, panChange)
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(if (state.isNightMode) Color(0xFF0F172A) else Color(0xFFE2E8F0))
            .testTag("pdf_viewer_container"),
        contentAlignment = Alignment.Center
    ) {
        val bitmap = currentBitmap

        if (renderError != null) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = "Erro de renderização",
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(48.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = renderError ?: "Erro desconhecido",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.error,
                        textAlign = TextAlign.Center
                    )
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        scope.launch {
                            val targetWidth = with(density) { 1080 }
                            val bmp = documentManager.renderPage(state.currentPage, targetWidth)
                            if (bmp != null) {
                                currentBitmap = bmp
                                renderError = null
                            }
                        }
                    }
                ) {
                    Icon(imageVector = Icons.Default.Refresh, contentDescription = "Tentar novamente")
                    Spacer(modifier = Modifier.size(8.dp))
                    Text("Tentar novamente")
                }
            }
        } else if (bitmap != null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(state.scale) {
                        detectTapGestures(
                            onDoubleTap = {
                                state.toggleZoomQuick()
                            }
                        )
                    }
                    .transformable(state = transformState)
                    .graphicsLayer {
                        scaleX = state.scale
                        scaleY = state.scale
                        translationX = state.offset.x
                        translationY = state.offset.y
                    },
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth(0.96f)
                        .clip(RoundedCornerShape(6.dp))
                        .testTag("pdf_page_surface"),
                    shadowElevation = if (state.isNightMode) 2.dp else 6.dp,
                    color = if (state.isNightMode) Color(0xFF1E293B) else Color.White
                ) {
                    Image(
                        bitmap = bitmap.asImageBitmap(),
                        contentDescription = "Página ${state.currentPage} do Vade Mecum",
                        contentScale = ContentScale.FillWidth,
                        colorFilter = if (state.isNightMode) ColorFilter.colorMatrix(NightInvertMatrix) else null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("pdf_rendered_image")
                    )
                }
            }
        }

        // Smooth overlay while rendering/changing pages
        AnimatedVisibility(
            visible = isPageRendering,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.align(Alignment.Center)
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color.Black.copy(alpha = 0.65f),
                modifier = Modifier.size(80.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = PoliceGold,
                        modifier = Modifier.size(36.dp),
                        strokeWidth = 3.dp
                    )
                }
            }
        }

        // Zoom badge indicator when zoomed in
        if (state.scale > 1.05f) {
            Surface(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp),
                shape = RoundedCornerShape(8.dp),
                color = Color.Black.copy(alpha = 0.75f)
            ) {
                Text(
                    text = "${(state.scale * 100).toInt()}%",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp
                    ),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}
