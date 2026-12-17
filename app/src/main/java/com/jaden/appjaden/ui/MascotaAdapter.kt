package com.jaden.appjaden.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.jaden.appjaden.data.Mascota
import com.jaden.appjaden.databinding.ItemMascotaBinding

class MascotaAdapter : ListAdapter<Mascota, MascotaAdapter.ViewHolder>(Diff) {

    class ViewHolder(val binding: ItemMascotaBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMascotaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val m = getItem(position)
        with(holder.binding) {
            tvCodigo.text = "Código: ${m.codigo}"
            tvNombre.text = m.nombre
            tvTipo.text = "Tipo: ${m.tipo}"
            tvEdad.text = "Edad: ${m.edad}"
        }
    }

    private object Diff : DiffUtil.ItemCallback<Mascota>() {
        override fun areItemsTheSame(a: Mascota, b: Mascota) = a.codigo == b.codigo
        override fun areContentsTheSame(a: Mascota, b: Mascota) = a == b
    }
}
