package com.example.ptoyecto

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class Menu : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        auth = FirebaseAuth.getInstance()
        val user = auth.currentUser

        val welcomeTextView: TextView  = findViewById(R.id.textView3)
        val greetingTextView: TextView = findViewById(R.id.textView_sub)
        val loadingIndicator: ProgressBar = findViewById(R.id.loading_nombre)

        // Estado inicial: ocultar nombre, mostrar spinner
        welcomeTextView.visibility = View.INVISIBLE
        loadingIndicator.visibility = View.VISIBLE
        greetingTextView.text = "Bienvenido de nuevo"

        if (user != null) {
            val db = FirebaseFirestore.getInstance()
            db.collection("usuarios").document(user.uid)
                .get()
                .addOnSuccessListener { document ->
                    loadingIndicator.visibility = View.GONE
                    welcomeTextView.visibility = View.VISIBLE
                    val nombre = if (document != null && document.exists())
                        document.getString("nombre") else null
                    welcomeTextView.text = "${nombre ?: "Estudiante"} 👋"
                }
                .addOnFailureListener {
                    loadingIndicator.visibility = View.GONE
                    welcomeTextView.visibility = View.VISIBLE
                    welcomeTextView.text = "Estudiante 👋"
                }
        } else {
            loadingIndicator.visibility = View.GONE
            welcomeTextView.visibility = View.VISIBLE
            welcomeTextView.text = "Estudiante 👋"
        }

        setupMenuButtons()
    }

    private fun setupMenuButtons() {
        findViewById<CardView>(R.id.eventos_button).setOnClickListener {
            startActivity(Intent(this, Eventos::class.java))
        }

        // Servicios ahora abre la pantalla real
        findViewById<CardView>(R.id.servicios_button).setOnClickListener {
            startActivity(Intent(this, Servicios::class.java))
        }

        findViewById<CardView>(R.id.horarios_button).setOnClickListener {
            startActivity(Intent(this, Horario::class.java))
        }

        findViewById<CardView>(R.id.mapa_button).setOnClickListener {
            startActivity(Intent(this, Mapa::class.java))
        }

        findViewById<ImageView>(R.id.cuenta).setOnClickListener {
            startActivity(Intent(this, Perfil::class.java))
        }

        findViewById<CardView>(R.id.logout_button).setOnClickListener {
            showLogoutConfirmationDialog()
        }
    }

    private fun showLogoutConfirmationDialog() {
        AlertDialog.Builder(this)
            .setTitle("Cerrar Sesión")
            .setMessage("¿Estás seguro que deseas cerrar sesión?")
            .setPositiveButton("Sí") { _, _ -> logout() }
            .setNegativeButton("No", null)
            .show()
    }

    private fun logout() {
        auth.signOut()
        Toast.makeText(this, "Sesión cerrada exitosamente", Toast.LENGTH_SHORT).show()
        redirectToLogin()
    }

    private fun redirectToLogin() {
        val intent = Intent(this, Iniciar_sesion::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        finish()
    }
}