package beigi.v.wellconnect.presentation.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import beigi.v.wellconnect.data.model.ConnectionStatus
import beigi.v.wellconnect.domain.TimerViewModel
import beigi.v.wellconnect.presentation.ui.composables.TimerScreen
import beigi.v.wellconnect.presentation.ui.composables.buttons.VpnPrimaryButton
import beigi.v.wellconnect.presentation.ui.composables.spacer.HeightSpacer16
import beigi.v.wellconnect.presentation.ui.composables.spacer.HeightSpacer32

private var connectionState by mutableStateOf(ConnectionStatus.DISCONNECTED)

@Composable
fun MainScreen(navController: NavController) {
    val context = LocalContext.current
    val timerVm: TimerViewModel = viewModel()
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
            Toast.makeText(context, "Connecting...", Toast.LENGTH_LONG).show()
        }, onDisconnectClick = {
            Toast.makeText(context, "Disconnecting...", Toast.LENGTH_LONG).show()

        })
        // location section
    }
}