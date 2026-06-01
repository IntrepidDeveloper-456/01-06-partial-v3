package com.pdmcourse2026.basictemplate.network

import android.util.Log
import com.pdmcourse2026.basictemplate.BuildConfig
import com.pdmcourse2026.basictemplate.network.dto.PlaceDto
import com.pdmcourse2026.basictemplate.network.dto.VotePayloadDto
import com.pdmcourse2026.basictemplate.network.dto.VoteResultDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

/**
 * Servicio que encapsula el acceso HTTP a la API de RankeUCA con Ktor.
 * Crea y configura su propio cliente (base URL, JSON y autenticacion) y expone
 * funciones suspendidas; quien lo use no conoce los detalles de Ktor.
 */
class RankeUcaApi {

  private val client = HttpClient(OkHttp) {
    // Conversion automatica de JSON; toleramos campos extra del servidor.
    install(ContentNegotiation) {
      json(Json { ignoreUnknownKeys = true })
    }
    // Trazas de cada llamada en Logcat para depurar.
    install(Logging) {
      logger = object : Logger {
        override fun log(message: String) {
          Log.d(TAG, message)
        }
      }
      level = LogLevel.INFO
    }
    // Config comun: base URL y la API key personal en el header Authorization.
    defaultRequest {
      url(BASE_URL)
      header(HttpHeaders.Authorization, "Bearer ${BuildConfig.RANKEUCA_API_KEY}")
      header(HttpHeaders.Accept, ContentType.Application.Json.toString())
    }
  }

  /** GET /options: lista de lugares con su conteo de votos. */
  suspend fun fetchPlaces(): List<PlaceDto> =
    client.get("options").body()

  /** POST /vote: registra un voto para [placeId] y devuelve el resultado. */
  suspend fun sendVote(placeId: Int): VoteResultDto =
    client.post("vote") {
      contentType(ContentType.Application.Json)
      setBody(VotePayloadDto(optionId = placeId))
    }.body()

  private companion object {
    const val TAG = "RankeUcaApi"
    const val BASE_URL = "https://qjcxdvfzyseuvezacxsd.supabase.co/functions/v1/rankeuca/"
  }
}
