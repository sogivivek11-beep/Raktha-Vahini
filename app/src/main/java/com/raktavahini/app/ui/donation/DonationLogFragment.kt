package com.raktavahini.app.ui.donation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.raktavahini.app.databinding.FragmentDonationLogBinding
import com.raktavahini.app.ui.home.MainViewModel
import com.raktavahini.app.utils.PreferenceManager

class DonationLogFragment : Fragment() {

    private var _binding: FragmentDonationLogBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: MainViewModel
    private lateinit var logAdapter: DonationLogAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDonationLogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(requireActivity())[MainViewModel::class.java]

        logAdapter = DonationLogAdapter()
        binding.rvDonationLogs.apply {
            adapter = logAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        val donorId = PreferenceManager.getDonorId(requireContext())
        viewModel.getLogsByDonor(donorId).observe(viewLifecycleOwner) { logs ->
            logAdapter.submitList(logs)
            if (logs.isEmpty()) {
                binding.tvEmptyLogs.visibility = View.VISIBLE
                binding.rvDonationLogs.visibility = View.GONE
            } else {
                binding.tvEmptyLogs.visibility = View.GONE
                binding.rvDonationLogs.visibility = View.VISIBLE
            }
            binding.tvDonationCount.text = "Total Donations: ${logs.size}"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
