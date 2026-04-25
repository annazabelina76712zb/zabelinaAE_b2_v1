package com.example.zabelina_b2_v1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class FierdActivivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.fierd_activivity)
    }
    val btn = findViewById<Button>(R.id.btnReg2).setOnClickListener{
        startActivity(Intent(this, MainActivity::class.java))
    }
}