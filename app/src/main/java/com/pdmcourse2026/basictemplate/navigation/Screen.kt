package com.pdmcourse2026.basictemplate.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/**
 * Destinos de navegacion de la app (Navigation 3). Cada destino es un NavKey
 * serializable. Ninguno lleva argumentos, por eso son data object.
 */
sealed interface Screen : NavKey {

  @Serializable
  data object Poll : Screen

  @Serializable
  data object Ranking : Screen
}
