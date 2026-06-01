package com.pdmcourse2026.basictemplate.domain

/**
 * Puerta de entrada a los datos de la votacion. La capa de UI (ViewModels)
 * depende de esta abstraccion, no de una implementacion concreta; por eso es
 * facil intercambiar la fuente real (red) por una falsa (datos de prueba).
 *
 * Se trabaja con Result para que el exito o el fallo viajen juntos con el dato.
 */
interface PollRepository {

  /** Obtiene los lugares disponibles para votar. */
  suspend fun loadPlaces(): Result<List<Place>>

  /** Suma un voto al lugar [placeId]. */
  suspend fun submitVote(placeId: Int): Result<Unit>
}
