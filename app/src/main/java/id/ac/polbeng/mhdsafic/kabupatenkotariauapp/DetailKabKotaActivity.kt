package id.ac.polbeng.mhdsafic.kabupatenkotariauapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import id.ac.polbeng.mhdsafic.kabupatenkotariauapp.databinding.ActivityDetailKabKotaBinding

class DetailKabKotaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailKabKotaBinding

    companion object {
        const val EXTRA_KAB_KOTA = "extra_kab_kota"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailKabKotaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Menampilkan tombol Back di pojok kiri atas
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Menerima data yang dikirim dari MainActivity
        val dataKabKota = intent.getParcelableExtra<KabKota>(EXTRA_KAB_KOTA) as KabKota

        // Set data ke tampilan
        Glide.with(applicationContext)
            .load(dataKabKota.gambar)
            .into(binding.imgItemPhoto)

        binding.tvNama.text = dataKabKota.kabupaten_kota
        binding.tvPusatPemerintahan.text = dataKabKota.pusat_pemerintahan
        binding.tvBupatiWalikota.text = dataKabKota.bupati_walikota
        binding.tvLuasWilayah.text = dataKabKota.luas_wilayah.toString()
        binding.tvJumlahPenduduk.text = dataKabKota.jumlah_penduduk.toString()
        binding.tvJumlahKecamatan.text = dataKabKota.jumlah_kecamatan.toString()
        binding.tvJumlahKelurahan.text = dataKabKota.jumlah_kelurahan.toString()
        binding.tvJumlahDesa.text = dataKabKota.jumlah_desa.toString()

        // --- UPDATE: LOGIKA TOMBOL PETA ---
        // Saat tombol diklik, buka ViewPetaActivity dan kirim URL Peta
        binding.btnViewPeta.setOnClickListener {
            val showViewPeta = Intent(this@DetailKabKotaActivity, ViewPetaActivity::class.java)
            showViewPeta.putExtra(ViewPetaActivity.EXTRA_URL_PETA, dataKabKota.url_peta_wilayah)
            startActivity(showViewPeta)
        }
    }

    // Agar tombol back di toolbar berfungsi
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}