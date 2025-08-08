package beigi.v.wellconnect.presentation.ui.composables.buttons

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import beigi.v.wellconnect.data.model.ConnectionStatus
import beigi.v.wellconnect.presentation.ui.composables.VpnButtonText
import beigi.v.wellconnect.presentation.ui.composables.VpnFlashIcon
import beigi.v.wellconnect.presentation.ui.composables.shadows.VpnFirstShadow
import beigi.v.wellconnect.presentation.ui.composables.shadows.VpnSecondShadow
import beigi.v.wellconnect.presentation.ui.composables.spacer.HeightSpacer8
import beigi.v.wellconnect.presentation.ui.theme.ButtonText.CONNECTING
import beigi.v.wellconnect.presentation.ui.theme.ButtonText.TAP_TO_CONNECT
import beigi.v.wellconnect.presentation.ui.theme.ButtonText.TAP_TO_DISCONNECT
import beigi.v.wellconnect.presentation.ui.theme.DisconnectedGray
import beigi.v.wellconnect.presentation.ui.theme.Primary
import beigi.v.wellconnect.presentation.ui.theme.Secondary

@Composable
fun VpnPrimaryButton(
    connectionStatus: ConnectionStatus,
    onDisconnectClick: () -> Unit,
    onConnectClick: () -> Unit,
    onLongPress: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(260.dp), contentAlignment = Alignment.Center
    ) {
        VpnSecondShadow()
        VpnFirstShadow()

        when (connectionStatus) {
            ConnectionStatus.DISCONNECTED -> {
                DisconnectedCard(
                    onClick = { onConnectClick() },
                    onLongClick = { onLongPress() })
            }

            ConnectionStatus.CONNECTED -> {
                ConnectedCard { onDisconnectClick() }
            }

            ConnectionStatus.PENDING -> {
                PendingCard { onDisconnectClick() }
            }
        }
    }


}

@Composable
fun DisconnectedCard(onClick: () -> Unit, onLongClick: () -> Unit) {
    Card(
        onClick = {},
        colors = CardDefaults.cardColors(
            containerColor = DisconnectedGray
        ),
        shape = CircleShape,
        modifier = Modifier
            .size(200.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTapGestures(
                        onLongPress = { onLongClick() },
                        onTap = { onClick() }
                    )
                },
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            VpnFlashIcon()
            HeightSpacer8()
            VpnButtonText(TAP_TO_CONNECT)
        }
    }
}

@Composable
fun ConnectedCard(onClick: () -> Unit) {
    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = Primary
        ),
        shape = CircleShape,
        modifier = Modifier.size(200.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            VpnFlashIcon()
            HeightSpacer8()
            VpnButtonText(TAP_TO_DISCONNECT)
        }
    }
}

@Composable
fun PendingCard(onClick: () -> Unit) {
    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = Secondary
        ),
        shape = CircleShape,
        modifier = Modifier.size(200.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            VpnFlashIcon()
            HeightSpacer8()
            VpnButtonText(CONNECTING)
        }
    }
}