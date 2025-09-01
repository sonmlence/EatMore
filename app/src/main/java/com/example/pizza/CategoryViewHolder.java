package com.example.pizza;

import androidx.recyclerview.widget.RecyclerView;

import com.example.pizza.databinding.ItemCategoryBinding;

public class CategoryViewHolder extends RecyclerView.ViewHolder  {

    ItemCategoryBinding binding;

    public CategoryViewHolder(ItemCategoryBinding binding, CategoryAdapter.OnItemClickListener onClick) {
        super(binding.getRoot());
        this.binding = binding;
    }
}
