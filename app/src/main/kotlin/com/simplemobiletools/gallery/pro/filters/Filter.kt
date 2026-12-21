package com.simplemobiletools.gallery.pro.filters

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.Paint
import kotlin.math.max
import kotlin.math.min

/**
 * Lightweight replacement for com.zomato.photofilters.imageprocessors.Filter.
 *
 * The original library was distributed only through the now shut down jcenter
 * repository. This implementation keeps the same tiny API surface used by the
 * app (name + processFilter) and reproduces the look with platform APIs.
 */
class Filter(var name: String) {

    private val operations = ArrayList<(Bitmap) -> Bitmap>()

    fun add(operation: (Bitmap) -> Bitmap): Filter {
        operations.add(operation)
        return this
    }

    fun processFilter(source: Bitmap): Bitmap {
        var result = source
        for (operation in operations) {
            result = operation(result)
        }
        return result
    }

    companion object {
        /** Apply a 4x5 color matrix, returning a new bitmap. */
        fun colorMatrix(vararg values: Float): (Bitmap) -> Bitmap = { src ->
            val matrix = ColorMatrix(values)
            applyMatrix(src, matrix)
        }

        /** Multiply the RGB channels with the given factors (1f = unchanged). */
        fun channels(r: Float, g: Float, b: Float): (Bitmap) -> Bitmap = colorMatrix(
            r, 0f, 0f, 0f, 0f,
            0f, g, 0f, 0f, 0f,
            0f, 0f, b, 0f, 0f,
            0f, 0f, 0f, 1f, 0f
        )

        /** Add a constant offset to each RGB channel (-255..255). */
        fun offset(r: Float, g: Float, b: Float): (Bitmap) -> Bitmap = colorMatrix(
            1f, 0f, 0f, 0f, r,
            0f, 1f, 0f, 0f, g,
            0f, 0f, 1f, 0f, b,
            0f, 0f, 0f, 1f, 0f
        )

        /** Saturation: 0 = greyscale, 1 = original, >1 = boosted. */
        fun saturation(level: Float): (Bitmap) -> Bitmap = { src ->
            val matrix = ColorMatrix().apply { setSaturation(level) }
            applyMatrix(src, matrix)
        }

        /** Contrast around mid grey. */
        fun contrast(scale: Float): (Bitmap) -> Bitmap = { src ->
            val matrix = ColorMatrix().apply {
                set(
                    floatArrayOf(
                        scale, 0f, 0f, 0f, 128f * (1 - scale),
                        0f, scale, 0f, 0f, 128f * (1 - scale),
                        0f, 0f, scale, 0f, 128f * (1 - scale),
                        0f, 0f, 0f, 1f, 0f
                    )
                )
            }
            applyMatrix(src, matrix)
        }

        /** Blend a solid color over the image with the given strength (0..1). */
        fun overlay(color: Int, strength: Float): (Bitmap) -> Bitmap = { src ->
            val out = Bitmap.createBitmap(src.width, src.height, src.config ?: Bitmap.Config.ARGB_8888)
            val canvas = Canvas(out)
            val paint = Paint()
            canvas.drawBitmap(src, 0f, 0f, paint)
            paint.color = color
            paint.alpha = (255 * strength).toInt().coerceIn(0, 255)
            canvas.drawRect(0f, 0f, src.width.toFloat(), src.height.toFloat(), paint)
            out
        }

        /** Vignette darkening towards the edges. */
        fun vignette(strength: Float): (Bitmap) -> Bitmap = { src ->
            val out = Bitmap.createBitmap(src.width, src.height, src.config ?: Bitmap.Config.ARGB_8888)
            val pixels = IntArray(src.width * src.height)
            src.getPixels(pixels, 0, src.width, 0, 0, src.width, src.height)
            val cx = src.width / 2f
            val cy = src.height / 2f
            val maxDist = min(cx, cy)
            for (y in 0 until src.height) {
                for (x in 0 until src.width) {
                    val i = y * src.width + x
                    val c = pixels[i]
                    val dx = x - cx
                    val dy = y - cy
                    val dist = kotlin.math.sqrt(dx * dx + dy * dy) / maxDist
                    val factor = (1f - strength * max(0f, min(1f, dist - 0.45f))).coerceIn(0f, 1f)
                    pixels[i] = android.graphics.Color.argb(
                        android.graphics.Color.alpha(c),
                        (android.graphics.Color.red(c) * factor).toInt(),
                        (android.graphics.Color.green(c) * factor).toInt(),
                        (android.graphics.Color.blue(c) * factor).toInt()
                    )
                }
            }
            out.setPixels(pixels, 0, src.width, 0, 0, src.width, src.height)
            out
        }

        private fun applyMatrix(src: Bitmap, matrix: ColorMatrix): Bitmap {
            val out = Bitmap.createBitmap(src.width, src.height, src.config ?: Bitmap.Config.ARGB_8888)
            val canvas = Canvas(out)
            val paint = Paint().apply { colorFilter = ColorMatrixColorFilter(matrix) }
            canvas.drawBitmap(src, 0f, 0f, paint)
            return out
        }
    }
}
