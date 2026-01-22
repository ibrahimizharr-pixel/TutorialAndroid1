package com.example.latihan_1

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        // Inisialisasi TextView dari layout
        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        // Mengambil extras/bundle dari intent
        val bundle = intent.extras

        // Mengambil data spesifik berdasarkan key yang dikirim dari MainActivity
        val nama = bundle?.getString("NAMA")
        val prodi = bundle?.getString("PRODI")
        val jenjang = bundle?.getString("JENJANG")
        val beasiswa = bundle?.getBoolean("BEASISWA")

        // Menampilkan data menggunakan string template
        tvHasil.text = """
            Nama     : $nama
            Prodi    : $prodi
            Jenjang  : $jenjang
            Beasiswa : $beasiswa
        """.trimIndent()
    }
}