package beigi.v.wellconnect.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import beigi.v.wellconnect.core.Const.PACKAGE_NAME
import beigi.v.wellconnect.core.Const.PACKAGE_NAME_ACTIVITY
import beigi.v.wellconnect.domain.Utils
import beigi.v.wellconnect.presentation.ui.composables.spacer.HeightSpacer16

@Composable
fun SettingsScreen(navController: NavController) {
    var isIconVisible by remember { mutableStateOf(false) }
    val context = LocalContext.current
    LaunchedEffect(isIconVisible) {
        Utils.setAppIconVisible(
            context = context,
            packageName = PACKAGE_NAME,
            activityName = PACKAGE_NAME_ACTIVITY,
            visible = isIconVisible
        )
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp), verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Settings", fontSize = 16.sp)
        HeightSpacer16()
        Button(onClick = {
            isIconVisible = !isIconVisible
        }) {
            Text(text = "Change the visibility", fontSize = 16.sp)

        }
    }
}