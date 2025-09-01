package com.example.pizza

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pizza.databinding.ActivitySecondBinding

class MainActivity2 : AppCompatActivity() {
    private var binding: ActivitySecondBinding? = null
    var adapter: CategoryAdapter? = null
    var adapterFoods: FoodAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(getLayoutInflater())
        this.enableEdgeToEdge()

        setContentView(binding!!.getRoot())
        val categories = ArrayList<Category?>()
        categories.add(Category("Burger", R.drawable.ic_burger))
        categories.add(Category("Pizza", R.drawable.ic_pizza))
        categories.add(Category("Chicken", R.drawable.ic_chicken))

        adapter = CategoryAdapter(categories, CategoryAdapter.OnItemClickListener { position: Int ->
            adapter!!.moveItemToFirst(position)
            binding!!.recyclerView.scrollToPosition(0)
        })
        binding!!.recyclerView.setAdapter(adapter)
        binding!!.recyclerView.setLayoutManager(
            LinearLayoutManager(
                this@MainActivity2,
                LinearLayoutManager.HORIZONTAL,
                false
            )
        )

        val foods = ArrayList<Food?>()
        foods.add(Food(R.drawable.ic_burger, "Salad Burger", "12"))
        foods.add(Food(R.drawable.ic_burger, "Chicken Burger", "19"))
        foods.add(Food(R.drawable.ic_burger, "Salad Burger", "12"))

        adapterFoods =
            FoodAdapter(foods, com.example.pizza.FoodAdapter.OnItemClickListener { position: Int ->
                binding!!.recyclerView2.scrollToPosition(0)
            })

        binding!!.recyclerView2.setAdapter(adapterFoods)
        binding!!.recyclerView2.setLayoutManager(
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        )
    }
}