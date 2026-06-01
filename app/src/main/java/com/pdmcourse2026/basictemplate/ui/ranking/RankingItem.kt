package com.pdmcourse2026.basictemplate.ui.ranking

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.pdmcourse2026.basictemplate.domain.Place

/** Devuelve la medalla del puesto: oro/plata/bronce para el top 3, numero para el resto. */
private fun medalFor(position: Int): String = when (position) {
  1 -> "🥇"
  2 -> "🥈"
  3 -> "🥉"
  else -> "#$position"
}

/**
 * Banner destacado para el primer lugar del ranking: imagen amplia, nombre y
 * el conteo de votos en grande. Se usa solo en la posicion 1.
 */
@Composable
fun WinnerBanner(
  place: Place,
  modifier: Modifier = Modifier,
) {
  Card(
    modifier = modifier.fillMaxWidth(),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.primaryContainer,
      contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
    ),
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Text("🥇 Va ganando", style = MaterialTheme.typography.labelLarge)
      AsyncImage(
        model = place.imageUrl,
        contentDescription = place.name,
        contentScale = ContentScale.Crop,
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = 8.dp)
          .clip(RoundedCornerShape(12.dp)),
      )
      Text(
        text = place.name,
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(top = 8.dp),
      )
      Text(
        text = "${place.votes} votos",
        style = MaterialTheme.typography.titleMedium,
      )
    }
  }
}

/**
 * Fila compacta para los lugares del segundo puesto en adelante: medalla o
 * numero de posicion, nombre y cantidad de votos.
 */
@Composable
fun RankRow(
  position: Int,
  place: Place,
  modifier: Modifier = Modifier,
) {
  Card(modifier = modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.secondary,
        contentColor = MaterialTheme.colorScheme.onSecondary,
        modifier = Modifier.size(36.dp),
      ) {
        Row(
          horizontalArrangement = Arrangement.Center,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(medalFor(position), style = MaterialTheme.typography.labelLarge)
        }
      }
      Text(
        text = place.name,
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier
          .weight(1f)
          .padding(start = 12.dp),
      )
      Text(
        text = "${place.votes}",
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
      )
      Text(
        text = " votos",
        style = MaterialTheme.typography.labelMedium,
        modifier = Modifier.width(44.dp),
      )
    }
  }
}
