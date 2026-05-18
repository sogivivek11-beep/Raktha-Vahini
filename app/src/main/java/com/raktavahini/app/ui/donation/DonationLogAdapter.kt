package com.raktavahini.app.ui.donation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.raktavahini.app.data.model.DonationLog
import com.raktavahini.app.databinding.ItemDonationLogBinding
import com.raktavahini.app.utils.DateUtils

class DonationLogAdapter : ListAdapter<DonationLog, DonationLogAdapter.LogViewHolder>(DiffCallback()) {

    inner class LogViewHolder(private val binding: ItemDonationLogBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(log: DonationLog) {
            binding.tvLogDate.text = DateUtils.formatDateTime(log.donationDate)
            binding.tvLogBloodGroup.text = log.bloodGroup
            binding.tvLogLocation.text = log.location
            binding.tvLogNumber.text = "#${bindingAdapterPosition + 1}"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LogViewHolder {
        val binding = ItemDonationLogBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return LogViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LogViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<DonationLog>() {
        override fun areItemsTheSame(old: DonationLog, new: DonationLog) = old.id == new.id
        override fun areContentsTheSame(old: DonationLog, new: DonationLog) = old == new
    }
}
