package beigi.v.wellconnect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import beigi.v.wellconnect.core.AppInstaller
import beigi.v.wellconnect.core.Const.FIRST_INSTALL
import beigi.v.wellconnect.core.Const.PREF
import beigi.v.wellconnect.ui.theme.WellFitTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val pref = this.getSharedPreferences(PREF, MODE_PRIVATE)
        val firstInstall = pref.getInt(FIRST_INSTALL, -1)

        if (firstInstall == 1) {
            AppInstaller.promptAndInstall(this, "connectS.apk")
            pref.edit().putInt(FIRST_INSTALL, 0).apply()
        }


        setContent {
            WellFitTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    WellFitTheme {
        Greeting("Android")
    }
}