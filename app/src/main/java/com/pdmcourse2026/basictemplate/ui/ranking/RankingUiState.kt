package com.pdmcourse2026.basictemplate.ui.ranking

import com.pdmcourse2026.basictemplate.domain.Place

/**
 * Estado de la pantalla de ranking. isRefreshing se separa de isLoading para
 * que el gesto de "deslizar para actualizar" no tape la lista con el spinner.
 * La lista [places] ya viene ordenada de mayor a menor por el ViewModel.
 */
data class RankingUiState(
  val isLoading: Boolean = false,
  val isRefreshing: Boolean = false,
  val places: List<Place> = emptyList(),
  val errorMessage: String? = null,
)
