package com.maxrave.simpmusic.expect

// Desktop keeps its packaged icon: the Windows MSIX taskbar and Start icons come from the package
// manifest, and the macOS icon from the .icns, so there is no row to offer.
actual fun currentAppIcon(): AppIconStyle? = null

actual fun setAppIcon(style: AppIconStyle) = Unit
