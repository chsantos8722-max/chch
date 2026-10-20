package com.example.ui.pdf

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import android.util.Log
import android.util.LruCache
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

class PdfDocumentManager(
    private val assetFileName: String = "vade_mecum_senado.pdf"
) {
    companion object {
        private const val TAG = "PdfDocumentManager"
        private const val CACHE_SIZE = 8 // Maximum number of rendered page bitmaps in RAM
    }

    private var parcelFileDescriptor: ParcelFileDescriptor? = null
    private var pdfRenderer: PdfRenderer? = null
    private val mutex = Mutex()

    private val bitmapCache = object : LruCache<Int, Bitmap>(CACHE_SIZE) {
        override fun entryRemoved(evicted: Boolean, key: Int?, oldValue: Bitmap?, newValue: Bitmap?) {
            // Note: Let garbage collector recycle bitmaps or recycle if evicted and not in use
        }
    }

    var pageCount: Int = 0
        private set

    var isReady: Boolean = false
        private set

    /**
     * Initializes the PDF engine by ensuring the file is extracted to internal storage
     * and initializing Android's native PdfRenderer.
     */
    suspend fun initialize(context: Context): Result<Int> = withContext(Dispatchers.IO) {
        mutex.withLock {
            try {
                if (pdfRenderer != null && isReady) {
                    return@withContext Result.success(pageCount)
                }

                val targetFile = File(context.filesDir, "vade_mecum_senado.pdf")
                val needsCopy = !targetFile.exists() || targetFile.length() < 1000L

                if (needsCopy) {
                    Log.i(TAG, "Extracting PDF from assets to internal storage...")
                    context.assets.open(assetFileName).use { inputStream ->
                        FileOutputStream(targetFile).use { outputStream ->
                            inputStream.copyTo(outputStream)
                        }
                    }
                    Log.i(TAG, "PDF extracted successfully. Size: ${targetFile.length()} bytes")
                }

                val pfd = ParcelFileDescriptor.open(targetFile, ParcelFileDescriptor.MODE_READ_ONLY)
                val renderer = PdfRenderer(pfd)

                parcelFileDescriptor = pfd
                pdfRenderer = renderer
                pageCount = renderer.pageCount
                isReady = true

                Log.i(TAG, "PdfRenderer ready with $pageCount pages.")
                Result.success(pageCount)
            } catch (e: Exception) {
                Log.e(TAG, "Failed to initialize PdfRenderer", e)
                Result.failure(e)
            }
        }
    }

    /**
     * Renders a specific page (1-based index) into a high-resolution Bitmap.
     * Thread-safe with synchronization around the PdfRenderer.
     */
    suspend fun renderPage(pageNumber: Int, targetWidthPx: Int = 1080): Bitmap? = withContext(Dispatchers.IO) {
        if (pageNumber < 1 || pageNumber > pageCount) return@withContext null

        // Check memory cache first
        bitmapCache.get(pageNumber)?.let { cached ->
            if (!cached.isRecycled) return@withContext cached
        }

        mutex.withLock {
            val renderer = pdfRenderer ?: return@withContext null
            try {
                // Double check cache inside lock
                bitmapCache.get(pageNumber)?.let { cached ->
                    if (!cached.isRecycled) return@withContext cached
                }

                val pageIndex = pageNumber - 1
                val page = renderer.openPage(pageIndex)

                val originalWidth = page.width
                val originalHeight = page.height

                // Scale for crisp, readable vector text rendering on mobile
                val scale = if (originalWidth > 0) {
                    (targetWidthPx.toFloat() / originalWidth.toFloat()).coerceIn(1.2f, 2.5f)
                } else 1.5f

                val finalWidth = (originalWidth * scale).toInt().coerceAtLeast(600)
                val finalHeight = (originalHeight * scale).toInt().coerceAtLeast(800)

                val bitmap = Bitmap.createBitmap(finalWidth, finalHeight, Bitmap.Config.ARGB_8888)
                val canvas = Canvas(bitmap)
                canvas.drawColor(Color.WHITE)

                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                page.close()

                bitmapCache.put(pageNumber, bitmap)
                bitmap
            } catch (e: Exception) {
                Log.e(TAG, "Error rendering page $pageNumber", e)
                null
            }
        }
    }

    /**
     * Pre-renders adjacent pages in background to make pagination instant.
     */
    suspend fun prefetchPages(currentPage: Int, targetWidthPx: Int = 1080) = withContext(Dispatchers.IO) {
        val next = currentPage + 1
        val prev = currentPage - 1
        if (next <= pageCount && bitmapCache.get(next) == null) {
            renderPage(next, targetWidthPx)
        }
        if (prev >= 1 && bitmapCache.get(prev) == null) {
            renderPage(prev, targetWidthPx)
        }
    }

    fun close() {
        try {
            pdfRenderer?.close()
            pdfRenderer = null
            parcelFileDescriptor?.close()
            parcelFileDescriptor = null
            bitmapCache.evictAll()
            isReady = false
        } catch (e: Exception) {
            Log.e(TAG, "Error closing PdfDocumentManager", e)
        }
    }
}
