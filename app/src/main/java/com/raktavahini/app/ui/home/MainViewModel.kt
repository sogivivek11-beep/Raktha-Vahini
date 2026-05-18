package com.raktavahini.app.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.raktavahini.app.data.database.AppDatabase
import com.raktavahini.app.data.model.DonationLog
import com.raktavahini.app.data.model.Donor
import com.raktavahini.app.data.repository.DonorRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: DonorRepository
    val allDonors: LiveData<List<Donor>>
    val allLogs: LiveData<List<DonationLog>>

    init {
        val db = AppDatabase.getDatabase(application)
        repository = DonorRepository(db.donorDao(), db.donationLogDao())
        allDonors = repository.allDonors
        allLogs = repository.allLogs
    }

    fun getDonorsByBloodGroup(bloodGroup: String): LiveData<List<Donor>> =
        repository.getDonorsByBloodGroup(bloodGroup)

    fun insertDonor(donor: Donor, onResult: (Long) -> Unit) {
        viewModelScope.launch {
            val id = repository.insertDonor(donor)
            withContext(Dispatchers.Main) { onResult(id) }
        }
    }

    fun updateDonor(donor: Donor) {
        viewModelScope.launch { repository.updateDonor(donor) }
    }

    fun updateAvailability(id: Int, available: Boolean) {
        viewModelScope.launch { repository.updateAvailability(id, available) }
    }

    fun logDonation(donorId: Int, name: String, bloodGroup: String, location: String, onResult: () -> Unit) {
        viewModelScope.launch {
            repository.logDonation(donorId, name, bloodGroup, location)
            withContext(Dispatchers.Main) { onResult() }
        }
    }

    fun getLogsByDonor(donorId: Int): LiveData<List<DonationLog>> =
        repository.getLogsByDonor(donorId)

    fun getDonorByPhone(phone: String, onResult: (Donor?) -> Unit) {
        viewModelScope.launch {
            val donor = repository.getDonorByPhone(phone)
            withContext(Dispatchers.Main) { onResult(donor) }
        }
    }
}
