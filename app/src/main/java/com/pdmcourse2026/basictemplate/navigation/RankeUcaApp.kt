package com.pdmcourse2026.basictemplate.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.pdmcourse2026.basictemplate.ui.poll.PollScreen
import com.pdmcourse2026.basictemplate.ui.ranking.RankingScreen

/**
 * Raiz de la app: define el back stack y conecta cada destino con su pantalla.
 * Arranca en la votacion (Poll). Las pantallas reciben lambdas de navegacion,
 * no el back stack.
 */
@Composable
fun RankeUcaApp() {
  val backStack = rememberNavBackStack(Screen.Poll)

  NavDisplay(
    backStack = backStack,
    onBack = { backStack.removeLastOrNull() },
    entryProvider = entryProvider {
      entry<Screen.Poll> {
        PollScreen(onSeeRanking = { backStack.add(Screen.Ranking) })
      }
      entry<Screen.Ranking> {
        RankingScreen(onBackToVote = { backStack.removeLastOrNull() })
      }
    },
  )
}
