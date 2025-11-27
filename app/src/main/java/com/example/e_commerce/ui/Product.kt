package com.example.e_commerce.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ArrayAdapter
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.e_commerce.databinding.ActivityProductBinding
import com.example.e_commerce.db.DatabaseHelper

class Product : AppCompatActivity() {

    private lateinit var binding: ActivityProductBinding
    private lateinit var db: DatabaseHelper
    private lateinit var adapter: ArrayAdapter<String>

    private lateinit var originalProducts: MutableList<String>   // full list
    private lateinit var displayProducts: MutableList<String>    // shown list

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = DatabaseHelper(this)

        // Full list from DB
        originalProducts = db.getProducts()

        // Copy list to display list
        displayProducts = originalProducts.toMutableList()

        // Adapter uses display list (modifiable)
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, displayProducts)
        binding.listViewProducts.adapter = adapter

        // Spinner options
        val filterOptions = listOf("Name", "Price")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, filterOptions)
        binding.spinnerFilter.adapter = spinnerAdapter

        // Search listener
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun afterTextChanged(s: Editable?) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                applyFilter()
            }
        })
    }

    private fun applyFilter() {

        val keyword = binding.etSearch.text.toString().lowercase()
        val filterType = binding.spinnerFilter.selectedItem.toString()

        // Reset display list every time
        displayProducts.clear()

        // Filter from **originalProducts each time**
        for (item in originalProducts) {

            when (filterType) {

                "Name" -> {
                    if (item.lowercase().contains(keyword)) {
                        displayProducts.add(item)
                    }
                }

                "Price" -> {
                    val price = item.substringAfter("$").lowercase()?:""
                    val searchPrice = keyword

                    if (searchPrice == "" || price.contains(searchPrice)) {
                        displayProducts.add(item)
                    }
                }
            }
        }

        adapter.notifyDataSetChanged()
    }
}
