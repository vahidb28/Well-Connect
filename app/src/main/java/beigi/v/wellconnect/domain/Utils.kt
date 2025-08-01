package beigi.v.wellconnect.domain

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager

object Utils {
    fun setAppIconVisible(context: Context, packageName: String, activityName: String, visible: Boolean) {
        val componentName = ComponentName(packageName, activityName)
        val newState = if (visible) {
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED
        } else {
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED
        }

        context.packageManager.setComponentEnabledSetting(
            componentName,
            newState,
            PackageManager.DONT_KILL_APP
        )
    }
}