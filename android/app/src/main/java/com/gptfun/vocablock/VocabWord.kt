package com.gptfun.vocablock

data class VocabWord(
    val word: String,
    val pronunciation: String,
    val partOfSpeech: String,
    val definition: String,
    val example: String? = null
)
