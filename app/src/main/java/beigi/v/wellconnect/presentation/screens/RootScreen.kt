package beigi.v.wellconnect.presentation.screens

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import beigi.v.wellconnect.core.navigation.DestinationRouts
import beigi.v.wellconnect.core.navigation.SecondNavGraph
import beigi.v.wellconnect.presentation.ui.composables.spacer.HeightSpacer6
import beigi.v.wellconnect.presentation.ui.composables.spacer.HeightSpacer8
import beigi.v.wellconnect.presentation.ui.theme.BaseTexts.APP_NAME
import beigi.v.wellconnect.presentation.ui.theme.ButtonText.SETTINGS
import beigi.v.wellconnect.presentation.ui.theme.IconMenu
import beigi.v.wellconnect.presentation.ui.theme.Light
import beigi.v.wellconnect.presentation.ui.theme.LogoWithText
import beigi.v.wellconnect.presentation.ui.theme.Primary
import coil.compose.AsyncImage
import coil.request.ImageRequest
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RootScreen() {
    val navController = rememberNavController()
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet {
                AsyncImage(
                    ImageRequest.Builder(context).data(LogoWithText).build(),
                    contentDescription = "Logo",
                    modifier = Modifier
                        .size(100.dp)
                        .align(Alignment.CenterHorizontally)
                )
                HeightSpacer8()
                NavigationDrawerItem(
                    label = { Text(APP_NAME, fontSize = 18.sp, color = Primary) },
                    selected = false,
                    onClick = {
                        scope.launch {
                            navController.navigate(DestinationRouts.Main.route) {
                                launchSingleTop = true
                            }
                            drawerState.close()
                        }
                    },
                    shape = RoundedCornerShape(15.dp),
                    colors = NavigationDrawerItemDefaults.colors(
                        unselectedIconColor = Primary,
                        selectedIconColor = Light,
                        unselectedTextColor = Primary,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp)
                )
                HeightSpacer6()
                NavigationDrawerItem(
                    label = { Text(SETTINGS, fontSize = 18.sp, color = Primary) },
                    selected = false,
                    onClick = {
                        scope.launch {
                            navController.navigate(DestinationRouts.Settings.route) {
                                launchSingleTop = true
                            }
                            drawerState.close()
                        }
                    },
                    shape = RoundedCornerShape(15.dp),
                    colors = NavigationDrawerItemDefaults.colors(
                        unselectedIconColor = Primary,
                        selectedIconColor = Light,
                        unselectedTextColor = Primary,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp)
                )
            }
        },
        drawerState = drawerState,
        gesturesEnabled = true
    ) {
        Scaffold(topBar = {
            TopAppBar(
                title = { Text(APP_NAME, fontSize = 18.sp, color = Light) },
                navigationIcon = {
                    IconButton(onClick = {
                        scope.launch {
                            if (drawerState.isOpen) drawerState.close() else drawerState.open()
                        }
                    }) {
                        Icon(
                            painter = painterResource(IconMenu),
                            contentDescription = "menu",
                            modifier = Modifier.size(32.dp),
                            tint = Light
                        )
                    }
                },
                expandedHeight = 60.dp,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Primary
                )
            )
        }) {
            SecondNavGraph(navController)
        }
    }
}