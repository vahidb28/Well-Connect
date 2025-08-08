package beigi.v.wellconnect.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import beigi.v.wellconnect.data.model.ConnectionStatus
import beigi.v.wellconnect.domain.TimerViewModel
import beigi.v.wellconnect.presentation.ui.composables.TimerScreen
import beigi.v.wellconnect.presentation.ui.composables.buttons.VpnPrimaryButton
import beigi.v.wellconnect.presentation.ui.composables.spacer.HeightSpacer32

private var connectionState by mutableStateOf(ConnectionStatus.DISCONNECTED)

@Composable
fun MainScreen(navController: NavController) {
    val context = LocalContext.current
    val timerVm: TimerViewModel = viewModel()
    connectionState = timerVm.connectionStatus.collectAsState().value
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HeightSpacer32()
        TimerScreen()
        // counter section
        HeightSpacer32()
        // button section
        VpnPrimaryButton(connectionState, onConnectClick = {
            timerVm.connectingSimulation()
        }, onDisconnectClick = {
            timerVm.disConnectingSimulation()
        })
        // location section
    }
}