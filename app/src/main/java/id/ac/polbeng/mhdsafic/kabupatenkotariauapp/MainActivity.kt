package id.ac.polbeng.mhdsafic.kabupatenkotariauapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import id.ac.polbeng.mhdsafic.kabupatenkotariauapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var title: String = "Mode List View"
    private var listData: ArrayList<KabKota> = arrayListOf()

    // Variabel untuk menyimpan status saat rotasi layar
    private val STATE_TITLE = "state_string"
    private val STATE_LIST = "state_list"
    private val STATE_MODE = "state_mode"
    private var mode: Int = R.id.action_list

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        listData.addAll(KabKotaData.listDataKabKota)

        // Logika agar tampilan tidak reset saat dirotasi
        if (savedInstanceState == null) {
            setActionBarTitle(title)
            showRecyclerList()
        } else {
            title = savedInstanceState.getString(STATE_TITLE).toString()
            val savedMode = savedInstanceState.getInt(STATE_MODE)
            setActionBarTitle(title)
            setMode(savedMode)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(STATE_TITLE, title)
        outState.putInt(STATE_MODE, mode)
        outState.putParcelableArrayList(STATE_LIST, listData)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        setMode(item.itemId)
        return super.onOptionsItemSelected(item)
    }

    private fun setMode(selectedMode: Int) {
        when (selectedMode) {
            R.id.action_list -> {
                title = "Mode List View"
                showRecyclerList()
            }
            R.id.action_grid -> {
                title = "Mode Grid View"
                showRecyclerGrid()
            }
            R.id.action_cardview -> {
                title = "Mode Card View"
                showRecyclerCardView()
            }
        }
        mode = selectedMode
        setActionBarTitle(title)
    }

    private fun setActionBarTitle(title: String) {
        supportActionBar?.title = title
    }

    // --- FUNGSI TAMPILAN LIST (DENGAN AKSI KLIK) ---
    private fun showRecyclerList() {
        binding.rvKabKota.layoutManager = LinearLayoutManager(this)
        val listKabKotaAdapter = ListKabKotaAdapter(listData)
        binding.rvKabKota.adapter = listKabKotaAdapter

        // Callback ketika item diklik
        listKabKotaAdapter.setOnItemClickCallback(object : ListKabKotaAdapter.OnItemClickCallback {
            override fun onItemClicked(data: KabKota) {
                showSelectedKabKota(data)
            }
        })
    }

    // --- FUNGSI TAMPILAN GRID (DENGAN AKSI KLIK) ---
    private fun showRecyclerGrid() {
        binding.rvKabKota.layoutManager = GridLayoutManager(this, 2)
        val gridKabKotaAdapter = GridKabKotaAdapter(listData)
        binding.rvKabKota.adapter = gridKabKotaAdapter

        // Callback ketika item diklik
        gridKabKotaAdapter.setOnItemClickCallback(object : GridKabKotaAdapter.OnItemClickCallback {
            override fun onItemClicked(data: KabKota) {
                showSelectedKabKota(data)
            }
        })
    }

    // --- FUNGSI TAMPILAN CARDVIEW (DENGAN AKSI KLIK) ---
    private fun showRecyclerCardView() {
        binding.rvKabKota.layoutManager = LinearLayoutManager(this)
        val cardKabKotaAdapter = CardKabKotaAdapter(listData)
        binding.rvKabKota.adapter = cardKabKotaAdapter

        // Callback ketika item diklik
        cardKabKotaAdapter.setOnItemClickCallback(object : CardKabKotaAdapter.OnItemClickCallback {
            override fun onItemClicked(data: KabKota) {
                showSelectedKabKota(data)
            }
        })
    }

    // --- FUNGSI PINDAH HALAMAN (INTENT) ---
    private fun showSelectedKabKota(data: KabKota) {
        // Membuka DetailKabKotaActivity sambil membawa data object
        val moveWithObjectIntent = Intent(this@MainActivity, DetailKabKotaActivity::class.java)
        moveWithObjectIntent.putExtra(DetailKabKotaActivity.EXTRA_KAB_KOTA, data)
        startActivity(moveWithObjectIntent)
    }
}