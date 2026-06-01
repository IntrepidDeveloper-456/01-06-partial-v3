package com.pdmcourse2026.basictemplate.domain

/**
 * Lugar donde se puede almorzar. Es el modelo que usa la interfaz de usuario.
 * No tiene anotaciones de serializacion: la forma del JSON vive en la capa de red.
 */
data class Place(
  val id: Int,
  val name: String,
  val imageUrl: String,
  val votes: Int,
)
