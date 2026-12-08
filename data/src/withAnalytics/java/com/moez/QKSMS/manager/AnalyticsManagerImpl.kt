/*
 * Copyright (C) 2017 Moez Bhatti <charles.bhatti@gmail.com>
 *
 * This file is part of messenger.
 *
 * messenger is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * messenger is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with messenger.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.charles.messenger.manager

import android.content.Context
import android.os.Bundle
import com.google.firebase.analytics.FirebaseAnalytics
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Google Play build analytics, sent to Firebase Analytics (disclosed in the privacy policy).
 * Event properties are short labels only; message text, numbers and contacts are never logged.
 */
@Singleton
class AnalyticsManagerImpl @Inject constructor(context: Context) : AnalyticsManager {

    private val firebase = FirebaseAnalytics.getInstance(context)

    override fun track(event: String, vararg properties: Pair<String, Any>) {
        val bundle = Bundle()
        properties.forEach { (key, value) ->
            val name = sanitize(key)
            when (value) {
                is Int -> bundle.putLong(name, value.toLong())
                is Long -> bundle.putLong(name, value)
                is Float -> bundle.putDouble(name, value.toDouble())
                is Double -> bundle.putDouble(name, value)
                else -> bundle.putString(name, value.toString().take(100))
            }
        }
        Timber.v("$event: $bundle")
        firebase.logEvent(sanitize(event), bundle)
    }

    override fun setUserProperty(key: String, value: Any) {
        Timber.v("$key: $value")
        firebase.setUserProperty(sanitize(key).take(24), value.toString().take(36))
    }

    private fun sanitize(name: String): String {
        val cleaned = name.replace(Regex("[^A-Za-z0-9_]"), "_").replace(Regex("_+"), "_").trim('_')
        val safe = if (cleaned.isNotEmpty() && cleaned[0].isLetter()) cleaned else "e_$cleaned"
        return safe.take(40)
    }
}
