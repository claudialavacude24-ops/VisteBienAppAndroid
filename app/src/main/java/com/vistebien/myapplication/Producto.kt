package com.vistebien.myapplication

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Producto(
    @SerializedName("IdProducto") val idProducto: Int,
    @SerializedName("Nombre") val nombre: String,
    @SerializedName("Descripcion") val descripcion: String,
    @SerializedName("Precio") val precio: Double,
    @SerializedName("Stock") val stock: Int,
    @SerializedName("Imagen") val imagen: String?,
    @SerializedName("Categoria") val categoria: String,
    @SerializedName("IdUsuario") val idUsuario: Int
) : Serializable

data class CartItem(
    val producto: Producto,
    var cantidad: Int
) : Serializable
