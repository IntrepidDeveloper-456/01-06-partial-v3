package com.pdmcourse2026.basictemplate.ui.poll

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pdmcourse2026.basictemplate.data.RemotePollRepository
import com.pdmcourse2026.basictemplate.domain.PollRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel de la pantalla de votacion. Mantiene un unico PollUiState y lo
 * actualiza con update { copy(...) }. La fuente de datos es la interfaz
 * PollRepository; para usar datos de prueba se cambia esta sola linea por
 * FakePollRepository().
 */
class PollViewModel(
  private val repository: PollRepository = RemotePollRepository(),
) : ViewModel() {

  private val _uiState = MutableStateFlow(PollUiState())
  val uiState: StateFlow<PollUiState> = _uiState.asStateFlow()

  init {
    loadPlaces()
  }

  /** Trae los lugares desde el repositorio. */
  fun loadPlaces() {
    viewModelScope.launch {
      _uiState.update { it.copy(isLoading = true, errorMessage = null) }
      repository.loadPlaces()
        .onSuccess { places ->
          _uiState.update { it.copy(isLoading = false, places = places) }
        }
        .onFailure {
          _uiState.update {
            it.copy(isLoading = false, errorMessage = "No pudimos traer los lugares. Probá de nuevo.")
          }
        }
    }
  }

  /** Envia el voto del lugar tocado y, si sale bien, lo recuerda. */
  fun castVote(placeId: Int) {
    viewModelScope.launch {
      _uiState.update { it.copy(isLoading = true, errorMessage = null) }
      repository.submitVote(placeId)
        .onSuccess {
          _uiState.update { it.copy(isLoading = false, votedPlaceId = placeId) }
        }
        .onFailure {
          _uiState.update {
            it.copy(isLoading = false, errorMessage = "Tu voto no se registró. Intentá otra vez.")
          }
        }
    }
  }
}
