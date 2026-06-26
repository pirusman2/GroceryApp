package com.example.groceryapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 1. AdapterView: RecyclerView

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(
            this, LinearLayoutManager.VERTICAL,
            false
        )

        //2 datasource: List of ItemModel Objects
        var groceryItems: ArrayList<ItemModel> = ArrayList()

        val v1 = ItemModel("Fruits","Fresh Fruits from The Garden",R.drawable.fruit)
        val v2 = ItemModel("Vegetables","Fresh and Delicious",R.drawable.vegitables)
        val v3 = ItemModel("Bakery","Bread Wheat and Beans",R.drawable.bread)
        val v4 = ItemModel("Beverages","Juice, Tea, Coffee, Soda",R.drawable.beverage)
        val v5 = ItemModel("Milk","Milk, Shakes ,Yogurt",R.drawable.milk)
        val v6 = ItemModel("Snacks","PopCorn, Donuts, Drinks",R.drawable.popcorn)

        // now add these items to ArrayList

        groceryItems.add(v1)
        groceryItems.add(v2)
        groceryItems.add(v3)
        groceryItems.add(v4)
        groceryItems.add(v5)
        groceryItems.add(v6)

        // 3 Adapters

        val adapter = MyAdapter(groceryItems)

        recyclerView.adapter = adapter

    }
}