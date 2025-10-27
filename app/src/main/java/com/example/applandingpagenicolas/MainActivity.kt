package com.example.applandingpagenicolas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnProducto1 = findViewById<Button>(R.id.btnProducto1)
        val btnProducto2 = findViewById<Button>(R.id.btnProducto2)
        val btnProducto3 = findViewById<Button>(R.id.btnProducto3)

        btnProducto1.setOnClickListener {
            val intent = Intent(this, FormActivity::class.java)
            intent.putExtra("producto", "Producto 1 - Laptop Lenovo")
            startActivity(intent)
        }

        btnProducto2.setOnClickListener {
            val intent = Intent(this, FormActivity::class.java)
            intent.putExtra("producto", "Producto 2 - Monitor Samsung")
            startActivity(intent)
        }

        btnProducto3.setOnClickListener {
            val intent = Intent(this, FormActivity::class.java)
            intent.putExtra("producto", "Producto 3 - Teclado Mecánico RGB")
            startActivity(intent)
        }
    }
}