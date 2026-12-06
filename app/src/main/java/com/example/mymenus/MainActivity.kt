package com.example.mymenus

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.ContextMenu
import android.view.Menu
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.widget.PopupMenu
import androidx.appcompat.widget.Toolbar
import android.view.MenuItem
import android.content.Intent
import android.widget.EditText
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val pantalla = findViewById<View>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(pantalla) { vista, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        toolbar.inflateMenu(R.menu.opciones)
        toolbar.setOnCreateContextMenuListener { menu, _, _ ->
            menuInflater.inflate(R.menu.contextual, menu)

            val editar = menu.findItem(R.id.btn_editar)
            editar.setOnMenuItemClickListener {
                val campo = EditText(this)

                AlertDialog.Builder(this)
                    .setTitle("Escribe un título")
                    .setView(campo)
                    .setPositiveButton("Guardar") { _, _ ->
                        toolbar.title = campo.text.toString()
                    }
                    .show()
                true
            }
        }
        toolbar.setOnClickListener {
            val popup = PopupMenu(this, toolbar)
            popup.inflate(R.menu.popup)

            popup.setOnMenuItemClickListener {
                val compartir = Intent(Intent.ACTION_SEND)
                compartir.type = "text/plain"
                compartir.putExtra(Intent.EXTRA_TEXT, "¡Mira mi app de menús!")
                startActivity(Intent.createChooser(compartir, "Compartir con"))
                true
            }
            popup.setForceShowIcon(true)
            popup.show()
        }
        toolbar.setOnMenuItemClickListener {
            if (it.itemId == R.id.btn_acerca) mostrarMensaje("Acerca de")
            if (it.itemId == R.id.btn_perfil) mostrarMensaje("Perfil")
            if (it.itemId == R.id.btn_salir) mostrarMensaje("Salir")
            if (it.itemId == R.id.btn_notificacion) mostrarMensaje("Notificacion")
            true
        }

    }

    private fun mostrarMensaje(mensaje : String){
        Toast.makeText(this, "Tocaste $mensaje", Toast.LENGTH_SHORT).show()

    }
    }