package android.app

/** StreamPlay checks `getSystemService("uimode") is UiModeManager` for TV mode; Context returns null. */
class UiModeManager {
    fun getCurrentModeType(): Int = 1 // Configuration.UI_MODE_TYPE_NORMAL
}
