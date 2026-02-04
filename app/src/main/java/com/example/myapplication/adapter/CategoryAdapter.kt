package com.example.myapplication.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R

class CategoryAdapter(
    private val categories: List<String>,
    private val onClick: (String) -> Unit
    ): RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val categoryItem = itemView.findViewById<TextView>(R.id.txtCategory)
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CategoryAdapter.CategoryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_category,parent,false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: CategoryAdapter.CategoryViewHolder,
        position: Int
    ) {
        val item = categories[position]
        holder.categoryItem.text = item
        holder.itemView.setOnClickListener {
            onClick(item)
        }
    }

    override fun getItemCount() = categories.size
}