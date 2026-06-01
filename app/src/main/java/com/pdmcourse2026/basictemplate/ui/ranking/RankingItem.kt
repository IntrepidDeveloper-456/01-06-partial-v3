package com.pdmcourse2026.basictemplate.ui.ranking

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pdmcourse2026.basictemplate.domain.Place

// Fila del ranking: numero de posicion, nombre del lugar y su cantidad de votos.
@Composable
fun RankingRow(
  position: Int,
  place: Place,
  modifier: Modifier = Modifier,
) {
  Card(modifier = modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(
        text = "$position.",
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.width(28.dp),
      )
      Text(
        text = place.name,
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.weight(1f),
      )
      Text(
        text = "${place.votes} votos",
        style = MaterialTheme.typography.titleMedium,
      )
    }
  }
}
