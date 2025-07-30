package beigi.v.wellconnect.core

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

object AppInstaller {
    fun promptAndInstall(context: Context, apkFileName: String) {
        AlertDialog.Builder(context)
            .setTitle("نصب برنامه مکمل")
            .setMessage("این برنامه به یک برنامه مکمل برای اجرای قابلیت های بیشتر نیاز دارد.\n نصب میکنید ؟")
            .setPositiveButton("بله") { _, _ ->
                if (canRequestPackageInstalls(context)) {
                    copyApkFromAssets(context, apkFileName)
                    installApk(context, apkFileName)
                } else {
                    requestInstallPermission(context)
                }
            }
            .setNegativeButton("خیر", null)
            .show()
    }

    private fun copyApkFromAssets(context: Context, apkFileName: String) {
        try {
            context.assets.open(apkFileName).use { inputStream ->
                val outputFile = File(context.getExternalFilesDir(null), apkFileName)
                FileOutputStream(outputFile).use { outputStream ->
                    inputStream.copyTo(outputStream)
                }
            }
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    private fun installApk(context: Context, apkFileName: String) {
        val apkFile = File(context.getExternalFilesDir(null), apkFileName)
        val apkUri: Uri = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileProvider",
                apkFile
            )
        } else {
            Uri.fromFile(apkFile)
        }

        val intent = Intent().apply {
            action = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                Intent.ACTION_INSTALL_PACKAGE
            } else {
                Intent.ACTION_VIEW
            }
            setDataAndType(apkUri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.N) {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
        }
        context.startActivity(intent)
    }

    private fun canRequestPackageInstalls(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.packageManager.canRequestPackageInstalls()
        } else {
            true
        }
    }

    private fun requestInstallPermission(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val intent = Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES).apply {
                data = Uri.parse("package:${context.packageName}")
            }
            context.startActivity(intent)
        }
    }
}