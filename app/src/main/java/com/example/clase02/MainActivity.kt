package com.example.clase02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.google.android.material.button.MaterialButton
import com.google.android.material.checkbox.MaterialCheckBox
import com.google.android.material.radiobutton.MaterialRadioButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ✅ VARIABLES CORREGIDAS:
        val nombre = findViewById<TextInputEditText>(R.id.txtNombre)
        val correo = findViewById<TextInputEditText>(R.id.txtCorreo)
        val contraseña = findViewById<TextInputEditText>(R.id.txtContraseña) // ✅ Agregada
        val generoMasculino = findViewById<MaterialRadioButton>(R.id.rbMasculino)
        val generoFemenino = findViewById<MaterialRadioButton>(R.id.rbFemenino)
        val chkTerminos = findViewById<MaterialCheckBox>(R.id.chkTerminos)
        val btnRegistrar = findViewById<MaterialButton>(R.id.btnRegistrar)

        // ✅ BOTÓN DE PRODUCTOS CORREGIDO:
        val btnIrProductos = findViewById<MaterialButton>(R.id.btnIrProductos)

        // ✅ LISTENER CORREGIDO:
        btnIrProductos.setOnClickListener {
            val intent = Intent(this, ProductosActivity::class.java) // ✅ Syntax corregida
            startActivity(intent)
        }

        btnRegistrar.setOnClickListener {
            if (chkTerminos.isChecked) {
                // ✅ VALIDAR TODOS LOS CAMPOS INCLUYENDO CONTRASEÑA:
                if (nombre.text.isNullOrEmpty() || correo.text.isNullOrEmpty() ||
                    contraseña.text.isNullOrEmpty() || // ✅ Agregar validación de contraseña
                    (!generoMasculino.isChecked && !generoFemenino.isChecked)) {
                    Toast.makeText(
                        this,
                        "Por favor, complete todos los campos",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                val genero = if (generoMasculino.isChecked) "Masculino" else "Femenino"
                Toast.makeText(
                    this,
                    "Registro exitoso: ${nombre.text}, ${correo.text}, $genero",
                    Toast.LENGTH_LONG
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Debe aceptar los términos y condiciones",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}