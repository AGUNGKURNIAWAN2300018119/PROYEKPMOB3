package com.PROYEK.proyekpmob

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.PROYEK.proyekpmob.databinding.ItemRowBengkelBinding

class LayananAdapter(
    private val list: ArrayList<LayananBengkel>,
    private val onClick: (LayananBengkel) -> Unit
) : RecyclerView.Adapter<LayananAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemRowBengkelBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRowBengkelBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = list[position]
        with(holder.binding) {
            // Pastikan ID ini sama persis dengan di XML (CamelCase)
            imgItemPhoto.setImageResource(data.photo)
            tvItemName.text = data.nama
            tvItemPrice.text = data.harga
            tvItemDesc.text = data.deskripsi // SEKARANG INI TIDAK AKAN MERAH LAGI

            root.setOnClickListener {
                onClick(data)
            }
        }
    }

    override fun getItemCount(): Int = list.size
}