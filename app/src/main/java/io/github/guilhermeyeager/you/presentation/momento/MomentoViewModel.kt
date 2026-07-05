package io.github.guilhermeyeager.you.presentation.momento

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MomentoViewModel : ViewModel() {

    fun gravarMomento() {
        viewModelScope.launch {
            // TODO: Gravação
            println("Gravando...")
        }
    }
}