package com.vistebien.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class InicioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inicio)

        // Referencias a los botones utilizando safe call o asegurando que existan
        findViewById<Button>(R.id.btnCatalogo)?.setOnClickListener {
            startActivity(Intent(this, CatalogoActivity::class.java))
        }

        findViewById<Button>(R.id.btnLogin)?.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        findViewById<Button>(R.id.btnRegistro)?.setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
        }

        findViewById<Button>(R.id.btnAgregarProducto)?.setOnClickListener {
            startActivity(Intent(this, AgregarProductoActivity::class.java))
        }

        findViewById<Button>(R.id.btnCarrito)?.setOnClickListener {
            startActivity(Intent(this, CarritoActivity::class.java))
        }
    }
}
