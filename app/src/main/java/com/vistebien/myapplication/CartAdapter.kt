package com.vistebien.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class CartAdapter(
    private var items: List<CartItem>,
    private val onUpdate: () -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val img: ImageView = itemView.findViewById(R.id.imgCartProducto)
        val txtNombre: TextView = itemView.findViewById(R.id.txtCartNombre)
        val txtDescripcion: TextView = itemView.findViewById(R.id.txtCartDescripcion)
        val txtPrecio: TextView = itemView.findViewById(R.id.txtCartPrecio)
        val txtCantidad: TextView = itemView.findViewById(R.id.txtCartCantidad)
        val btnPlus: ImageButton = itemView.findViewById(R.id.btnPlus)
        val btnMinus: ImageButton = itemView.findViewById(R.id.btnMinus)
        val btnRemove: ImageButton = itemView.findViewById(R.id.btnRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = items[position]
        val producto = item.producto

        holder.txtNombre.text = producto.nombre
        holder.txtDescripcion.text = producto.descripcion
        holder.txtPrecio.text = "$${producto.precio}"
        holder.txtCantidad.text = item.cantidad.toString()

        Glide.with(holder.itemView.context)
            .load("http://10.0.2.2:8080/uploads/${producto.imagen}")
            .placeholder(R.drawable.logo)
            .into(holder.img)

        holder.btnPlus.setOnClickListener {
            CartManager.aumentarCantidad(producto.idProducto)
            onUpdate()
        }

        holder.btnMinus.setOnClickListener {
            CartManager.disminuirCantidad(producto.idProducto)
            onUpdate()
        }

        holder.btnRemove.setOnClickListener {
            CartManager.eliminarProducto(producto.idProducto)
            onUpdate()
        }
    }

    override fun getItemCount() = items.size

    fun updateData(newItems: List<CartItem>) {
        this.items = newItems
        notifyDataSetChanged()
    }
}
