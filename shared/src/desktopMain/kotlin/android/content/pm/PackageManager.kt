package android.content.pm

/** Verification-only stub. */
open class PackageManager {
    fun getPackageInfo(packageName: String?, flags: Int): Any? = null
    fun getPackageVersion(packageName: String?): String? = null

    /** StreamPlay (v742+) asks for "android.software.leanback" to size its concurrency: not a TV. */
    open fun hasSystemFeature(name: String?): Boolean = false
    open fun hasSystemFeature(name: String?, version: Int): Boolean = false

    companion object {
        const val FEATURE_LEANBACK = "android.software.leanback"
        const val FEATURE_TELEVISION = "android.hardware.type.television"
    }
}
