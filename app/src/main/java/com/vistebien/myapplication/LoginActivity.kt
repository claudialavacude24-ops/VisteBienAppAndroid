package com.vistebien.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnHome = findViewById<ImageButton>(R.id.btnHome)
        val btnIniciarSesion = findViewById<Button>(R.id.btnIniciarSesion)
        val txtRegistrate = findViewById<TextView>(R.id.txtRegistrate)
        val edtCorreo = findViewById<EditText>(R.id.edtCorreo)
        val edtContrasena = findViewById<EditText>(R.id.edtContrasena)
        val chkRecordar = findViewById<CheckBox>(R.id.chkRecordar)

        // Botón casita: volver a Inicio
        btnHome.setOnClickListener {
            val intent = Intent(this, InicioActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        // Botón Iniciar sesión
        btnIniciarSesion.setOnClickListener {
            val correo = edtCorreo.text.toString()
            val contrasena = edtContrasena.text.toString()

            if (correo.isNotEmpty() && contrasena.isNotEmpty()) {
                startActivity(Intent(this, CatalogoActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Por favor ingresa credenciales", Toast.LENGTH_SHORT).show()
            }
        }

        txtRegistrate.setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
        }
    }
}
