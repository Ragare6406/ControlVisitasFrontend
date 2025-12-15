package pmdm.proyecto.controlvisitas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import dagger.hilt.android.AndroidEntryPoint
import pmdm.proyecto.controlvisitas.navigation.AppNavigation
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import pmdm.proyecto.controlvisitas.cliente.ui.viewmodel.AppViewModel


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: AppViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {

        val splash = installSplashScreen()

        super.onCreate(savedInstanceState)

        splash.setKeepOnScreenCondition {
            viewModel.isLoading
        }
        
        enableEdgeToEdge()
        setContent {
            AppNavigation()
        }
    }
}