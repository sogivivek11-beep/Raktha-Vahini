package com.raktavahini.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "donors")
data class Donor(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val bloodGroup: String,
    val phone: String,
    val location: String,
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val lastDonationDate: Long = 0L,
    val isEligible: Boolean = true,
    val isAvailable: Boolean = true,
    val registeredAt: Long = System.currentTimeMillis()
) {
    fun isCurrentlyEligible(): Boolean {
        if (lastDonationDate == 0L) return true
        val daysSinceLastDonation = (System.currentTimeMillis() - lastDonationDate) / (1000 * 60 * 60 * 24)
        return daysSinceLastDonation >= 90
    }
}
