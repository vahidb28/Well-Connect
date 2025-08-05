package beigi.v.wellconnect.presentation.ui.composables

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import beigi.v.wellconnect.presentation.ui.theme.IconFlash

@Composable
fun VpnButtonText(text: String) {
    Text(
        text = text,
        fontSize = 24.sp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 8.dp, end = 8.dp),
        textAlign = TextAlign.Center,
        color = Color.White
    )
}

@Composable
fun VpnFlashIcon() {
    Icon(painter = painterResource(IconFlash), contentDescription = "flash", tint = Color.White)
}