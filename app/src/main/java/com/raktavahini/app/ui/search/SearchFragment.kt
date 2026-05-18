package com.raktavahini.app.ui.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.raktavahini.app.databinding.FragmentSearchBinding
import com.raktavahini.app.ui.home.MainViewModel

class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: MainViewModel
    private lateinit var donorAdapter: DonorAdapter

    private val bloodGroups = arrayOf("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(requireActivity())[MainViewModel::class.java]

        setupSpinner()
        setupRecyclerView()
        setupSearch()
    }

    private fun setupSpinner() {
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, bloodGroups)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerBloodGroup.adapter = adapter
    }

    private fun setupRecyclerView() {
        donorAdapter = DonorAdapter { donor ->
            if (!donor.isCurrentlyEligible()) {
                Toast.makeText(requireContext(), "${donor.name} is not yet eligible to donate.", Toast.LENGTH_SHORT).show()
                return@DonorAdapter
            }
            CallHelper.callDonor(requireContext(), donor.phone)
        }
        binding.rvDonors.adapter = donorAdapter
        binding.rvDonors.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(requireContext())
    }

    private fun setupSearch() {
        binding.btnSearch.setOnClickListener {
            val selectedGroup = binding.spinnerBloodGroup.selectedItem.toString()
            searchDonors(selectedGroup)
        }
    }

    private fun searchDonors(bloodGroup: String) {
        viewModel.getDonorsByBloodGroup(bloodGroup).observe(viewLifecycleOwner) { donors ->
            // Filter only currently eligible donors
            val eligible = donors.filter { it.isCurrentlyEligible() && it.isAvailable }
            donorAdapter.submitList(eligible)
            if (eligible.isEmpty()) {
                binding.tvNoResults.visibility = View.VISIBLE
                binding.tvNoResults.text = "No eligible donors found for blood group $bloodGroup"
            } else {
                binding.tvNoResults.visibility = View.GONE
            }
            binding.tvResultCount.text = "${eligible.size} eligible donor(s) found for $bloodGroup"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
