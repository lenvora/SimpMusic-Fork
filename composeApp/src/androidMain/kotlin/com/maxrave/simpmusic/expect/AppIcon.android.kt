package com.maxrave.simpmusic.expect

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import com.maxrave.media3.di.stopService
import org.koin.mp.KoinPlatform.getKoin

// One <activity-alias> per icon in androidApp's manifest. The names are written out in full
// because a dot-prefixed alias in the manifest resolves against the NAMESPACE
// (com.maxrave.simpmusic), not the application id — the two differ in the regular build
// (com.lenvora.simplymusic) and again in the vivo one (com.spotify.music). They are fixed
// forever: renaming one strands every install that has it enabled.
private fun AppIconStyle.component(context: Context): ComponentName {
    val name =
        when (this) {
            AppIconStyle.DEFAULT -> "com.maxrave.simpmusic.AppIconDefault"
            AppIconStyle.AMBLEM -> "com.maxrave.simpmusic.AppIconAmblem"
            AppIconStyle.LOGO1 -> "com.maxrave.simpmusic.AppIconLogo1"
            AppIconStyle.LOGO1_DARK -> "com.maxrave.simpmusic.AppIconLogo1Dark"
            AppIconStyle.LOGO1_CLEAR -> "com.maxrave.simpmusic.AppIconLogo1Clear"
            AppIconStyle.LOGO2 -> "com.maxrave.simpmusic.AppIconLogo2"
            AppIconStyle.LOGO2_DARK -> "com.maxrave.simpmusic.AppIconLogo2Dark"
            AppIconStyle.LOGO2_CLEAR -> "com.maxrave.simpmusic.AppIconLogo2Clear"
            AppIconStyle.LOGO3 -> "com.maxrave.simpmusic.AppIconLogo3"
            AppIconStyle.LOGO3_DARK -> "com.maxrave.simpmusic.AppIconLogo3Dark"
            AppIconStyle.LOGO3_CLEAR -> "com.maxrave.simpmusic.AppIconLogo3Clear"
            AppIconStyle.LOGO4 -> "com.maxrave.simpmusic.AppIconLogo4"
            AppIconStyle.PINKY -> "com.maxrave.simpmusic.AppIconPinky"
            AppIconStyle.PINKY_DARK -> "com.maxrave.simpmusic.AppIconPinkyDark"
            AppIconStyle.PINKY_CLEAR -> "com.maxrave.simpmusic.AppIconPinkyClear"
        }
    return ComponentName(context, name)
}

actual fun currentAppIcon(): AppIconStyle? {
    val context: Context = getKoin().get()
    val packageManager = context.packageManager
    // An alias never switched is in its manifest state: only DEFAULT is enabled there.
    return AppIconStyle.entries.firstOrNull { style ->
        packageManager.getComponentEnabledSetting(style.component(context)) ==
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED
    } ?: AppIconStyle.DEFAULT
}

actual fun setAppIcon(style: AppIconStyle) {
    val context: Context = getKoin().get()
    val packageManager = context.packageManager
    // Enable the new one first, so the app is never left with no launcher entry.
    packageManager.setComponentEnabledSetting(
        style.component(context),
        PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
        PackageManager.DONT_KILL_APP,
    )
    AppIconStyle.entries.filter { it != style }.forEach {
        packageManager.setComponentEnabledSetting(
            it.component(context),
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP,
        )
    }
    // DONT_KILL_APP keeps the process alive until every alias is switched; closing it is the user's
    // confirmed choice, done the way a backup restore does it (stop playback, then exit).
    stopService(context)
    Runtime.getRuntime().exit(0)
}
