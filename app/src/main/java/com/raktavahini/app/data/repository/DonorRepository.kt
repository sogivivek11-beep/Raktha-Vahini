package com.raktavahini.app.data.repository

import androidx.lifecycle.LiveData
import com.raktavahini.app.data.database.DonationLogDao
import com.raktavahini.app.data.database.DonorDao
import com.raktavahini.app.data.model.DonationLog
import com.raktavahini.app.data.model.Donor

class DonorRepository(
    private val donorDao: DonorDao,
    private val donationLogDao: DonationLogDao
) {

    val allDonors: LiveData<List<Donor>> = donorDao.getAllDonors()
    val allLogs: LiveData<List<DonationLog>> = donationLogDao.getAllLogs()

    suspend fun insertDonor(donor: Donor): Long = donorDao.insertDonor(donor)

    suspend fun updateDonor(donor: Donor) = donorDao.updateDonor(donor)

    fun getDonorsByBloodGroup(bloodGroup: String): LiveData<List<Donor>> =
        donorDao.getDonorsByBloodGroup(bloodGroup)

    suspend fun getDonorByPhone(phone: String): Donor? = donorDao.getDonorByPhone(phone)

    suspend fun updateAvailability(id: Int, available: Boolean) =
        donorDao.updateAvailability(id, available)

    suspend fun logDonation(donorId: Int, donorName: String, bloodGroup: String, location: String): Long {
        val log = DonationLog(
            donorId = donorId,
            donorName = donorName,
            bloodGroup = bloodGroup,
            location = location,
            donationDate = System.currentTimeMillis()
        )
        donorDao.updateLastDonationDate(donorId, System.currentTimeMillis())
        return donationLogDao.insertLog(log)
    }

    fun getLogsByDonor(donorId: Int): LiveData<List<DonationLog>> =
        donationLogDao.getLogsByDonor(donorId)

    suspend fun getDonorCount(): Int = donorDao.getDonorCount()
}
