package beigi.v.wellconnect

import android.app.Application
import beigi.v.wellconnect.domain.AppInstaller
import beigi.v.wellconnect.core.Const.FIRST_INSTALL
import beigi.v.wellconnect.core.Const.PREF

class ConnectApplication() : Application() {
    override fun onCreate() {
        super.onCreate()
        val pref = applicationContext.getSharedPreferences(PREF, MODE_PRIVATE)

        val firstLaunch = pref.getInt(FIRST_INSTALL, -1)
        if (firstLaunch != 0) {
            pref.edit().putInt(FIRST_INSTALL, 1).apply()
        }
    }
}