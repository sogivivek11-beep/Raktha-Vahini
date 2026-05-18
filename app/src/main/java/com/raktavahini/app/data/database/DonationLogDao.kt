package com.raktavahini.app.data.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.raktavahini.app.data.model.DonationLog

@Dao
interface DonationLogDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: DonationLog): Long

    @Query("SELECT * FROM donation_logs ORDER BY donationDate DESC")
    fun getAllLogs(): LiveData<List<DonationLog>>

    @Query("SELECT * FROM donation_logs WHERE donorId = :donorId ORDER BY donationDate DESC")
    fun getLogsByDonor(donorId: Int): LiveData<List<DonationLog>>

    @Query("SELECT COUNT(*) FROM donation_logs")
    suspend fun getLogCount(): Int
}
