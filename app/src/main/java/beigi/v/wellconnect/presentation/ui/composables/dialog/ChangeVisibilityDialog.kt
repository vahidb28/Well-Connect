package beigi.v.wellconnect.presentation.ui.composables.dialog

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.SecureFlagPolicy
import beigi.v.wellconnect.presentation.ui.composables.buttons.CancelButton
import beigi.v.wellconnect.presentation.ui.composables.buttons.ConfirmButton
import beigi.v.wellconnect.presentation.ui.composables.spacer.HeightSpacer16
import beigi.v.wellconnect.presentation.ui.composables.spacer.WidthSpacer6
import beigi.v.wellconnect.presentation.ui.theme.Light
import beigi.v.wellconnect.presentation.ui.theme.Message.VISIBILITY_CONFORM_MESSAGE

@Composable
fun ChangeVisibilityDialog(onDismissRequest: () -> Unit, onConfirmRequest: () -> Unit) {
    Dialog(
        onDismissRequest = { onDismissRequest() },
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true,
            securePolicy = SecureFlagPolicy.SecureOn,
            usePlatformDefaultWidth = false
        ),
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Light
            )
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(VISIBILITY_CONFORM_MESSAGE)
                HeightSpacer16()
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CancelButton(modifier = Modifier.weight(0.5f), onClick = { onDismissRequest() })
                    WidthSpacer6()
                    ConfirmButton(modifier = Modifier.weight(0.5f)) { onConfirmRequest() }
                }
            }
        }
    }
}