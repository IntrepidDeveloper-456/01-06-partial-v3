package com.pdmcourse2026.basictemplate.ui.poll

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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

// Pantalla de votacion: lista de lugares, tocar uno envia el voto.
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
        Text("Ver ranking")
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

      else -> LazyColumn(
        modifier = Modifier
          .fillMaxSize()
          .padding(padding),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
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
