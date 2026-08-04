package com.vistebien.myapplication

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream

class AgregarProductoActivity : AppCompatActivity() {
    private lateinit var imgPreview: ImageView
    private lateinit var btnSeleccionarImagen: Button
    private lateinit var spinnerCategoria: Spinner
    private var imagenUri: Uri? = null

    companion object {
        private const val PICK_IMAGE = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar_producto)

        // ✅ Referencias a vistas
        imgPreview = findViewById(R.id.imgPreview)
        btnSeleccionarImagen = findViewById(R.id.btnSeleccionarImagen)
        spinnerCategoria = findViewById(R.id.spinnerCategoria)
        val btnVolverInicio = findViewById<ImageButton>(R.id.btnVolverInicio)

        val btnGuardar = findViewById<Button>(R.id.btnGuardarProducto)
        val edtNombre = findViewById<EditText>(R.id.edtNombreProducto)
        val edtTalla = findViewById<EditText>(R.id.edtTalla)
        val edtPrecio = findViewById<EditText>(R.id.edtPrecio)
        val edtStock = findViewById<EditText>(R.id.edtStock)
        val edtTipo = findViewById<EditText>(R.id.edtTipo)

        // ✅ Volver al inicio
        btnVolverInicio.setOnClickListener {
            val intent = Intent(this, InicioActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        // ✅ Configurar Spinner con categorías
        val adapterSpinner = ArrayAdapter.createFromResource(
            this,
            R.array.categorias,
            android.R.layout.simple_spinner_item
        )
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategoria.adapter = adapterSpinner

        // ✅ Seleccionar imagen desde galería
        btnSeleccionarImagen.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, PICK_IMAGE)
        }

        // ✅ Guardar producto con imagen
        btnGuardar.setOnClickListener {
            val currentUri = imagenUri
            if (currentUri != null) {
                val file = uriToFile(this, currentUri)
                if (file != null) {
                    val mediaTypeImage = "image/*".toMediaTypeOrNull()
                    val mediaTypeText = "text/plain".toMediaTypeOrNull()

                    val requestFile = file.asRequestBody(mediaTypeImage)
                    val imagenPart = MultipartBody.Part.createFormData("imagen", file.name, requestFile)

                    val nombrePart = edtNombre.text.toString().toRequestBody(mediaTypeText)
                    val descripcionTexto = "Talla: ${edtTalla.text}, Tipo: ${edtTipo.text}"
                    val descripcionPart = descripcionTexto.toRequestBody(mediaTypeText)
                    val precioPart = edtPrecio.text.toString().toRequestBody(mediaTypeText)
                    
                    val stockValue = edtStock.text.toString().let { if (it.isEmpty()) "0" else it }
                    val stockPart = stockValue.toRequestBody(mediaTypeText)
                    
                    val categoriaPart = spinnerCategoria.selectedItem.toString().toRequestBody(mediaTypeText)
                    val idUsuarioPart = "1".toRequestBody(mediaTypeText)

                    RetrofitClient.instance.insertarProductoConImagen(
                        nombrePart, descripcionPart, precioPart,
                        stockPart, categoriaPart, idUsuarioPart, imagenPart
                    ).enqueue(object : Callback<String> {
                        override fun onResponse(call: Call<String>, response: Response<String>) {
                            if (response.isSuccessful) {
                                Toast.makeText(this@AgregarProductoActivity, "Producto insertado con imagen", Toast.LENGTH_SHORT).show()
                                finish()
                            } else {
                                Toast.makeText(this@AgregarProductoActivity, "Error en respuesta: ${response.code()}", Toast.LENGTH_SHORT).show()
                            }
                        }

                        override fun onFailure(call: Call<String>, t: Throwable) {
                            Toast.makeText(this@AgregarProductoActivity, "Error de red: ${t.message}", Toast.LENGTH_SHORT).show()
                        }
                    })
                }
            } else {
                Toast.makeText(this, "Selecciona una imagen primero", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun uriToFile(context: Context, uri: Uri): File? {
        val inputStream = context.contentResolver.openInputStream(uri)
        return try {
            val tempFile = File(context.cacheDir, "temp_image_${System.currentTimeMillis()}.jpg")
            val outputStream = FileOutputStream(tempFile)
            
            inputStream?.use { input ->
                outputStream.use { output ->
                    input.copyTo(output)
                }
            }
            tempFile
        } catch (e: Exception) {
            null
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE && resultCode == Activity.RESULT_OK) {
            imagenUri = data?.data
            imgPreview.setImageURI(imagenUri)
        }
    }
}
