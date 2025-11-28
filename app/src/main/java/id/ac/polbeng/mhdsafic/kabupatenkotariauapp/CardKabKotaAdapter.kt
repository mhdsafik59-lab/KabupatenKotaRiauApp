package id.ac.polbeng.mhdsafic.kabupatenkotariauapp

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import id.ac.polbeng.mhdsafic.kabupatenkotariauapp.databinding.ItemCardKabkotaBinding

class CardKabKotaAdapter(private val listKabKota: ArrayList<KabKota>) :
    RecyclerView.Adapter<CardKabKotaAdapter.CardViewHolder>() {

    // 1. Variabel Callback
    private lateinit var onItemClickCallback: OnItemClickCallback

    // 2. Fungsi Setter
    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    // 3. Interface
    interface OnItemClickCallback {
        fun onItemClicked(data: KabKota)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val binding = ItemCardKabkotaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        val kabKota = listKabKota[position]

        Glide.with(holder.itemView.context)
            .load(kabKota.gambar)
            .apply(RequestOptions().override(350, 550))
            .into(holder.binding.imgItemPhoto)

        holder.binding.tvItemName.text = kabKota.kabupaten_kota
        holder.binding.tvItemDetail.text = "Pusat Pemerintahan : \n" + kabKota.pusat_pemerintahan

        holder.binding.btnSetShare.setOnClickListener {
            Toast.makeText(holder.itemView.context, "Share Data " + kabKota.kabupaten_kota, Toast.LENGTH_SHORT).show()
        }

        // 4. Listener Klik (PENTING)
        holder.itemView.setOnClickListener {
            onItemClickCallback.onItemClicked(listKabKota[holder.adapterPosition])
        }
    }

    override fun getItemCount(): Int = listKabKota.size

    inner class CardViewHolder(val binding: ItemCardKabkotaBinding) : RecyclerView.ViewHolder(binding.root)
}