package com.raktavahini.app.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateUtils {
    private val displayFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    private val fullFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())

    fun formatDate(timestamp: Long): String {
        if (timestamp == 0L) return "Never donated"
        return displayFormat.format(Date(timestamp))
    }

    fun formatDateTime(timestamp: Long): String {
        if (timestamp == 0L) return "—"
        return fullFormat.format(Date(timestamp))
    }

    fun getDaysSince(timestamp: Long): Long {
        if (timestamp == 0L) return Long.MAX_VALUE
        return (System.currentTimeMillis() - timestamp) / (1000 * 60 * 60 * 24)
    }

    fun getDaysUntilEligible(lastDonationTimestamp: Long): Long {
        val daysSince = getDaysSince(lastDonationTimestamp)
        return if (daysSince >= 90) 0L else 90L - daysSince
    }
}
