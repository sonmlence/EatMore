package com.example.pizza;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pizza.databinding.ItemFoodBinding;

import java.util.List;

public class FoodAdapter extends RecyclerView.Adapter<FoodAdapter.FoodViewHolder> {

    private List<Food> foods;

    private OnItemClickListener listener;

    private int selectedPosition = -1;

    public interface OnItemClickListener {
        void onClick(int position);
    }

    public FoodAdapter(List<Food> foods, OnItemClickListener listener) {
        this.foods = foods;
        this.listener = listener;
    }

    @NonNull
    @Override
    public FoodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFoodBinding binding = ItemFoodBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new FoodViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull FoodViewHolder holder, int position) {
        Food food = foods.get(position);
        holder.bind(food, listener);

        if (position == selectedPosition) {
            holder.binding.layout.setBackgroundResource(R.drawable.bg_category_selector);
        } else {
            holder.binding.layout.setBackgroundResource(R.drawable.bg_category_selector_grray);
        }
    }

    @Override
    public int getItemCount() {
        return foods.size();
    }

    class FoodViewHolder extends RecyclerView.ViewHolder {

        private ItemFoodBinding binding;

        public FoodViewHolder(@NonNull ItemFoodBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Food food, OnItemClickListener listener) {
            binding.imageView.setImageResource(food.getImageRes());
            binding.tvName.setText(food.getName());
            binding.tvPrice.setText(food.getPrice());

            binding.getRoot().setOnClickListener(v -> {
                int pos = getAdapterPosition();
                if (pos != RecyclerView.NO_POSITION) {
                    selectAndMoveToTop(pos);
                    listener.onClick(0);
                }
            });
        }
    }

    public void selectAndMoveToTop(int position) {
        if (position >= 0 && position < foods.size()) {
            if (position != 0) {
                Food item = foods.remove(position);
                foods.add(0, item);
            }
            selectedPosition = 0;
            notifyDataSetChanged();
        }
    }
}
