package com.pdmcourse2026.basictemplate.ui.poll

import com.pdmcourse2026.basictemplate.domain.Place

/**
 * Estado completo de la pantalla de votacion en un solo objeto inmutable.
 * En lugar de varios flujos sueltos, el ViewModel emite un unico PollUiState
 * y la pantalla se dibuja a partir de el.
 */
data class PollUiState(
  val isLoading: Boolean = false,
  val places: List<Place> = emptyList(),
  val votedPlaceId: Int? = null,
  val errorMessage: String? = null,
) {
  /** Solo se puede pasar al ranking despues de haber votado. */
  val canSeeRanking: Boolean get() = votedPlaceId != null
}
