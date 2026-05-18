package com.raktavahini.app.data.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.raktavahini.app.data.model.Donor

@Dao
interface DonorDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDonor(donor: Donor): Long

    @Update
    suspend fun updateDonor(donor: Donor)

    @Delete
    suspend fun deleteDonor(donor: Donor)

    @Query("SELECT * FROM donors ORDER BY name ASC")
    fun getAllDonors(): LiveData<List<Donor>>

    @Query("SELECT * FROM donors WHERE bloodGroup = :bloodGroup AND isAvailable = 1 ORDER BY name ASC")
    fun getDonorsByBloodGroup(bloodGroup: String): LiveData<List<Donor>>

    @Query("SELECT * FROM donors WHERE id = :id")
    suspend fun getDonorById(id: Int): Donor?

    @Query("SELECT * FROM donors WHERE phone = :phone LIMIT 1")
    suspend fun getDonorByPhone(phone: String): Donor?

    @Query("UPDATE donors SET isAvailable = :available WHERE id = :id")
    suspend fun updateAvailability(id: Int, available: Boolean)

    @Query("UPDATE donors SET lastDonationDate = :date WHERE id = :id")
    suspend fun updateLastDonationDate(id: Int, date: Long)

    @Query("SELECT COUNT(*) FROM donors")
    suspend fun getDonorCount(): Int
}
