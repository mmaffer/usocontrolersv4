package com.example.usocontrolesv4

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import android.widget.ToggleButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // Declarar variables para los controles
    private lateinit var txtUsuario: EditText
    private lateinit var txtClave: EditText
    private lateinit var btnOk: Button
    private lateinit var tglOnOff: ToggleButton
    private lateinit var lblResultado: TextView
    private lateinit var lblVer: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar controles
        inicializarControles()

        // Configurar eventos
        configurarEventos()
    }

    private fun inicializarControles() {
        txtUsuario = findViewById(R.id.txtusuario)
        txtClave = findViewById(R.id.txtclave)
        btnOk = findViewById(R.id.btnOk)
        tglOnOff = findViewById(R.id.tglOnOff)
        lblResultado = findViewById(R.id.lblResultado)
        lblVer = findViewById(R.id.lblver)
    }

    private fun configurarEventos() {
        // Evento click del botón OK
        btnOk.setOnClickListener {
            validarCredenciales()
        }

        // Evento del ToggleButton
        tglOnOff.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                lblVer.text = "Acceso HABILITADO"
                lblVer.setTextColor(resources.getColor(android.R.color.holo_green_dark))
            } else {
                lblVer.text = "Acceso DESHABILITADO"
                lblVer.setTextColor(resources.getColor(android.R.color.holo_red_dark))
            }
        }
    }

    private fun validarCredenciales() {
        val usuario = txtUsuario.text.toString().trim()
        val clave = txtClave.text.toString().trim()

        if (usuario.isEmpty() || clave.isEmpty()) {
            Toast.makeText(this, "Por favor complete todos los campos", Toast.LENGTH_SHORT).show()
            lblResultado.text = "CAMPOS INCOMPLETOS"
            lblResultado.setBackgroundColor(resources.getColor(android.R.color.holo_red_dark))
            return
        }

        // Validación simple (puedes personalizar estas credenciales)
        if (usuario == "admin" && clave == "123456") {
            lblResultado.text = "ACCESO AUTORIZADO"
            lblResultado.setBackgroundColor(resources.getColor(android.R.color.holo_green_dark))
            tglOnOff.isChecked = true
            Toast.makeText(this, "¡Bienvenido $usuario!", Toast.LENGTH_LONG).show()
        } else {
            lblResultado.text = "ACCESO DENEGADO"
            lblResultado.setBackgroundColor(resources.getColor(android.R.color.holo_red_dark))
            tglOnOff.isChecked = false
            Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show()
        }
    }
}