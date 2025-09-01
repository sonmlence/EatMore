package com.example.pizza

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pizza.databinding.ItemCategoryBinding

class CategoryAdapter(
    private val mData: MutableList<Category>,
    private val listener: OnItemClickListener?
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    interface OnItemClickListener {
        fun onItemClick(position: Int)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding =
            ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding, listener)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = mData[position]
        holder.binding.textViewItem.text = category.name
        holder.binding.imageView.setImageResource(category.imageRes)

        holder.binding.root.setOnClickListener {
            val pos = holder.adapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                listener?.onItemClick(pos)
                moveItemToFirst(pos)
            }
        }
    }

    override fun getItemCount(): Int = mData.size

    private fun moveItemToFirst(position: Int) {
        if (position in 1 until mData.size) {
            val item = mData.removeAt(position)
            mData.add(0, item)
            notifyItemMoved(position, 0)
            notifyItemChanged(0)
        }
    }

    inner class CategoryViewHolder(
        val binding: ItemCategoryBinding,
        listener: OnItemClickListener?
    ) : RecyclerView.ViewHolder(binding.root)
}
