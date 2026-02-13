package com.example.apiapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.apiapp.ui.theme.ApiAppTheme
import com.example.apiapp.viewmodel.HololiveViewModel

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModel = HololiveViewModel()
        viewModel.getTalent()
        installSplashScreen()
        setContent {
            // Calculem la WindowSizeClass per saber si és COMPACT, MEDIUM o EXPANDED
            val windowSize = calculateWindowSizeClass(this)

            Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                ExempleResponsiveAdaptative(windowSize.widthSizeClass)
            }
        }
    }
}

@Composable
fun ExempleResponsiveAdaptative(widthSizeClass: WindowWidthSizeClass) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Mostrem la categoria de la pantalla actual
        Text(text = "Categoria d'amplada: $widthSizeClass", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(20.dp))

        // Exemple adaptatiu amb BoxWithConstraints
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            // Aquí estem usant 'maxWidth', que prové de l'scope de BoxWithConstraints
            if (this.maxWidth < 412.dp) {
                DispositivPetit()
            } else {
                DispositivGran()
            }
        }
    }
}

@Composable
fun DispositivPetit() {
    // Disseny vertical per a pantalles estretes
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Card(modifier = Modifier.fillMaxWidth(0.9f)) { // Utilitzem percentatges
            Column(modifier = Modifier.padding(16.dp)) {
                // Substitueix 'android_logo' per un recurs real
                Icon(painterResource(id = android.R.drawable.ic_menu_gallery), contentDescription = "Imatge")
                Text("Títol: Mode Compacte", style = MaterialTheme.typography.titleLarge)
                Text("En pantalles petites, el contingut s'apila verticalment.")
            }
        }
    }
}

@Composable
fun DispositivGran() {
    // Disseny horitzontal per a pantalles amples o tauletes
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Card(modifier = Modifier.weight(1f).padding(8.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Títol: Mode Expandit", style = MaterialTheme.typography.titleLarge)
                Text("En pantalles amples, aprofitem l'espai horitzontal.")
            }
        }
        Icon(
            painterResource(id = android.R.drawable.ic_menu_gallery),
            contentDescription = "Imatge",
            modifier = Modifier.size(100.dp)
        )
    }
}