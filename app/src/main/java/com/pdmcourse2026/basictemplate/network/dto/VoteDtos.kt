package com.pdmcourse2026.basictemplate.network.dto

import kotlinx.serialization.Serializable

/**
 * Cuerpo del POST /vote. La API espera la llave "optionId", asi que el nombre
 * del campo debe respetarse aunque en el dominio lo llamemos "place".
 */
@Serializable
data class VotePayloadDto(
  val optionId: Int,
)

/** Respuesta del POST /vote: { ok, message }. */
@Serializable
data class VoteResultDto(
  val ok: Boolean,
  val message: String? = null,
)
