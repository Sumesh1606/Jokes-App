package com.example.myapplication.ui

import android.R.attr.onClick
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.adapter.CategoryAdapter
import com.example.myapplication.viewmodel.JokesViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var viewModel: JokesViewModel
    private lateinit var adapter: CategoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerCategories)
        recyclerView.layoutManager = LinearLayoutManager(this)
        viewModel = ViewModelProvider(this)[JokesViewModel::class.java]

        viewModel.categoriesLiveData.observe(this) { categories ->
            recyclerView.adapter = CategoryAdapter(categories){clickedCategory ->
                val intent = Intent(this, JokeActivity::class.java)
                intent.putExtra("category",clickedCategory)
                startActivity(intent)
            }
        }

        viewModel.loadCategories()

    }
}