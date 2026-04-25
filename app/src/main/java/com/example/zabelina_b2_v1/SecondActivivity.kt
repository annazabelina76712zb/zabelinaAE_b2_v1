package com.example.zabelina_b2_v1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class SecondActivivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.second_activivity)
    }

    val btn = findViewById<Button>(R.id.btnRas).setOnClickListener{
        startActivity(Intent(this, FierdActivivity::class.java))
    }
}