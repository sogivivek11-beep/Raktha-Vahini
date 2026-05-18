package com.raktavahini.app.ui.donor

import android.app.AlertDialog
import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.raktavahini.app.databinding.FragmentDonorProfileBinding
import com.raktavahini.app.ui.home.MainViewModel
import com.raktavahini.app.utils.DateUtils
import com.raktavahini.app.utils.NotificationHelper
import com.raktavahini.app.utils.PreferenceManager
import java.util.Calendar

class DonorProfileFragment : Fragment() {

    private var _binding: FragmentDonorProfileBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: MainViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDonorProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(requireActivity())[MainViewModel::class.java]

        loadProfile()
        setupToggle()
        setupLogDonation()
    }

    private fun loadProfile() {
        val ctx = requireContext()
        binding.tvName.text = PreferenceManager.getDonorName(ctx)
        binding.tvBloodGroup.text = PreferenceManager.getBloodGroup(ctx)
        binding.tvPhone.text = PreferenceManager.getPhone(ctx)
        binding.tvLocation.text = PreferenceManager.getLocation(ctx)

        val donorId = PreferenceManager.getDonorId(ctx)
        viewModel.allDonors.observe(viewLifecycleOwner) { donors ->
            val donor = donors.find { it.id == donorId } ?: return@observe
            binding.tvLastDonation.text = DateUtils.formatDate(donor.lastDonationDate)

            val eligible = donor.isCurrentlyEligible()
            binding.tvEligibilityBadge.text = if (eligible) "✅ Eligible to Donate" else "⏳ Not Eligible Yet"

            if (!eligible) {
                val days = DateUtils.getDaysUntilEligible(donor.lastDonationDate)
                binding.tvNextEligible.text = "Next eligible in $days days"
                binding.tvNextEligible.visibility = View.VISIBLE
            } else {
                binding.tvNextEligible.visibility = View.GONE
            }

            binding.switchAvailability.isChecked = donor.isAvailable
        }

        binding.switchAvailability.isChecked = PreferenceManager.isAvailable(ctx)
    }

    private fun setupToggle() {
        binding.switchAvailability.setOnCheckedChangeListener { _, isChecked ->
            val donorId = PreferenceManager.getDonorId(requireContext())
            viewModel.updateAvailability(donorId, isChecked)
            PreferenceManager.setAvailability(requireContext(), isChecked)
            val msg = if (isChecked) "You are now marked as Ready to Donate 🩸" else "You are now marked as Unavailable"
            Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupLogDonation() {
        binding.btnLogDonation.setOnClickListener {
            showLogDonationDialog()
        }
    }

    private fun showLogDonationDialog() {
        val ctx = requireContext()
        val donorId = PreferenceManager.getDonorId(ctx)
        val name = PreferenceManager.getDonorName(ctx)
        val bloodGroup = PreferenceManager.getBloodGroup(ctx)
        val location = PreferenceManager.getLocation(ctx)

        AlertDialog.Builder(ctx)
            .setTitle("Log Blood Donation")
            .setMessage("Confirm logging a donation for $name ($bloodGroup) at $location?")
            .setPositiveButton("Confirm") { _, _ ->
                viewModel.logDonation(donorId, name, bloodGroup, location) {
                    NotificationHelper.sendThankYouNotification(ctx)
                    Toast.makeText(ctx, "Donation logged! Thank you for saving lives! ❤️", Toast.LENGTH_LONG).show()
                    loadProfile()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
