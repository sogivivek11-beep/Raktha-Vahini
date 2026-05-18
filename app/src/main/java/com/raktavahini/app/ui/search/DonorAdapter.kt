package com.raktavahini.app.ui.search

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.raktavahini.app.data.model.Donor
import com.raktavahini.app.databinding.ItemDonorBinding
import com.raktavahini.app.utils.DateUtils

class DonorAdapter(private val onCallClick: (Donor) -> Unit) :
    ListAdapter<Donor, DonorAdapter.DonorViewHolder>(DiffCallback()) {

    inner class DonorViewHolder(private val binding: ItemDonorBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(donor: Donor) {
            binding.tvDonorName.text = donor.name
            binding.tvBloodGroup.text = donor.bloodGroup
            binding.tvLocation.text = donor.location
            binding.tvLastDonation.text = "Last donated: ${DateUtils.formatDate(donor.lastDonationDate)}"

            val eligible = donor.isCurrentlyEligible()
            binding.tvEligibility.text = if (eligible) "✅ Eligible" else "⏳ Not eligible yet"

            binding.btnCall.setOnClickListener { onCallClick(donor) }
            binding.btnCall.isEnabled = eligible
            binding.btnCall.alpha = if (eligible) 1f else 0.4f
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DonorViewHolder {
        val binding = ItemDonorBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DonorViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DonorViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Donor>() {
        override fun areItemsTheSame(oldItem: Donor, newItem: Donor) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Donor, newItem: Donor) = oldItem == newItem
    }
}
