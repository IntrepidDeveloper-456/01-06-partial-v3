package com.pdmcourse2026.basictemplate.ui.poll

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.pdmcourse2026.basictemplate.domain.Place

/**
 * Celda del grid de votacion: foto del lugar arriba y nombre abajo.
 * Importante: NO muestra los votos (la votacion es a ciegas).
 * Si [selected] es true, marca la celda con un borde y un sello "Votado".
 */
@Composable
fun PlaceCard(
  place: Place,
  selected: Boolean,
  onVote: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Card(
    modifier = modifier.clickable { onVote() },
    border = if (selected) {
      BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
    } else {
      null
    },
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.surfaceVariant,
    ),
  ) {
    Column {
      Box {
        AsyncImage(
          model = place.imageUrl,
          contentDescription = place.name,
          contentScale = ContentScale.Crop,
          modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(4f / 3f),
        )
        // Sello sobre la imagen cuando este lugar fue el votado.
        if (selected) {
          Surface(
            color = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            shape = RoundedCornerShape(bottomEnd = 12.dp),
            modifier = Modifier.align(Alignment.TopStart),
          ) {
            Text(
              text = "Votado",
              style = MaterialTheme.typography.labelMedium,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )
          }
        }
      }
      Text(
        text = place.name,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.padding(10.dp),
      )
    }
  }
}
