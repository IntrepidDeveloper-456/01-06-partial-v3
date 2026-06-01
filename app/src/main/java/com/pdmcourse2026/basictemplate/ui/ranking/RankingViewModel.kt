package com.pdmcourse2026.basictemplate.ui.ranking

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
 * ViewModel del ranking. Vuelve a consultar la API y ordena los lugares por
 * cantidad de votos (de mayor a menor) aqui en la app. La pantalla decide
 * cuando refrescar: carga inicial vs. pull-to-refresh (parametro [pullToRefresh]).
 */
class RankingViewModel(
  private val repository: PollRepository = RemotePollRepository(),
) : ViewModel() {

  private val _uiState = MutableStateFlow(RankingUiState())
  val uiState: StateFlow<RankingUiState> = _uiState.asStateFlow()

  /** Recarga el ranking. Si [pullToRefresh] es true usa el indicador de refresh. */
  fun refresh(pullToRefresh: Boolean = false) {
    viewModelScope.launch {
      _uiState.update {
        if (pullToRefresh) it.copy(isRefreshing = true, errorMessage = null)
        else it.copy(isLoading = true, errorMessage = null)
      }
      repository.loadPlaces()
        .onSuccess { places ->
          val ranked = places.sortedByDescending { place -> place.votes }
          _uiState.update {
            it.copy(isLoading = false, isRefreshing = false, places = ranked)
          }
        }
        .onFailure {
          _uiState.update {
            it.copy(
              isLoading = false,
              isRefreshing = false,
              errorMessage = "No se pudo cargar el ranking. Probá de nuevo.",
            )
          }
        }
    }
  }
}
