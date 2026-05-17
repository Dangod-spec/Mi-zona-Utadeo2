package com.example.ptoyecto

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class Servicio(
    val nombre: String,
    val descripcion: String,
    val horario: String,
    val ubicacion: String,
    val colorHex: String
)

class Servicios : AppCompatActivity() {

    private lateinit var adapter: ServiciosAdapter
    private val listaCompleta = listOf(
        Servicio(
            "Biblioteca",
            "Consulta, préstamo y sala de estudio",
            "Lun–Vie 7:00 am – 9:00 pm · Sáb 8:00 am – 5:00 pm",
            "Bloque A, Piso 1",
            "#5E35B1"
        ),
        Servicio(
            "Bienestar Universitario",
            "Apoyo integral al estudiante",
            "Lun–Vie 8:00 am – 5:00 pm",
            "Bloque B, Piso 2",
            "#0F766E"
        ),
        Servicio(
            "Registro Académico",
            "Matrículas, certificados y trámites",
            "Lun–Vie 8:00 am – 4:30 pm",
            "Bloque C, Piso 1",
            "#B45309"
        ),
        Servicio(
            "Servicio Médico",
            "Atención médica y enfermería",
            "Lun–Vie 8:00 am – 5:00 pm",
            "Bloque D, Piso 1",
            "#DC2626"
        ),
        Servicio(
            "Psicología",
            "Orientación y apoyo emocional",
            "Lun–Vie 8:00 am – 5:00 pm",
            "Bloque B, Piso 3",
            "#7C3AED"
        ),
        Servicio(
            "Centro de Idiomas",
            "Cursos y certificaciones en lenguas",
            "Lun–Vie 7:00 am – 8:00 pm",
            "Bloque E, Piso 2",
            "#1D4ED8"
        ),
        Servicio(
            "Deportes",
            "Canchas, gimnasio y actividades",
            "Lun–Vie 7:00 am – 7:00 pm · Sáb 8:00 am – 12:00 pm",
            "Zona Deportiva",
            "#059669"
        ),
        Servicio(
            "Restaurante Universitario",
            "Desayuno, almuerzo y snacks",
            "Lun–Vie 7:00 am – 3:00 pm",
            "Bloque A, Piso 1",
            "#D97706"
        ),
        Servicio(
            "Centro de Cómputo",
            "Acceso a equipos y software especializado",
            "Lun–Vie 7:00 am – 9:00 pm",
            "Bloque F, Piso 3",
            "#0369A1"
        ),
        Servicio(
            "Finanzas y Cartera",
            "Pagos, becas y financiamiento",
            "Lun–Vie 8:00 am – 4:00 pm",
            "Bloque C, Piso 1",
            "#9D174D"
        ),
        Servicio(
            "Admisiones",
            "Información para nuevos estudiantes",
            "Lun–Vie 8:00 am – 5:00 pm",
            "Bloque A, Piso 2",
            "#4338CA"
        ),
        Servicio(
            "Coordinación Académica",
            "Asesoría curricular y académica",
            "Lun–Vie 8:00 am – 5:00 pm",
            "Bloque C, Piso 2",
            "#0F766E"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_servicios)

        // Botón volver
        findViewById<View>(R.id.btn_back).setOnClickListener { finish() }

        // RecyclerView
        adapter = ServiciosAdapter(listaCompleta)
        val rv = findViewById<RecyclerView>(R.id.rv_servicios)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        // Buscador
        findViewById<EditText>(R.id.et_buscar).addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().lowercase()
                val filtrado = listaCompleta.filter {
                    it.nombre.lowercase().contains(query) ||
                            it.descripcion.lowercase().contains(query)
                }
                adapter.actualizar(filtrado)
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }
}

class ServiciosAdapter(
    private var lista: List<Servicio>
) : RecyclerView.Adapter<ServiciosAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val inicial: TextView   = view.findViewById(R.id.tv_inicial)
        val nombre: TextView    = view.findViewById(R.id.tv_nombre)
        val descripcion: TextView = view.findViewById(R.id.tv_descripcion)
        val horario: TextView   = view.findViewById(R.id.tv_horario)
        val ubicacion: TextView = view.findViewById(R.id.tv_ubicacion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_servicio, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val s = lista[position]

        // Círculo con inicial y color
        holder.inicial.text = s.nombre.first().toString()
        val circle = GradientDrawable().apply {
            shape = GradientDrawable.OVAL
            setColor(Color.parseColor(s.colorHex))
        }
        holder.inicial.background = circle

        holder.nombre.text      = s.nombre
        holder.descripcion.text = s.descripcion
        holder.horario.text     = s.horario
        holder.ubicacion.text   = s.ubicacion
    }

    override fun getItemCount() = lista.size

    fun actualizar(nueva: List<Servicio>) {
        lista = nueva
        notifyDataSetChanged()
    }
}