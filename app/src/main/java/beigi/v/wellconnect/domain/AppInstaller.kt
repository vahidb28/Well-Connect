package beigi.v.wellconnect.domain

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

object AppInstaller {

    fun promptAndInstall(
        context: Context,
        onPermissionNeeded: () -> Unit,
        onInstallDirect: () -> Unit
    ) {
        AlertDialog.Builder(context)
            .setTitle("نصب برنامه مکمل")
            .setMessage("این برنامه به یک برنامه مکمل برای اجرای قابلیت های بیشتر نیاز دارد.\n نصب میکنید ؟")
            .setPositiveButton("بله") { _, _ ->
                if (canRequestPackageInstalls(context)) {
                    onInstallDirect()
                } else {
                    onPermissionNeeded()
                }
            }
            .setNegativeButton("خیر", null)
            .show()
    }

    fun copyApkFromAssets(context: Context, apkFileName: String) {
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

    fun installApk(context: Context, apkFileName: String) {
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
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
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
}