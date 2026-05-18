package com.raktavahini.app.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.raktavahini.app.R
import com.raktavahini.app.data.model.Donor
import com.raktavahini.app.databinding.ActivityRegisterBinding
import com.raktavahini.app.ui.home.MainActivity
import com.raktavahini.app.ui.home.MainViewModel
import com.raktavahini.app.utils.PreferenceManager

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var viewModel: MainViewModel

    private val bloodGroups = arrayOf("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[MainViewModel::class.java]

        setupBloodGroupSpinner()
        setupClickListeners()
    }

    private fun setupBloodGroupSpinner() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, bloodGroups)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerBloodGroup.adapter = adapter
    }

    private fun setupClickListeners() {
        binding.btnRegister.setOnClickListener {
            registerDonor()
        }
    }

    private fun registerDonor() {
        val name = binding.etName.text.toString().trim()
        val phone = binding.etPhone.text.toString().trim()
        val location = binding.etLocation.text.toString().trim()
        val bloodGroup = binding.spinnerBloodGroup.selectedItem.toString()

        if (name.isEmpty()) {
            binding.etName.error = "Please enter your name"
            return
        }
        if (phone.isEmpty() || phone.length < 10) {
            binding.etPhone.error = "Please enter a valid phone number"
            return
        }
        if (location.isEmpty()) {
            binding.etLocation.error = "Please enter your location"
            return
        }

        val donor = Donor(
            name = name,
            bloodGroup = bloodGroup,
            phone = phone,
            location = location,
            isEligible = true,
            isAvailable = true
        )

        viewModel.insertDonor(donor) { id ->
            PreferenceManager.saveDonorProfile(this, id.toInt(), name, bloodGroup, phone, location)
            Toast.makeText(this, "Welcome, $name! You are now registered as a donor. 🩸", Toast.LENGTH_LONG).show()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
