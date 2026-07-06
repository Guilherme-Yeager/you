package io.github.guilhermeyeager.you.viewmodel

import android.content.Intent
import android.speech.RecognizerIntent
import androidx.lifecycle.ViewModel
import java.util.Locale

class MomentoViewModel : ViewModel() {

    fun gravar(): Intent {
        return Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
        }
    }

    fun inserirMomento(descricao: String?) {
        println("Texto capturado: $descricao")
    }
}