package com.example.applandingpagenicolas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FormActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        val producto = intent.getStringExtra("producto")
        val txtProducto = findViewById<TextView>(R.id.txtProducto)
        txtProducto.text = producto ?: "Producto no especificado"

        val nombre = findViewById<EditText>(R.id.txtNombre)
        val correo = findViewById<EditText>(R.id.txtCorreo)
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)

        btnEnviar.setOnClickListener {
            if (nombre.text.toString().trim().isEmpty() || correo.text.toString().trim().isEmpty()) {
                Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, ConfirmationActivity::class.java)
                startActivity(intent)
            }
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        // Permite volver a MainActivity con el botón back
    }
}