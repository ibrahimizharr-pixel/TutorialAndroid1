package com.example.latihan_1

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.latihan_1.ResultActivity
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Data Spinner
        val spinner = findViewById<Spinner>(R.id.spProdi)
        val prodiList = arrayOf("Teknik Informatika", "Teknik Mesin", "Teknik Mekatronika")

        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            prodiList
        )
    }

    fun kirimBundle(view: View) {
        // Ambil data dari EditText dan Spinner
        val nama = findViewById<EditText>(R.id.etNama).text.toString()
        val prodi = findViewById<Spinner>(R.id.spProdi).selectedItem.toString()

        // Ambil data dari RadioGroup (Jenjang)
        val rgJenjang = findViewById<RadioGroup>(R.id.rgJenjang)
        val jenjang = when (rgJenjang.checkedRadioButtonId) {
            R.id.rbD3 -> "D3"
            R.id.rbD4 -> "D4"
            else -> "Tidak dipilih"
        }

        // Ambil data dari CheckBox (Beasiswa)
        val beasiswa = findViewById<CheckBox>(R.id.cbBeasiswa).isChecked

        // Membuat Bundle dan memasukkan data
        val bundle = Bundle().apply {
            putString("NAMA", nama)
            putString("PRODI", prodi)
            putString("JENJANG", jenjang)
            putBoolean("BEASISWA", beasiswa)
        }

        // Berpindah ke ResultActivity dengan membawa Bundle
        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtras(bundle)
        startActivity(intent)
    }
}