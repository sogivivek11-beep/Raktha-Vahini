package com.raktavahini.app.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.raktavahini.app.databinding.FragmentHomeBinding
import com.raktavahini.app.utils.DateUtils
import com.raktavahini.app.utils.PreferenceManager

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: MainViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(requireActivity())[MainViewModel::class.java]

        setupUI()
        observeData()
    }

    private fun setupUI() {
        val name = PreferenceManager.getDonorName(requireContext())
        val bloodGroup = PreferenceManager.getBloodGroup(requireContext())
        val location = PreferenceManager.getLocation(requireContext())

        binding.tvWelcome.text = "Hello, $name 👋"
        binding.tvBloodGroup.text = bloodGroup
        binding.tvLocation.text = location

        val donorId = PreferenceManager.getDonorId(requireContext())
        if (donorId != -1) {
            viewModel.allDonors.observe(viewLifecycleOwner) { donors ->
                val myDonor = donors.find { it.id == donorId }
                myDonor?.let {
                    val lastDonation = DateUtils.formatDate(it.lastDonationDate)
                    binding.tvLastDonation.text = lastDonation
                    val daysUntil = DateUtils.getDaysUntilEligible(it.lastDonationDate)
                    if (daysUntil == 0L) {
                        binding.tvEligibilityStatus.text = "✅ You are eligible to donate!"
                        binding.tvEligibilityStatus.setTextColor(requireContext().getColor(android.R.color.holo_green_dark))
                        binding.cardEligibility.setCardBackgroundColor(requireContext().getColor(android.R.color.holo_green_light))
                    } else {
                        binding.tvEligibilityStatus.text = "⏳ Eligible in $daysUntil days"
                        binding.tvEligibilityStatus.setTextColor(requireContext().getColor(android.R.color.holo_orange_dark))
                        binding.cardEligibility.setCardBackgroundColor(requireContext().getColor(android.R.color.holo_orange_light))
                    }
                }
            }
        }

        viewModel.allDonors.observe(viewLifecycleOwner) {
            binding.tvTotalDonors.text = it.size.toString()
        }

        viewModel.allLogs.observe(viewLifecycleOwner) {
            binding.tvTotalDonations.text = it.size.toString()
        }
    }

    private fun observeData() {
        // Already observed in setupUI
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
