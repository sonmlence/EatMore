package com.example.pizza;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.pizza.databinding.ActivitySecondBinding;

import java.util.ArrayList;

public class MainActivity2 extends AppCompatActivity {

    private ActivitySecondBinding binding;
    CategoryAdapter adapter;
    FoodAdapter adapterFoods;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySecondBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);

        setContentView(binding.getRoot());
        ArrayList<Category> categories = new ArrayList<>();
        categories.add(new Category("Burger", R.drawable.ic_burger));
        categories.add(new Category("Pizza", R.drawable.ic_pizza));
        categories.add(new Category("Chicken", R.drawable.ic_chicken));

        adapter = new CategoryAdapter(categories, position -> {
            adapter.moveItemToFirst(position);
            binding.recyclerView.scrollToPosition(0);
        });
        binding.recyclerView.setAdapter(adapter);
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(MainActivity2.this, LinearLayoutManager.HORIZONTAL, false));

        ArrayList<Food> foods = new ArrayList<>();
        foods.add(new Food(R.drawable.ic_burger, "Salad Burger", "12"));
        foods.add(new Food(R.drawable.ic_burger, "Chicken Burger", "19"));
        foods.add(new Food(R.drawable.ic_burger, "Salad Burger", "12"));

        adapterFoods = new FoodAdapter(foods, position -> {
            binding.recyclerView2.scrollToPosition(0);
        });

        binding.recyclerView2.setAdapter(adapterFoods);
        binding.recyclerView2.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

    }
}