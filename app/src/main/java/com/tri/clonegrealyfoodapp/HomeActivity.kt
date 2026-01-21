package com.tri.clonegrealyfoodapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val rvFood = findViewById<RecyclerView>(R.id.rvFood)
        rvFood.layoutManager = LinearLayoutManager(this)

        // DAFTAR 10 MENU DENGAN LINK GAMBAR ASLI
        val listMenu = listOf(
            Food("Matcha Oat Bowl", "Oatmeal sehat bubuk matcha", "https://images.unsplash.com/photo-1515543904379-3d757afe72e4?w=400"),
            Food("Salad Wrap Green", "Tortilla sayuran organik", "https://images.unsplash.com/photo-1540420773420-3366772f4999?w=400"),
            Food("Avocado Toast", "Roti gandum alpukat mentega", "https://images.unsplash.com/photo-1525351484163-7529414344d8?w=400"),
            Food("Smoothie Spinach", "Minuman hijau kaya zat besi", "https://images.unsplash.com/photo-1511690656952-34342bb7c2f2?w=400"),
            Food("Chia Pudding", "Pudding biji chia buah segar", "https://images.unsplash.com/photo-1488477181946-6428a0291777?w=400"),
            Food("Quinoa Salad", "Superfood protein tinggi", "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=400"),
            Food("Grilled Chicken", "Ayam panggang rendah lemak", "https://images.unsplash.com/photo-1532550907401-a500c9a57435?w=400"),
            Food("Berry Nutri Juice", "Jus segar antioksidan", "https://images.unsplash.com/photo-1544052819-28232c3916ee?w=400"),
            Food("Greek Yogurt", "Yogurt granola madu", "https://images.unsplash.com/photo-1488477181946-6428a0291777?w=400"),
            Food("Edamame Steamed", "Camilan kedelai jepang", "https://images.unsplash.com/photo-1584210710306-730049065823?w=400")
        )

        rvFood.adapter = FoodAdapter(listMenu)

        // Tombol menuju Screen 7 (Shipping)
        findViewById<Button>(R.id.btnGoToShipping).setOnClickListener {
            startActivity(Intent(this, ShippingActivity::class.java))
        }
    }
}