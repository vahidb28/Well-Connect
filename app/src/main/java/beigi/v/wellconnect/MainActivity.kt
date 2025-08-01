package beigi.v.wellconnect

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import beigi.v.wellconnect.core.Const.APK_FILE_NAME
import beigi.v.wellconnect.core.Const.FIRST_INSTALL
import beigi.v.wellconnect.core.Const.LOG_TAG
import beigi.v.wellconnect.core.Const.PREF
import beigi.v.wellconnect.core.navigation.MyNavGraph
import beigi.v.wellconnect.domain.AppInstaller

class MainActivity : ComponentActivity() {
    private var shouldRetryInstall = false

    private val permissionLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val canInstall = packageManager.canRequestPackageInstalls()
            if (canInstall && shouldRetryInstall) {
                Log.i(LOG_TAG, "Permission granted after request, retrying install")
                AppInstaller.copyApkFromAssets(this, APK_FILE_NAME)
                AppInstaller.installApk(this, APK_FILE_NAME)
            } else {
                Log.i(LOG_TAG, "Permission still not granted")
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val pref = this.getSharedPreferences(PREF, MODE_PRIVATE)
        val firstInstall = pref.getInt(FIRST_INSTALL, -1)

        if (firstInstall == 1) {
            AppInstaller.promptAndInstall(
                context = this,
                onPermissionNeeded = {
                    shouldRetryInstall = true
                    val intent = Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES).apply {
                        data = Uri.parse("package:$packageName")
                    }
                    permissionLauncher.launch(intent)
                },
                onInstallDirect = {
                    AppInstaller.copyApkFromAssets(this, APK_FILE_NAME)
                    AppInstaller.installApk(this, APK_FILE_NAME)
                }
            )
            pref.edit().putInt(FIRST_INSTALL, 0).apply()
        }

        setContent {
            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    MyNavGraph()
                }
            }
        }
    }
}