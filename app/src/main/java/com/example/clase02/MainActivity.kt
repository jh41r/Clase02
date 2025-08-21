package com.example.clase02

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val nombre = findViewById<TextInputEditText>(R.id.txtNombre)
        val correo = findViewById<TextInputEditText>(R.id.txtCorreo)
        val generoMasculino = findViewById<RadioButton>(R.id.rbMasculino)
        val chkTerminos = findViewById<CheckBox>(R.id.chkTerminos)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)

        btnRegistrar.setOnClickListener {
            if (chkTerminos.isChecked) {
            val genero = if (generoMasculino.isChecked) "Masculino" else "femenino"
            Toast.makeText(
                    this,
                    "Registro: ${nombre.text}, ${correo.text}, $genero",
                    Toast.LENGTH_LONG
                ).show()
            } else {
            Toast.makeText(this, "Debe aceptar los terminos y condiciones", Toast.LENGTH_SHORT)
                .show()
            }
        }

    }
}