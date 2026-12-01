package com.lawhquran.app.feature

/** Every large feature that might later be free, limited or premium. */
enum class Feature {
    VOICE_SEARCH,
    MISTAKE_DETECTION,
    ADVANCED_REVISION,
    DETAILED_STATS,
    MULTI_PROFILE,
    CLOUD_BACKUP,
}

/**
 * The single place that decides whether a feature is available.
 *
 * For now everything is open, except mistake detection, which is postponed.
 * The free/premium split is decided after the app is built (milestone 12);
 * only this object will need to change then.
 */
object FeatureGate {
    fun isEnabled(feature: Feature): Boolean = when (feature) {
        Feature.MISTAKE_DETECTION -> false
        else -> true
    }
}
