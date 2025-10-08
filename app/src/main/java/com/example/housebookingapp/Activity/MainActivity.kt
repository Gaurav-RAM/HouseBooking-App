package com.example.housebookingapp.Activity

import android.os.Bundle
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.housebookingapp.Adapter.ItemsAdapter
import com.example.housebookingapp.Model.ItemsDomain
import com.example.housebookingapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
private lateinit var  binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root) // ✅ works now

        initList()

    window.setFlags(
        WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
        WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
        )
    }

    private fun initList() {
        val items = arrayListOf(
            ItemsDomain(
                type = "Apartment",
                title = "Royal Apartment",
                address = "Los Angeles, LA",
                pickPath = "item_1",
                price = 1500,
                bed = 2,
                bath = 3,
                size = 350,
                isGarage = true,
                score = 4.5,
                description = "This 2 bed / 1 bath home boasts an enormous, open-living plan accented by striking architecture and modern interiors."
            ),
            ItemsDomain(
                type = "Villa",
                title = "Sunset Villa",
                address = "Miami Beach, FL",
                pickPath = "item_2",
                price = 3200,
                bed = 4,
                bath = 3,
                size = 600,
                isGarage = true,
                score = 4.8,
                description = "A luxury 4-bed villa featuring ocean views, a private pool, and elegant modern design just steps from the beach."
            ),
            ItemsDomain(
                type = "Condo",
                title = "Downtown Heights",
                address = "New York, NY",
                pickPath = "item_3",
                price = 2200,
                bed = 3,
                bath = 2,
                size = 450,
                isGarage = false,
                score = 4.2,
                description = "Stylish city condo with skyline views, open kitchen, and access to rooftop amenities in the heart of downtown."
            ),
            ItemsDomain(
                type = "House",
                title = "Greenfield Home",
                address = "Austin, TX",
                pickPath = "item_4",
                price = 1800,
                bed = 3,
                bath = 2,
                size = 500,
                isGarage = true,
                score = 4.6,
                description = "Charming family home surrounded by greenery, featuring a spacious backyard and a cozy modern interior."
            ),
            ItemsDomain(
                type = "Studio",
                title = "Urban Nest",
                address = "San Francisco, CA",
                pickPath = "item_5",
                price = 1200,
                bed = 1,
                bath = 1,
                size = 220,
                isGarage = false,
                score = 4.1,
                description = "Compact yet chic studio apartment ideal for singles, with modern amenities and proximity to tech hubs."
            )
        )

        binding.recommendedView.layoutManager=
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL,false)
        binding.recommendedView.adapter= ItemsAdapter(items)
        binding.navigationBar.setItemSelected(id = 0, isSelected = true)

    }
}