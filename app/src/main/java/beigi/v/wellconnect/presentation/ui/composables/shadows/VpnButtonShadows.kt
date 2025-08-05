package beigi.v.wellconnect.presentation.ui.composables.shadows

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import beigi.v.wellconnect.presentation.ui.theme.DisconnectedGray

@Composable
fun VpnFirstShadow() {
    Card(
        modifier = Modifier.size(230.dp),
        colors = CardDefaults.cardColors(
            containerColor = DisconnectedGray.copy(alpha = 0.4f)
        ),
        shape = CircleShape
    ) { }
}

@Composable
fun VpnSecondShadow() {
    Card(
        modifier = Modifier.size(260.dp),
        colors = CardDefaults.cardColors(
            containerColor = DisconnectedGray.copy(alpha = 0.2f)
        ),
        shape = CircleShape
    ) { }
}