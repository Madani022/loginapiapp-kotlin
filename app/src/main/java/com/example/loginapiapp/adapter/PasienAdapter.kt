package com.example.loginapiapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.loginapiapp.R
import com.example.loginapiapp.model.Pasien

class PasienAdapter : RecyclerView.Adapter<PasienAdapter.PasienViewHolder>() {

    private val listPasien = mutableListOf<Pasien>()

    fun setData(data: List<Pasien>) {
        listPasien.clear()
        listPasien.addAll(data)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PasienViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pasien, parent, false)
        return PasienViewHolder(view)
    }

    override fun onBindViewHolder(holder: PasienViewHolder, position: Int) {
        holder.bind(listPasien[position])
    }

    override fun getItemCount(): Int = listPasien.size

    class PasienViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvNama: TextView = itemView.findViewById(R.id.tvNama)
        private val tvDetail: TextView = itemView.findViewById(R.id.tvDetail)
        private val tvKontak: TextView = itemView.findViewById(R.id.tvKontak)

        fun bind(pasien: Pasien) {
            tvNama.text = pasien.nama
            tvDetail.text = "${pasien.jenis_kelamin} | Lahir: ${pasien.tanggal_lahir}"
            tvKontak.text = "Telp: ${pasien.no_telepon}\nAlamat: ${pasien.alamat}"
        }
    }
}