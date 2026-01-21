package com.tri.clonegrealyfoodapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide // Pastikan import ini ada

class FoodAdapter(private val list: List<Food>) : RecyclerView.Adapter<FoodAdapter.ViewHolder>() {
    
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvFoodName)
        val desc: TextView = view.findViewById(R.id.tvFoodDesc)
        val img: ImageView = view.findViewById(R.id.imgFood)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_food, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val food = list[position]
        holder.name.text = food.name
        holder.desc.text = food.desc

        // Memuat gambar dari internet ke ImageView
        Glide.with(holder.itemView.context)
            .load(food.imageUrl)
            .centerCrop()
            .into(holder.img)
    }

    override fun getItemCount() = list.size
}