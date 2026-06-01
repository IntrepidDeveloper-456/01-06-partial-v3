package com.pdmcourse2026.basictemplate.ui.poll

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pdmcourse2026.basictemplate.ui.components.ErrorState
import com.pdmcourse2026.basictemplate.ui.components.LoadingState

/**
 * Pantalla de votacion. Muestra los lugares en una cuadricula de dos columnas;
 * tocar una celda envia el voto. Recibe [onSeeRanking] para navegar (no conoce
 * el back stack) y el ViewModel con valor por defecto viewModel().
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PollScreen(
  onSeeRanking: () -> Unit,
  viewModel: PollViewModel = viewModel(),
) {
  val state by viewModel.uiState.collectAsState()

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("¿Dónde almorzamos?") },
        colors = topAppBarColors(
          containerColor = MaterialTheme.colorScheme.primary,
          titleContentColor = MaterialTheme.colorScheme.onPrimary,
        ),
      )
    },
    bottomBar = {
      Button(
        onClick = onSeeRanking,
        enabled = state.canSeeRanking,
        modifier = Modifier
          .fillMaxWidth()
          .padding(16.dp),
      ) {
        Text("Ver ranking →")
      }
    },
  ) { padding ->
    when {
      state.isLoading -> LoadingState(Modifier.padding(padding))

      state.errorMessage != null -> ErrorState(
        message = state.errorMessage!!,
        onRetry = { viewModel.loadPlaces() },
        modifier = Modifier.padding(padding),
      )

      else -> LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
          .fillMaxSize()
          .padding(padding),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        items(state.places, key = { it.id }) { place ->
          PlaceCard(
            place = place,
            selected = place.id == state.votedPlaceId,
            onVote = { viewModel.castVote(place.id) },
          )
        }
      }
    }
  }
}
