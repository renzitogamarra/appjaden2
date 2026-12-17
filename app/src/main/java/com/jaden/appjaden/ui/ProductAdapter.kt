package com.jaden.appjaden.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.jaden.appjaden.R
import com.jaden.appjaden.databinding.ItemProductBinding
import com.jaden.appjaden.network.Product

class ProductAdapter : ListAdapter<Product, ProductAdapter.ViewHolder>(Diff) {

    class ViewHolder(val binding: ItemProductBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val p = getItem(position)
        with(holder.binding) {
            tvTitle.text = p.title
            tvCategory.text = p.category
            tvPrice.text = "$ ${"%.2f".format(p.price)}"
            Glide.with(ivThumbnail)
                .load(p.thumbnail)
                .placeholder(R.drawable.ic_pets)
                .into(ivThumbnail)
        }
    }

    private object Diff : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(a: Product, b: Product) = a.id == b.id
        override fun areContentsTheSame(a: Product, b: Product) = a == b
    }
}
