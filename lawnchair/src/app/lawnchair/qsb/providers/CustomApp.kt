package app.lawnchair.qsb.providers

import android.widget.Toast
import app.lawnchair.preferences2.PreferenceManager2
import com.android.launcher3.Launcher
import com.android.launcher3.R
import com.patrykmichalik.opto.core.firstBlocking

data object CustomApp : QsbSearchProvider(
    id = "custom_app",
    name = R.string.search_provider_custom,
    icon = R.drawable.ic_qsb_search,
    packageName = "",
    website = "",
    type = QsbSearchProviderType.LOCAL,
) {
    override suspend fun launch(launcher: Launcher, forceWebsite: Boolean) {
        val prefs = PreferenceManager2.getInstance(launcher)
        val packageName = prefs.customSearchPackageName.firstBlocking()

        if (packageName.isNotEmpty()) {
            val intent = launcher.packageManager.getLaunchIntentForPackage(packageName)
            if (intent != null) {
                launcher.startActivity(intent)
            } else {
                Toast.makeText(launcher, R.string.custom_search_app_not_found, Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(launcher, R.string.custom_search_app_not_found, Toast.LENGTH_SHORT).show()
        }
    }
}
