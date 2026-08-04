package com.vistebien.myapplication

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.*

interface ProductoApi {
    @GET("api/producto")
    fun listarProductos(@Query("filtro") filtro: String? = null): Call<List<Producto>>

    @POST("api/producto/insertar")
    fun insertarProducto(@Body producto: Producto): Call<String>

    @PUT("api/producto/actualizar-json/{id}")
    fun actualizarProducto(@Path("id") id: Int, @Body producto: Producto): Call<String>

    @DELETE("api/producto/eliminar/{id}")
    fun eliminarProducto(@Path("id") id: Int): Call<String>

    // ✅ Nuevo: insertar producto con imagen (Multipart)
    @Multipart
    @POST("api/producto/insertar-con-imagen")
    fun insertarProductoConImagen(
        @Part("nombre") nombre: RequestBody,
        @Part("descripcion") descripcion: RequestBody,
        @Part("precio") precio: RequestBody,
        @Part("stock") stock: RequestBody,
        @Part("categoria") categoria: RequestBody,
        @Part("idUsuario") idUsuario: RequestBody,
        @Part imagen: MultipartBody.Part
    ): Call<String>
}
