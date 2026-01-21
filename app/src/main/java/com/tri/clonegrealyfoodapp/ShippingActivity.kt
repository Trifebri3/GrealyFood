package com.tri.clonegrealyfoodapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ShippingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shipping)

        findViewById<Button>(R.id.btnOrder).setOnClickListener {
            // Pindah ke Screen 8 (Success)
            startActivity(Intent(this, SuccessActivity::class.java))
        }
    }
}