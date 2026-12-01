package com.kendrick.makanannusantara

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.kendrick.makanannusantara.databinding.ItemRowFoodBinding

class ListFoodAdapter(
    private val listFood: List<Food>,
    private val onItemClick: (Food) -> Unit
) : RecyclerView.Adapter<ListFoodAdapter.ListViewHolder>() {

    class ListViewHolder(val binding: ItemRowFoodBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val binding = ItemRowFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ListViewHolder(binding)
    }

    override fun getItemCount(): Int = listFood.size

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val food = listFood[position]
        holder.binding.apply {
            imgItemPhoto.setImageResource(food.photo)
            tvItemName.text = food.name
            tvItemDescription.text = food.shortDescription
        }
        holder.itemView.setOnClickListener { onItemClick(food) }
    }
}
