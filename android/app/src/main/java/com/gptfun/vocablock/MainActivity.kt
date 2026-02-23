package com.gptfun.vocablock

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.gptfun.vocablock.databinding.ActivityMainBinding
import java.io.InputStream

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // True once the user has chosen a base image and applied the first word
    private val isSetUp: Boolean
        get() = WallpaperComposer.isBaseImageSaved(this)

    // Image picker (gallery)
    private val pickImage = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { handlePickedImage(it) }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (isSetUp) showRunningState() else showSetupState()
    }

    // ── Setup flow ────────────────────────────────────────────────────────────

    private fun showSetupState() {
        binding.layoutRunning.visibility = View.GONE
        binding.layoutSetup.visibility   = View.VISIBLE

        binding.btnUseCurrentWallpaper.setOnClickListener { tryAutoCapture() }
        binding.btnPickFromGallery.setOnClickListener     { pickImage.launch("image/*") }
    }

    private fun tryAutoCapture() {
        val captured = WallpaperComposer.captureCurrentWallpaper(this)
        if (captured != null) {
            saveAndApply(captured)
        } else {
            // Live wallpaper (KLWP etc.) — can't auto-read it, ask user to pick
            binding.tvSetupStatus.text =
                "Your current wallpaper can't be read automatically (it may be a live wallpaper).\n" +
                "Please pick the image from your gallery instead."
            binding.tvSetupStatus.visibility = View.VISIBLE
        }
    }

    private fun handlePickedImage(uri: Uri) {
        val stream: InputStream? = contentResolver.openInputStream(uri)
        val bitmap = stream?.let { BitmapFactory.decodeStream(it) }
        if (bitmap != null) saveAndApply(bitmap)
        else {
            binding.tvSetupStatus.text = "Couldn't load that image. Please try another."
            binding.tvSetupStatus.visibility = View.VISIBLE
        }
    }

    private fun saveAndApply(base: Bitmap) {
        WallpaperComposer.saveBaseImage(this, base)
        val word = WordRepository.advanceAndGetWord(this)
        VocabWorker.applyNow(this, word)
        VocabWorker.schedule(this)
        showRunningState()
    }

    // ── Running state ─────────────────────────────────────────────────────────

    private fun showRunningState() {
        binding.layoutSetup.visibility   = View.GONE
        binding.layoutRunning.visibility = View.VISIBLE

        val word  = WordRepository.getCurrentWord(this)
        val total = WordRepository.totalWords()
        val index = this.getSharedPreferences("vocablock_prefs", MODE_PRIVATE)
            .getInt("word_index", 0) + 1

        binding.tvWord.text        = word.word
        binding.tvPronunciation.text = word.pronunciation
        binding.tvPartOfSpeech.text  = word.partOfSpeech
        binding.tvDefinition.text    = word.definition
        binding.tvExample.text       = word.example?.let { "\"$it\"" } ?: ""
        binding.tvStatus.text        = "Word $index of $total  ·  New word every 4 hours"

        binding.btnApplyNow.setOnClickListener {
            VocabWorker.applyNow(this, word)
            binding.tvStatus.text = "Applied to lockscreen ✓"
        }

        binding.btnChangeBackground.setOnClickListener {
            // Let user re-pick their background image
            binding.layoutRunning.visibility = View.GONE
            binding.layoutSetup.visibility   = View.VISIBLE
            showSetupState()
        }
    }
}
