package beigi.v.wellconnect.presentation.screens

import android.widget.Toast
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
import beigi.v.wellconnect.presentation.ui.composables.dialog.ChangeVisibilityDialog
import beigi.v.wellconnect.presentation.ui.composables.spacer.HeightSpacer32

private var connectionState by mutableStateOf(ConnectionStatus.DISCONNECTED)

@Composable
fun MainScreen(navController: NavController) {
    val context = LocalContext.current
    val timerVm: TimerViewModel = viewModel()
    connectionState = timerVm.connectionStatus.collectAsState().value
    var showVisibilityDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HeightSpacer32()
        TimerScreen()
        HeightSpacer32()
        VpnPrimaryButton(
            connectionState,
            onConnectClick = {
                timerVm.connectingSimulation()
            },
            onDisconnectClick = {
                timerVm.disConnectingSimulation()
            },
            onLongPress = {
                showVisibilityDialog = true
            },
            modifier = Modifier,
        )
        // location section

        if (showVisibilityDialog) {
            ChangeVisibilityDialog(onDismissRequest = { showVisibilityDialog = false }) {
                Toast.makeText(context, "confirm", Toast.LENGTH_SHORT).show()
            }
        }
    }
}