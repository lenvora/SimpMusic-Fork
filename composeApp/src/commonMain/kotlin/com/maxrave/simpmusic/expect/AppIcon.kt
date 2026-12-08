package com.maxrave.simpmusic.expect

/** The launcher icons a user can pick in Settings. DEFAULT is the icon the app ships with. */
enum class AppIconStyle {
    DEFAULT,
    AMBLEM,
    LOGO1,
    LOGO1_DARK,
    LOGO1_CLEAR,
    LOGO2,
    LOGO2_DARK,
    LOGO2_CLEAR,
    LOGO3,
    LOGO3_DARK,
    LOGO3_CLEAR,
    LOGO4,
    PINKY,
    PINKY_DARK,
    PINKY_CLEAR,
}

/** The launcher icon in use, or null where the app cannot change it (Desktop), which hides the setting. */
expect fun currentAppIcon(): AppIconStyle?

/** Switches the launcher icon, then closes the app: the user reopens it from the new icon. */
expect fun setAppIcon(style: AppIconStyle)
