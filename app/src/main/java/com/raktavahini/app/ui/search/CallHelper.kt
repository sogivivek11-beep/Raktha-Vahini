package com.raktavahini.app.ui.search

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.net.Uri

object CallHelper {
    fun callDonor(context: Context, phone: String) {
        AlertDialog.Builder(context)
            .setTitle("Connect with Donor")
            .setMessage("You are about to call this donor. Their phone number is kept private and will not be shown publicly.")
            .setPositiveButton("Proceed to Call") { _, _ ->
                val intent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:$phone")
                }
                context.startActivity(intent)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
