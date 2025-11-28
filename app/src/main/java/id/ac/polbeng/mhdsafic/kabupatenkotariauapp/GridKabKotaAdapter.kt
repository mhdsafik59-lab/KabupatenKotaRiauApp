package id.ac.polbeng.mhdsafic.kabupatenkotariauapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import id.ac.polbeng.mhdsafic.kabupatenkotariauapp.databinding.ItemGridKabkotaBinding

class GridKabKotaAdapter(private val listKabKota: ArrayList<KabKota>) :
    RecyclerView.Adapter<GridKabKotaAdapter.GridViewHolder>() {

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

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GridViewHolder {
        val binding = ItemGridKabkotaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return GridViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GridViewHolder, position: Int) {
        Glide.with(holder.itemView.context)
            .load(listKabKota[position].gambar)
            .apply(RequestOptions().override(350, 550))
            .into(holder.binding.imgItemPhoto)

        // 4. Listener Klik
        holder.itemView.setOnClickListener {
            onItemClickCallback.onItemClicked(listKabKota[holder.adapterPosition])
        }
    }

    override fun getItemCount(): Int = listKabKota.size

    inner class GridViewHolder(val binding: ItemGridKabkotaBinding) : RecyclerView.ViewHolder(binding.root)
}