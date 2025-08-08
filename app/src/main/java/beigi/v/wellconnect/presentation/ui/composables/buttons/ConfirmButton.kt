package beigi.v.wellconnect.presentation.ui.composables.buttons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import beigi.v.wellconnect.presentation.ui.theme.ButtonText.YES
import beigi.v.wellconnect.presentation.ui.theme.Light
import beigi.v.wellconnect.presentation.ui.theme.Primary

@Composable
fun ConfirmButton(modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = { onClick() }, modifier = modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = Light
        ),
        border = BorderStroke(width = 1.dp, color = Primary),
        shape = RoundedCornerShape(10.dp),
    ) {
        Text(text = YES, color = Primary)
    }
}