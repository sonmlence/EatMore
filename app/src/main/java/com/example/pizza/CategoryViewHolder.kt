package com.example.pizza

import androidx.recyclerview.widget.RecyclerView
import com.example.pizza.databinding.ItemCategoryBinding

class CategoryViewHolder(
    binding: ItemCategoryBinding,
    onClick: CategoryAdapter.OnItemClickListener?
) : RecyclerView.ViewHolder(binding.getRoot()) {
    var binding: ItemCategoryBinding?

    init {
        this.binding = binding
    }
}
