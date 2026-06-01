package com.pdmcourse2026.basictemplate.data

import com.pdmcourse2026.basictemplate.domain.Place
import com.pdmcourse2026.basictemplate.domain.PollRepository
import com.pdmcourse2026.basictemplate.network.RankeUcaApi
import com.pdmcourse2026.basictemplate.network.dto.asPlace

/**
 * Implementacion real del repositorio: obtiene los datos de la API.
 * Usa runCatching para envolver la llamada de red en un Result sin try/catch.
 */
class RemotePollRepository(
  private val api: RankeUcaApi = RankeUcaApi(),
) : PollRepository {

  override suspend fun loadPlaces(): Result<List<Place>> = runCatching {
    api.fetchPlaces().map { it.asPlace() }
  }

  override suspend fun submitVote(placeId: Int): Result<Unit> = runCatching {
    val result = api.sendVote(placeId)
    // Si el servidor responde ok = false, lo tratamos como error.
    check(result.ok) { result.message ?: "El voto no se pudo registrar" }
  }
}
