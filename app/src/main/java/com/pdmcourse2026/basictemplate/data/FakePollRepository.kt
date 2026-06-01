package com.pdmcourse2026.basictemplate.data

import com.pdmcourse2026.basictemplate.domain.Place
import com.pdmcourse2026.basictemplate.domain.PollRepository
import kotlinx.coroutines.delay

/**
 * Implementacion de prueba: devuelve datos fijos y simula la espera de red.
 * Sirve para desarrollar la UI sin depender de la API. Para usarla, basta
 * cambiar la fuente en el ViewModel por esta clase (gracias a la interfaz).
 */
class FakePollRepository : PollRepository {

  private val sample = listOf(
    Place(1, "Comedor La Ceiba", "https://placehold.co/400x300?text=La+Ceiba", 7),
    Place(2, "Pupuseria Dona Mari", "https://placehold.co/400x300?text=Dona+Mari", 12),
    Place(3, "Tacos El Guana", "https://placehold.co/400x300?text=El+Guana", 4),
    Place(4, "Cafetin Central", "https://placehold.co/400x300?text=Central", 9),
  )

  override suspend fun loadPlaces(): Result<List<Place>> {
    delay(1200) // simula latencia de red
    return Result.success(sample)
  }

  override suspend fun submitVote(placeId: Int): Result<Unit> {
    delay(600)
    return Result.success(Unit)
  }
}
