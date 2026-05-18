package com.raktavahini.app.utils

import android.content.Context
import android.content.SharedPreferences

object PreferenceManager {
    private const val PREF_NAME = "rakta_vahini_prefs"
    private const val KEY_DONOR_ID = "donor_id"
    private const val KEY_DONOR_NAME = "donor_name"
    private const val KEY_BLOOD_GROUP = "blood_group"
    private const val KEY_PHONE = "phone"
    private const val KEY_LOCATION = "location"
    private const val KEY_IS_REGISTERED = "is_registered"
    private const val KEY_IS_AVAILABLE = "is_available"

    private fun getPrefs(context: Context): SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveDonorProfile(context: Context, id: Int, name: String, bloodGroup: String, phone: String, location: String) {
        getPrefs(context).edit().apply {
            putInt(KEY_DONOR_ID, id)
            putString(KEY_DONOR_NAME, name)
            putString(KEY_BLOOD_GROUP, bloodGroup)
            putString(KEY_PHONE, phone)
            putString(KEY_LOCATION, location)
            putBoolean(KEY_IS_REGISTERED, true)
            apply()
        }
    }

    fun getDonorId(context: Context): Int = getPrefs(context).getInt(KEY_DONOR_ID, -1)
    fun getDonorName(context: Context): String = getPrefs(context).getString(KEY_DONOR_NAME, "") ?: ""
    fun getBloodGroup(context: Context): String = getPrefs(context).getString(KEY_BLOOD_GROUP, "") ?: ""
    fun getPhone(context: Context): String = getPrefs(context).getString(KEY_PHONE, "") ?: ""
    fun getLocation(context: Context): String = getPrefs(context).getString(KEY_LOCATION, "") ?: ""
    fun isRegistered(context: Context): Boolean = getPrefs(context).getBoolean(KEY_IS_REGISTERED, false)
    fun isAvailable(context: Context): Boolean = getPrefs(context).getBoolean(KEY_IS_AVAILABLE, true)

    fun setAvailability(context: Context, available: Boolean) {
        getPrefs(context).edit().putBoolean(KEY_IS_AVAILABLE, available).apply()
    }

    fun clearAll(context: Context) {
        getPrefs(context).edit().clear().apply()
    }
}
