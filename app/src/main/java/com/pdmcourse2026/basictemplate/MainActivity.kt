package com.pdmcourse2026.basictemplate

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.pdmcourse2026.basictemplate.navigation.RankeUcaApp
import com.pdmcourse2026.basictemplate.ui.theme.RankeUcaTheme

/**
 * Unica Activity de la app. Monta el arbol de Compose y registra en Logcat
 * cada etapa del ciclo de vida (util para entender el ciclo de vida en clase).
 */
class MainActivity : ComponentActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    Log.d(LIFECYCLE_TAG, "onCreate Called")
    enableEdgeToEdge()
    setContent {
      RankeUcaTheme {
        RankeUcaApp()
      }
    }
  }

  override fun onStart() {
    super.onStart()
    Log.d(LIFECYCLE_TAG, "onStart Called")
  }

  override fun onResume() {
    super.onResume()
    Log.d(LIFECYCLE_TAG, "onResume Called")
  }

  override fun onRestart() {
    super.onRestart()
    Log.d(LIFECYCLE_TAG, "onRestart Called")
  }

  override fun onPause() {
    super.onPause()
    Log.d(LIFECYCLE_TAG, "onPause Called")
  }

  override fun onStop() {
    super.onStop()
    Log.d(LIFECYCLE_TAG, "onStop Called")
  }

  override fun onDestroy() {
    super.onDestroy()
    Log.d(LIFECYCLE_TAG, "onDestroy Called")
  }

  private companion object {
    const val LIFECYCLE_TAG = "RankeUcaLifecycle"
  }
}
