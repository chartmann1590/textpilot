package com.charles.messenger.common.util

import android.app.Activity
import android.content.Context
import com.google.android.gms.ads.MobileAds
import com.google.android.ump.ConsentInformation
import com.google.android.ump.ConsentRequestParameters
import com.google.android.ump.UserMessagingPlatform
import timber.log.Timber

/**
 * Google User Messaging Platform consent. Ads are only initialized and requested once
 * [canRequestAds] is true, and the user can change their choice from About.
 */
object AdConsent {

    fun canRequestAds(context: Context): Boolean =
        UserMessagingPlatform.getConsentInformation(context).canRequestAds()

    fun isPrivacyOptionsRequired(context: Context): Boolean =
        UserMessagingPlatform.getConsentInformation(context).privacyOptionsRequirementStatus ==
            ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED

    /** Asks for consent where the law requires it, then initializes ads if allowed. */
    fun gather(activity: Activity, onDone: () -> Unit = {}) {
        val info = UserMessagingPlatform.getConsentInformation(activity)
        info.requestConsentInfoUpdate(
            activity,
            ConsentRequestParameters.Builder().build(),
            {
                UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity) { error ->
                    if (error != null) Timber.w("Consent form error: ${error.message}")
                    finish(activity, onDone)
                }
            },
            { error ->
                Timber.w("Consent info update failed: ${error.message}")
                finish(activity, onDone)
            }
        )
    }

    fun showPrivacyOptions(activity: Activity) {
        UserMessagingPlatform.showPrivacyOptionsForm(activity) { error ->
            if (error != null) Timber.w("Privacy options error: ${error.message}")
        }
    }

    private fun finish(activity: Activity, onDone: () -> Unit) {
        if (canRequestAds(activity)) {
            MobileAds.initialize(activity) {}
        }
        onDone()
    }
}
