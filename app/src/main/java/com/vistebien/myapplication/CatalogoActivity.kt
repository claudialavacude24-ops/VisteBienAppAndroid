package com.vistebien.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ImageButton
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.*

class CatalogoActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ProductoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalogo)

        recyclerView = findViewById(R.id.recyclerCatalogo)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val btnHome = findViewById<ImageButton>(R.id.btnHome)
        btnHome.setOnClickListener {
            val intent = Intent(this, InicioActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val spinner = findViewById<Spinner>(R.id.spinnerCategorias)
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val categoria = parent.getItemAtPosition(position).toString()
                cargarProductosPorCategoria(categoria)
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun cargarProductosPorCategoria(categoria: String) {
        RetrofitClient.instance.listarProductos(categoria).enqueue(object : Callback<List<Producto>> {
            override fun onResponse(call: Call<List<Producto>>, response: Response<List<Producto>>) {
                if (response.isSuccessful) {
                    val productos = response.body() ?: emptyList()
                    adapter = ProductoAdapter(productos)
                    recyclerView.adapter = adapter
                }
            }
            override fun onFailure(call: Call<List<Producto>>, t: Throwable) {
                Toast.makeText(this@CatalogoActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
