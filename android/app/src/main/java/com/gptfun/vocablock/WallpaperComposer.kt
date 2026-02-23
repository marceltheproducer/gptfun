package com.gptfun.vocablock

import android.app.WallpaperManager
import android.content.Context
import android.graphics.*
import android.graphics.drawable.BitmapDrawable
import java.io.File
import java.io.FileOutputStream

/**
 * Composites a vocab word onto a background image and sets it as the lockscreen wallpaper.
 * The home screen wallpaper is never touched — only FLAG_LOCK is written.
 */
object WallpaperComposer {

    private const val BASE_IMAGE_FILE = "base_wallpaper.jpg"
    private const val PREFS_BASE_SET  = "base_image_saved"

    // ── Base image management ─────────────────────────────────────────────────

    /**
     * Try to capture the current system wallpaper as a Bitmap.
     * Returns null if the wallpaper is a live wallpaper (e.g. KLWP) or can't be read.
     */
    fun captureCurrentWallpaper(context: Context): Bitmap? =
        try {
            when (val d = WallpaperManager.getInstance(context).drawable) {
                is BitmapDrawable -> d.bitmap
                else              -> null
            }
        } catch (_: Exception) { null }

    /**
     * Persist a Bitmap as the base background image for all future wallpaper compositions.
     */
    fun saveBaseImage(context: Context, bitmap: Bitmap) {
        val file = File(context.filesDir, BASE_IMAGE_FILE)
        FileOutputStream(file).use { out ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 95, out)
        }
        context.getSharedPreferences("vocablock_prefs", Context.MODE_PRIVATE)
            .edit().putBoolean(PREFS_BASE_SET, true).apply()
    }

    fun isBaseImageSaved(context: Context): Boolean {
        val prefs = context.getSharedPreferences("vocablock_prefs", Context.MODE_PRIVATE)
        return prefs.getBoolean(PREFS_BASE_SET, false) &&
               File(context.filesDir, BASE_IMAGE_FILE).exists()
    }

    // ── Composition ───────────────────────────────────────────────────────────

    /**
     * Build the lockscreen bitmap: saved background image + word drawn on top.
     * Call setLockscreen() to apply it.
     */
    fun compose(context: Context, word: VocabWord): Bitmap {
        val metrics = context.resources.displayMetrics
        val w = metrics.widthPixels
        val h = metrics.heightPixels

        val base = loadBase(context, w, h)
        val result = base.copy(Bitmap.Config.ARGB_8888, true)
        drawWord(Canvas(result), word, w.toFloat(), h.toFloat())
        return result
    }

    /**
     * Set the given bitmap as the lockscreen wallpaper only (home screen untouched).
     */
    fun setLockscreen(context: Context, bitmap: Bitmap) {
        WallpaperManager.getInstance(context)
            .setBitmap(bitmap, null, true, WallpaperManager.FLAG_LOCK)
    }

    // ── Private helpers ───────────────────────────────────────────────────────

    private fun loadBase(context: Context, w: Int, h: Int): Bitmap {
        val file = File(context.filesDir, BASE_IMAGE_FILE)
        if (file.exists()) {
            val raw = BitmapFactory.decodeFile(file.absolutePath)
            if (raw != null) return Bitmap.createScaledBitmap(raw, w, h, true)
        }
        return darkGradient(w, h)
    }

    private fun drawWord(canvas: Canvas, word: VocabWord, w: Float, h: Float) {
        // ── Text sizing (relative to screen width) ───────────────────────────
        val wordSize = w / 9f       // ~120px on 1080p  — large, legible, elegant
        val pronSize = w / 24f      // ~45px
        val posSize  = w / 34f      // ~32px

        // ── Paints ────────────────────────────────────────────────────────────
        val wordPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface   = Typeface.create(Typeface.SERIF, Typeface.BOLD_ITALIC)
            textSize   = wordSize
            color      = Color.WHITE
            textAlign  = Paint.Align.CENTER
            // Strong shadow so the text reads on any background
            setShadowLayer(w / 50f, 0f, w / 100f, 0xDD000000.toInt())
        }

        val pronPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface  = Typeface.create(Typeface.SERIF, Typeface.ITALIC)
            textSize  = pronSize
            // Teal that matches the user's lockscreen clock color
            color     = Color.parseColor("#00D4C8")
            textAlign = Paint.Align.CENTER
            setShadowLayer(w / 90f, 0f, w / 180f, 0xBB000000.toInt())
        }

        val posPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface  = Typeface.create(Typeface.SERIF, Typeface.ITALIC)
            textSize  = posSize
            color     = Color.argb(170, 230, 230, 230)
            textAlign = Paint.Align.CENTER
            setShadowLayer(w / 120f, 0f, w / 240f, 0x99000000.toInt())
        }

        val rulePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color       = Color.parseColor("#00D4C8")
            alpha       = 110
            strokeWidth = (w / 600f).coerceAtLeast(1f)
            style       = Paint.Style.STROKE
        }

        // ── Layout: lower quarter of screen, centered ─────────────────────────
        // anchorY is the baseline of the word itself.
        // Positioned at 78% down so it sits naturally in the lower portion of
        // the lockscreen — below the clock/date/lock-button area.
        val cx      = w / 2f
        val anchorY = h * 0.78f
        val ruleW   = w * 0.11f

        // Thin teal rule above
        canvas.drawLine(
            cx - ruleW, anchorY - wordSize * 0.88f,
            cx + ruleW, anchorY - wordSize * 0.88f,
            rulePaint
        )

        // Word
        canvas.drawText(word.word, cx, anchorY, wordPaint)

        // Pronunciation
        val pronY = anchorY + wordSize * 0.50f + pronSize
        canvas.drawText(word.pronunciation, cx, pronY, pronPaint)

        // Part of speech
        val posY = pronY + posSize * 1.5f
        canvas.drawText(word.partOfSpeech, cx, posY, posPaint)

        // Thin teal rule below
        canvas.drawLine(
            cx - ruleW, posY + posSize * 0.7f,
            cx + ruleW, posY + posSize * 0.7f,
            rulePaint
        )
    }

    private fun darkGradient(w: Int, h: Int): Bitmap {
        val bmp    = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        val paint  = Paint().apply {
            shader = LinearGradient(
                0f, 0f, 0f, h.toFloat(),
                intArrayOf(Color.parseColor("#0A0A14"), Color.parseColor("#12121E")),
                null, Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), paint)
        return bmp
    }
}
