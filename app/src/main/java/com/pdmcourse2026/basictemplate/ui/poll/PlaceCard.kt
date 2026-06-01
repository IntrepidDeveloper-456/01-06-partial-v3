package com.pdmcourse2026.basictemplate.ui.poll

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.pdmcourse2026.basictemplate.domain.Place

// Fila de un lugar para votar: imagen + nombre + boton "Votar".
// No muestra los votos (votacion a ciegas). Si ya se voto, muestra "Votado".
@Composable
fun PlaceCard(
  place: Place,
  selected: Boolean,
  onVote: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Card(modifier = modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier.padding(8.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      AsyncImage(
        model = place.imageUrl,
        contentDescription = place.name,
        contentScale = ContentScale.Crop,
        modifier = Modifier.size(56.dp),
      )
      Spacer(modifier = Modifier.width(12.dp))
      Text(
        text = place.name,
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.weight(1f),
      )
      // El voto se hace con el boton, no tocando toda la fila.
      if (selected) {
        Text(
          text = "Votado",
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.primary,
        )
      } else {
        Button(onClick = onVote) {
          Text("Votar")
        }
      }
    }
  }
}
