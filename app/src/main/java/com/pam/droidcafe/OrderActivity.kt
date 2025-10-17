package com.pam.droidcafe

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class OrderActivity : AppCompatActivity(), AdapterView.OnItemSelectedListener { // Implement OnItemSelectedListener

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        // 1. Inisialisasi Spinner
        val spinner: Spinner = findViewById(R.id.city_spinner)

        // 2. Buat ArrayAdapter menggunakan string array dan layout spinner default
        ArrayAdapter.createFromResource(
            this,
            R.array.cities_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            // Tentukan layout yang akan digunakan saat daftar pilihan muncul
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            // Terapkan adapter ke spinner
            spinner.adapter = adapter
        }

        // 3. Set listener untuk spinner
        spinner.onItemSelectedListener = this
    }

    // Override methods untuk AdapterView.OnItemSelectedListener
    override fun onItemSelected(parent: AdapterView<*>, view: View?, pos: Int, id: Long) {
        // Mendapatkan item yang dipilih
        val selectedItem = parent.getItemAtPosition(pos).toString()

        // Tampilkan Toast, kecuali jika item yang dipilih adalah item default ("-- Pilih Kota --")
        if (pos != 0) {
            displayToast("Pengiriman ke: $selectedItem")
        }
    }

    override fun onNothingSelected(parent: AdapterView<*>) {
        // Tidak perlu melakukan apa-apa
    }

    fun onRadioButtonClicked(view: View) {
        // Is the button now checked?
        val checked = (view as RadioButton).isChecked
        when (view.getId()) {
            R.id.sameday -> if (checked) // Same day service
                displayToast(getString(R.string.same_day_messenger_service))

            R.id.nextday -> if (checked) // Next day delivery
                displayToast(getString(R.string.next_day_ground_delivery))

            R.id.pickup -> if (checked) // Pick up
                displayToast(getString(R.string.pick_up))

            else -> {}
        }
    }

    private fun displayToast(message: String) {
        Toast.makeText(
            applicationContext, message,
            Toast.LENGTH_SHORT
        ).show()
    }
}