package com.pdmcourse2026.basictemplate.network.dto

import com.pdmcourse2026.basictemplate.domain.Place
import kotlinx.serialization.Serializable

/**
 * Representa un lugar tal como lo envia la API en GET /options.
 * Solo existe en la capa de red; se traduce al modelo de dominio con [asPlace].
 */
@Serializable
data class PlaceDto(
  val id: Int,
  val name: String,
  val imageUrl: String,
  val votes: Int,
)

/** Traduce el DTO de red al modelo de dominio que consume la UI. */
fun PlaceDto.asPlace(): Place = Place(
  id = id,
  name = name,
  imageUrl = imageUrl,
  votes = votes,
)
