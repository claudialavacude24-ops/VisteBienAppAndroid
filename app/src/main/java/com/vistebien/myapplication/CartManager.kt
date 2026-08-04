package com.vistebien.myapplication

object CartManager {
    private val items = mutableListOf<CartItem>()

    fun agregarProducto(producto: Producto) {
        val existingItem = items.find { it.producto.idProducto == producto.idProducto }
        if (existingItem != null) {
            existingItem.cantidad++
        } else {
            items.add(CartItem(producto, 1))
        }
    }

    fun eliminarProducto(idProducto: Int) {
        items.removeAll { it.producto.idProducto == idProducto }
    }

    fun aumentarCantidad(idProducto: Int) {
        items.find { it.producto.idProducto == idProducto }?.let {
            it.cantidad++
        }
    }

    fun disminuirCantidad(idProducto: Int) {
        items.find { it.producto.idProducto == idProducto }?.let {
            if (it.cantidad > 1) {
                it.cantidad--
            } else {
                eliminarProducto(idProducto)
            }
        }
    }

    fun getItems(): List<CartItem> = items

    fun getTotal(): Double {
        return items.sumOf { it.producto.precio * it.cantidad }
    }

    fun clear() {
        items.clear()
    }
}
