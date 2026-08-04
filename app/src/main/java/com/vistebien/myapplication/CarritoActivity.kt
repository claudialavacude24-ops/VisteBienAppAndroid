package com.vistebien.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CarritoActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: CartAdapter
    private lateinit var txtTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_carrito)

        val btnHome = findViewById<ImageButton>(R.id.btnHome)
        val btnFinalizar = findViewById<Button>(R.id.btnFinalizarCompra)
        txtTotal = findViewById(R.id.txtTotalCarrito)
        recycler = findViewById(R.id.recyclerCarrito)

        // Configurar RecyclerView
        recycler.layoutManager = LinearLayoutManager(this)
        adapter = CartAdapter(CartManager.getItems()) {
            actualizarInterfaz()
        }
        recycler.adapter = adapter

        actualizarInterfaz()

        // Botón casita
        btnHome.setOnClickListener {
            val intent = Intent(this, InicioActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        // Finalizar compra
        btnFinalizar.setOnClickListener {
            if (CartManager.getItems().isNotEmpty()) {
                Toast.makeText(this, "¡Compra realizada con éxito! Total: ${txtTotal.text}", Toast.LENGTH_LONG).show()
                CartManager.clear()
                actualizarInterfaz()
            } else {
                Toast.makeText(this, "El carrito está vacío", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun actualizarInterfaz() {
        adapter.updateData(CartManager.getItems())
        txtTotal.text = String.format("$%.2f", CartManager.getTotal())
    }
}
