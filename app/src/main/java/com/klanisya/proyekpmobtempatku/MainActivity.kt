package com.klanisya.proyekpmobtempatku

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.klanisya.proyekpmobtempatku.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var museumAdapter: MuseumAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.progressBar.visibility = View.GONE
        binding.toolbar.title = "Daftar Museum Yogyakarta"

        setupRecyclerView()
        loadMuseumData()
        setupLihatTiketButton() // 🔥 TAMBAHAN
    }

    private fun setupRecyclerView() {
        museumAdapter = MuseumAdapter { museumYangDiklik ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra(DetailActivity.EXTRA_MUSEUM, museumYangDiklik)
            startActivity(intent)
        }

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = museumAdapter
        }
    }

    // 🔥 HANDLE BUTTON "LIHAT TIKET SAYA"
    private fun setupLihatTiketButton() {
        binding.btnLihatTiket.setOnClickListener {
            val prefs = getSharedPreferences("tiket_pref", MODE_PRIVATE)
            val museum = prefs.getString("museum", null)

            if (museum == null) {
                Toast.makeText(
                    this,
                    "Belum ada tiket yang dipesan",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val intent = Intent(this, TicketResultActivity::class.java)
                intent.putExtra("museum", museum)
                intent.putExtra("nama", prefs.getString("nama", ""))
                intent.putExtra("telp", prefs.getString("telp", ""))
                intent.putExtra("tanggal", prefs.getString("tanggal", ""))
                intent.putExtra("jam", prefs.getString("jam", ""))
                startActivity(intent)
            }
        }
    }

    private fun loadMuseumData() {
        val daftarMuseum = listOf(

            Museum(
                "Museum Sonobudoyo",
                "Museum sejarah dan kebudayaan Jawa dengan koleksi lengkap.",
                R.drawable.sonobudoyo,
                -7.8014,
                110.3648,
                "Jl. Pangurakan No.6, Yogyakarta"
            ),

            Museum(
                "Museum Benteng Vredeburg",
                "Museum perjuangan nasional dengan diorama sejarah.",
                R.drawable.national,
                -7.8004,
                110.3667,
                "Jl. Margo Mulyo No.6, Yogyakarta"
            ),

            Museum(
                "Museum Affandi",
                "Museum seni yang menyimpan karya-karya Affandi.",
                R.drawable.affandi,
                -7.7829,
                110.3964,
                "Jl. Laksda Adisucipto No.167, Yogyakarta"
            ),

            Museum(
                "Museum Batik Yogyakarta",
                "Museum koleksi batik dari berbagai daerah Indonesia.",
                R.drawable.batik,
                -7.7971,
                110.3659,
                "Jl. Dr. Sutomo No.13A, Yogyakarta"
            ),

            Museum(
                "Museum Ullen Sentalu",
                "Museum seni dan budaya Jawa yang sangat Instagramable.",
                R.drawable.ullensentalu,
                -7.7500,
                110.4146,
                "Jl. Boyong KM 25, Sleman"
            ),

            Museum(
                "Museum Gunungapi Merapi",
                "Museum edukasi tentang Gunung Merapi.",
                R.drawable.merapi,
                -7.6169,
                110.4247,
                "Jl. Boyong, Sleman"
            ),

            Museum(
                "De Mata Trick Eye Museum",
                "Museum 3D dengan ilusi optik.",
                R.drawable.demata,
                -7.8185,
                110.3706,
                "XT Square, Jl. Veteran, Yogyakarta"
            ),

            Museum(
                "De Arca Museum",
                "Museum patung lilin tokoh nasional & dunia.",
                R.drawable.dearca,
                -7.8186,
                110.3708,
                "XT Square, Jl. Veteran, Yogyakarta"
            ),

            Museum(
                "Museum Dirgantara Mandala",
                "Museum resmi TNI AU dengan koleksi pesawat.",
                R.drawable.dirgantara,
                -7.7819,
                110.4103,
                "Jl. Laksda Adisucipto, Yogyakarta"
            ),

            Museum(
                "Museum UGM",
                "Museum sejarah dan pendidikan Universitas Gadjah Mada.",
                R.drawable.ugm,
                -7.7707,
                110.3777,
                "Bulaksumur, Yogyakarta"
            ),

            Museum(
                "Museum Arsitektur Kagungan Dalem",
                "Museum arsitektur tradisional Keraton Yogyakarta.",
                R.drawable.kagungandalem,
                -7.8050,
                110.3644,
                "Kompleks Keraton Yogyakarta"
            )
        )

        museumAdapter.setData(daftarMuseum)
    }
}
