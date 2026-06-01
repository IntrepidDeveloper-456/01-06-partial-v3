package com.pdmcourse2026.basictemplate.ui.ranking

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pdmcourse2026.basictemplate.ui.components.ErrorState
import com.pdmcourse2026.basictemplate.ui.components.LoadingState

/**
 * Pantalla de ranking. Vuelve a consultar la API cada vez que se entra (por eso
 * la carga la dispara la pantalla con LaunchedEffect, no el init del ViewModel) y
 * permite recargar deslizando hacia abajo. [onBackToVote] regresa a votar.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RankingScreen(
  onBackToVote: () -> Unit,
  viewModel: RankingViewModel = viewModel(),
) {
  val state by viewModel.uiState.collectAsState()

  // Cada vez que se muestra la pantalla, se pide el ranking fresco.
  LaunchedEffect(Unit) {
    viewModel.refresh(pullToRefresh = false)
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Ranking") },
        colors = topAppBarColors(
          containerColor = MaterialTheme.colorScheme.primary,
          titleContentColor = MaterialTheme.colorScheme.onPrimary,
        ),
      )
    },
    bottomBar = {
      OutlinedButton(
        onClick = onBackToVote,
        modifier = Modifier
          .fillMaxWidth()
          .padding(16.dp),
      ) {
        Text("Volver a votar")
      }
    },
  ) { padding ->
    PullToRefreshBox(
      isRefreshing = state.isRefreshing,
      onRefresh = { viewModel.refresh(pullToRefresh = true) },
      modifier = Modifier
        .fillMaxSize()
        .padding(padding),
    ) {
      when {
        state.isLoading -> LoadingState()

        state.errorMessage != null -> ErrorState(
          message = state.errorMessage!!,
          onRetry = { viewModel.refresh(pullToRefresh = false) },
        )

        else -> LazyColumn(
          modifier = Modifier.fillMaxSize(),
          contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          itemsIndexed(state.places, key = { _, place -> place.id }) { index, place ->
            // El primer lugar se muestra como banner; el resto como filas.
            if (index == 0) {
              WinnerBanner(place = place)
            } else {
              RankRow(position = index + 1, place = place)
            }
          }
        }
      }
    }
  }
}
