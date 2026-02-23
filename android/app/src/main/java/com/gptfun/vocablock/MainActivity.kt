package com.gptfun.vocablock

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.gptfun.vocablock.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val requestNotificationPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) startVocaBlock()
        else updateStatus("Notification permission is needed to show words on your lockscreen.")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        displayCurrentWord()
        checkPermissionAndStart()
    }

    private fun checkPermissionAndStart() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when {
                ContextCompat.checkSelfPermission(
                    this, Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED -> startVocaBlock()

                else -> requestNotificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        } else {
            startVocaBlock()
        }
    }

    private fun startVocaBlock() {
        val notifManager = VocabNotificationManager(this)
        notifManager.createNotificationChannel()

        val prefs = getSharedPreferences("vocablock_prefs", MODE_PRIVATE)
        val isFirstRun = prefs.getInt("word_index", -1) == -1

        if (isFirstRun) {
            // First launch: show first word now, then schedule recurring
            VocabWorker.scheduleAndRunNow(this)
            updateStatus("VocaBlock is running. A new word will appear on your lockscreen every 4 hours.")
        } else {
            // Already running: just make sure the schedule is still active
            VocabWorker.schedule(this)
            val total = WordRepository.totalWords()
            val current = prefs.getInt("word_index", 0) + 1
            updateStatus("Running  ·  Word $current of $total  ·  Updates every 4 hours")
        }
    }

    private fun displayCurrentWord() {
        val word = WordRepository.getCurrentWord(this)
        binding.tvWord.text = word.word
        binding.tvPronunciation.text = word.pronunciation
        binding.tvPartOfSpeech.text = word.partOfSpeech
        binding.tvDefinition.text = word.definition
        binding.tvExample.text = word.example?.let { "\"$it\"" } ?: ""
    }

    private fun updateStatus(message: String) {
        binding.tvStatus.text = message
    }
}
