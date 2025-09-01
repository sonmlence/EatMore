package com.example.pizza

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pizza.databinding.ItemFoodBinding

class FoodAdapter(
    private val foods: MutableList<Food>,
    private val listener: OnItemClickListener
) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    private var selectedPosition = -1

    interface OnItemClickListener {
        fun onClick(position: Int)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val binding = ItemFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FoodViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val food = foods[position]
        holder.bind(food, listener)

        if (position == selectedPosition) {
            holder.binding.layout.setBackgroundResource(R.drawable.bg_category_selector)
        } else {
            holder.binding.layout.setBackgroundResource(R.drawable.bg_category_selector_grray)
        }
    }

    override fun getItemCount(): Int = foods.size

    inner class FoodViewHolder(val binding: ItemFoodBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(food: Food, listener: OnItemClickListener) {
            binding.imageView.setImageResource(food.imageRes)
            binding.tvName.text = food.name
            binding.tvPrice.text = food.price

            binding.root.setOnClickListener {
                val pos = adapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    selectAndMoveToTop(pos)
                    listener.onClick(0)
                }
            }
        }

    }

    private fun selectAndMoveToTop(position: Int) {
        if (position in foods.indices) {
            if (position != 0) {
                val item = foods.removeAt(position)
                foods.add(0, item)
            }
            selectedPosition = 0
            notifyDataSetChanged()
        }
    }
}
