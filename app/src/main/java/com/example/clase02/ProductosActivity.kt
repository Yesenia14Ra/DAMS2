package com.example.clase02

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import com.google.android.material.button.MaterialButton
import com.google.android.material.checkbox.MaterialCheckBox
import com.google.android.material.textfield.TextInputEditText

class ProductosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_products)

        // Configurar Spinner con categorías
        val spinnerCategoria = findViewById<Spinner>(R.id.spinnerCategoria)
        val categorias = arrayOf("Electrónicos", "Ropa", "Hogar", "Deportes", "Alimentos")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categorias)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategoria.adapter = adapter

        // Referencias a los views
        val btnVolver = findViewById<MaterialButton>(R.id.btnVolverUsuarios)
        val btnGuardar = findViewById<MaterialButton>(R.id.btnGuardarProducto)
        val txtNombreProducto = findViewById<TextInputEditText>(R.id.txtNombreProducto)
        val txtPrecio = findViewById<TextInputEditText>(R.id.txtPrecio)
        val chkDisponible = findViewById<MaterialCheckBox>(R.id.chkDisponible)

        // Botón Volver - Regresa a la actividad anterior
        btnVolver.setOnClickListener {
            finish() // Cierra esta actividad y vuelve a la anterior
        }

        // Botón Guardar Producto
        btnGuardar.setOnClickListener {
            // Validar campos
            if (txtNombreProducto.text.isNullOrEmpty() || txtPrecio.text.isNullOrEmpty()) {
                Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Obtener datos
            val producto = txtNombreProducto.text.toString()
            val precio = txtPrecio.text.toString()
            val categoria = spinnerCategoria.selectedItem.toString()
            val disponible = if (chkDisponible.isChecked) "Sí" else "No"

            // Mostrar mensaje de éxito
            Toast.makeText(
                this,
                "✅ Producto guardado:\nNombre: $producto\nPrecio: $$precio\nCategoría: $categoria\nDisponible: $disponible",
                Toast.LENGTH_LONG
            ).show()

            // Opcional: Limpiar campos después de guardar
            txtNombreProducto.text?.clear()
            txtPrecio.text?.clear()
            chkDisponible.isChecked = false
            spinnerCategoria.setSelection(0)
        }
    }
}