package com.example.ptoyecto

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.tabs.TabLayout
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class Eventos : AppCompatActivity() {

    // List of events for the RecyclerView
    private val eventsList = mutableListOf<Event>()
    private lateinit var eventsAdapter: EventsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_eventos)

        // Initialize Firebase components
        val auth = FirebaseAuth.getInstance()
        val user = auth.currentUser
        val db = FirebaseFirestore.getInstance()

        // Setup UI components
        setupTopBar()
        setupTabLayout()
        setupDayCards()
        setupFeaturedEvent()
        setupEventsList()

        // Handle window insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // If user is logged in, fetch their data
        user?.let { currentUser ->
            val uid = currentUser.uid
            val docRef = db.collection("usuarios").document(uid)

            docRef.get().addOnSuccessListener { document ->
                if (document != null && document.exists()) {
                    // Process user data if needed
                }
            }
        }
    }

    private fun setupTopBar() {
        // Back button navigation
        val backButton: Button = findViewById(R.id.back_button)
        backButton.setOnClickListener {
            val intent = Intent(this, Menu::class.java)
            startActivity(intent)
            finish()
        }

        // Calendar button (for month view)
        val calendarButton: ImageButton = findViewById(R.id.calendar_button)
        calendarButton.setOnClickListener {
            // Show month calendar view or navigate to calendar screen
            // Implementation would go here
        }
    }

    private fun setupTabLayout() {
        val tabLayout: TabLayout = findViewById(R.id.event_tabs)
        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                // Filter events based on selected category
                filterEventsByCategory(tab.position)
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {
                // Not needed
            }

            override fun onTabReselected(tab: TabLayout.Tab) {
                // Not needed
            }
        })
    }

    private fun setupDayCards() {
        // Day cards for date selection
        val dayCards = listOf(
            findViewById<CardView>(R.id.day_card_1),
            findViewById<CardView>(R.id.day_card_2),
            findViewById<CardView>(R.id.day_card_3),
            findViewById<CardView>(R.id.day_card_4),
            findViewById<CardView>(R.id.day_card_5),
            findViewById<CardView>(R.id.day_card_6)
        )

        // Set click listeners for each day card
        dayCards.forEachIndexed { index, cardView ->
            cardView.setOnClickListener {
                // Update UI to show selected day
                selectDayCard(index, dayCards)
                // Load events for the selected day
                loadEventsForDay(index)
            }
        }
    }

    private fun selectDayCard(selectedIndex: Int, dayCards: List<CardView>) {
        // Update UI to show which day is selected
        dayCards.forEachIndexed { index, cardView ->
            if (index == selectedIndex) {
                // Selected day styling
                cardView.setCardBackgroundColor(resources.getColor(R.color.fondo_oscuro, theme))
                // Change text colors to white in selected card (would need to find child TextViews)
                val cardContent = (cardView.getChildAt(0) as ViewGroup)
                for (i in 0 until cardContent.childCount) {
                    if (cardContent.getChildAt(i) is TextView) {
                        (cardContent.getChildAt(i) as TextView).setTextColor(
                            resources.getColor(
                                android.R.color.white,
                                theme
                            )
                        )
                    }
                }
            } else {
                // Unselected day styling
                cardView.setCardBackgroundColor(resources.getColor(android.R.color.white, theme))
                // Reset text colors in unselected cards
                val cardContent = (cardView.getChildAt(0) as ViewGroup)
                for (i in 0 until cardContent.childCount) {
                    if (cardContent.getChildAt(i) is TextView) {
                        // Middle TextView (date number) has special color
                        if (i == 1) {
                            (cardContent.getChildAt(i) as TextView).setTextColor(
                                resources.getColor(
                                    R.color.fondo_oscuro,
                                    theme
                                )
                            )
                        } else {
                            (cardContent.getChildAt(i) as TextView).setTextColor(
                                resources.getColor(
                                    android.R.color.darker_gray,
                                    theme
                                )
                            )
                        }
                    }
                }
            }
        }
    }

    private fun setupFeaturedEvent() {
        // Inicialmente el día seleccionado será el primero (índice 0)
        updateFeaturedEvent(0)

        val featuredEventCard: CardView = findViewById(R.id.featured_event_card)
        featuredEventCard.setOnClickListener {
            // Obtener el evento destacado actual
            val featuredTitle = findViewById<TextView>(R.id.featured_event_title).text.toString()
            val featuredId = getFeaturedEventId(featuredTitle)

            // Navegar a los detalles del evento
            val intent = Intent(this, EventoDetalle::class.java).apply {
                putExtra("EVENT_ID", featuredId)
                putExtra("EVENT_TITLE", featuredTitle)
            }
            startActivity(intent)
        }
    }

    private fun getFeaturedEventId(title: String): String {
        // Map de títulos a IDs para eventos destacados
        return when (title) {
            "Jornada de Innovación Científica" -> "featured_event_1"
            "Foro de Empleabilidad Internacional" -> "featured_event_2"
            "29ª Feria de Proyectos de Aula" -> "featured_event_3"
            "Jornada de Salud Mental" -> "featured_event_4"
            "Festival de Arte y Música" -> "featured_event_5"
            else -> "featured_event_unknown"
        }
    }

    private fun setupEventsList() {
        // Inicializar RecyclerView
        val recyclerView: RecyclerView = findViewById(R.id.events_recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Inicializar la lista con eventos del primer día (lunes)
        loadEventsForDay(0)

        // Inicializar adaptador con la lista ya cargada
        eventsAdapter = EventsAdapter(eventsList) { event ->
            // Manejar clic en evento
            val intent = Intent(this, EventoDetalle::class.java).apply {
                putExtra("EVENT_ID", event.id)
                putExtra("EVENT_TITLE", event.title)
            }
            startActivity(intent)
        }

        // Establecer adaptador al RecyclerView
        recyclerView.adapter = eventsAdapter
    }

    private fun filterEventsByCategory(categoryPosition: Int) {
        // Obtener nombre de categoría basado en la posición
        val categories = listOf("Todos", "Académicos", "Culturales", "Deportivos", "Conferencias")
        val selectedCategory = categories[categoryPosition]

        // Obtener la lista completa de eventos actualmente mostrados
        // Esta sería la lista del día seleccionado actualmente
        val currentDayEvents = eventsList.toList() // Crear una copia para no modificar la original

        // Crear lista filtrada
        val filteredEvents = if (selectedCategory == "Todos") {
            // Mostrar todos los eventos del día actual
            currentDayEvents
        } else {
            // Filtrar por categoría (forma singular para coincidencia)
            val categoryFilter = when (selectedCategory) {
                "Académicos" -> "Académico"
                "Culturales" -> "Cultural"
                "Deportivos" -> "Deportivo"
                "Conferencias" -> "Conferencia"
                else -> ""
            }

            currentDayEvents.filter { it.category == categoryFilter }
        }

        // Actualizar adaptador con lista filtrada
        eventsAdapter.updateEvents(filteredEvents)
    }

    private fun loadEventsForDay(dayIndex: Int) {
        // Sample dates corresponding to the day cards
        val dates = listOf(
            "12/05/2025", // Monday
            "13/05/2025", // Tuesday
            "14/05/2025", // Wednesday
            "15/05/2025", // Thursday
            "16/05/2025", // Friday
            "17/05/2025"  // Saturday
        )

        // Sample events for each day
        val newEvents = when (dayIndex) {
            0 -> { // Monday (May 12)
                listOf(
                    Event(
                        "1",
                        "Taller de Programación Android",
                        "Facultad de Ingeniería, Aula 103",
                        "12/05/2025",
                        "14:00 - 16:00",
                        "Académico"
                    ),
                    Event(
                        "2",
                        "Conferencia: Inteligencia Artificial Ética",
                        "Auditorio Principal",
                        "12/05/2025",
                        "15:30 - 17:30",
                        "Conferencia"
                    ),
                    Event(
                        "3",
                        "Exposición de Arte Universitario",
                        "Galería Central",
                        "12/05/2025",
                        "10:00 - 20:00",
                        "Cultural"
                    ),
                    Event(
                        "4",
                        "Torneo de Fútbol Interfacultades",
                        "Campo Deportivo Norte",
                        "12/05/2025",
                        "16:00 - 19:00",
                        "Deportivo"
                    ),
                    Event(
                        "5",
                        "Charla: Oportunidades de Intercambio",
                        "Edificio Internacional, Sala 2",
                        "12/05/2025",
                        "11:00 - 12:30",
                        "Académico"
                    )
                )
            }

            1 -> { // Tuesday (May 13)
                listOf(
                    Event(
                        "6",
                        "Presentación de Proyectos Finales",
                        "Facultad de Ciencias, Aula Magna",
                        "13/05/2025",
                        "09:00 - 12:00",
                        "Académico"
                    ),
                    Event(
                        "7",
                        "Concierto de Música Clásica",
                        "Teatro Universitario",
                        "13/05/2025",
                        "18:00 - 20:00",
                        "Cultural"
                    ),
                    Event(
                        "8",
                        "Seminario de Investigación Científica",
                        "Biblioteca, tercer piso",
                        "13/05/2025",
                        "12:00 - 15:00",
                        "Cultural"
                    ),
                    Event(
                        "9",
                        "Taller de Fotografía Digital",
                        "Facultad de Artes, Estudio 2",
                        "13/05/2025",
                        "15:00 - 17:30",
                        "Cultural"
                    ),
                    Event(
                        "10",
                        "Torneo de Ajedrez",
                        "Sala de Juegos, Edificio Central",
                        "13/05/2025",
                        "16:00 - 19:00",
                        "Deportivo"
                    )
                )
            }

            2 -> { // Wednesday (May 14) - Now with activities
                listOf(
                    Event(
                        "11",
                        "29ª Feria de Proyectos de Aula",
                        "Hall principal del piso 1 – Módulo 2",
                        "14/05/2025",
                        "8:00 - 18:00",
                        "Académico"
                    ),
                    Event(
                        "12",
                        "Conferencia: Sostenibilidad y Medio Ambiente",
                        "Auditorio Verde",
                        "14/05/2025",
                        "11:30 - 13:00",
                        "Conferencia"
                    ),
                    Event(
                        "13",
                        "Taller de Primeros Auxilios",
                        "Facultad de Medicina, Laboratorio 4",
                        "14/05/2025",
                        "14:00 - 16:00",
                        "Académico"
                    ),
                    Event(
                        "14",
                        "Proyección de Cine Independiente",
                        "Sala de Proyecciones, Biblioteca",
                        "14/05/2025",
                        "17:00 - 19:30",
                        "Cultural"
                    ),
                    Event(
                        "15",
                        "Competencia de Natación",
                        "Piscina Olímpica Universitaria",
                        "14/05/2025",
                        "15:00 - 18:00",
                        "Deportivo"
                    )
                )
            }

            3 -> { // Thursday (May 15)
                listOf(
                    Event(
                        "16",
                        "Feria de Empleo",
                        "Pabellón Central",
                        "15/05/2025",
                        "10:00 - 18:00",
                        "Académico"
                    ),
                    Event(
                        "17",
                        "Debate: Cambio Climático",
                        "Facultad de Ciencias Ambientales",
                        "15/05/2025",
                        "16:00 - 18:00",
                        "Conferencia"
                    ),
                    Event(
                        "18",
                        "Torneo de Voleibol",
                        "Polideportivo",
                        "15/05/2025",
                        "15:00 - 19:00",
                        "Deportivo"
                    ),
                    Event(
                        "19",
                        "Exposición Fotográfica: 'Naturaleza Viva'",
                        "Pasillo de Artes",
                        "15/05/2025",
                        "09:00 - 20:00",
                        "Cultural"
                    ),
                    Event(
                        "20",
                        "Taller de Escritura Creativa",
                        "Sala de Humanidades",
                        "15/05/2025",
                        "14:30 - 16:30",
                        "Cultural"
                    )
                )
            }

            4 -> { // Friday (May 16)
                listOf(
                    Event(
                        "21",
                        "Festival Gastronómico",
                        "Plaza Central",
                        "16/05/2025",
                        "12:00 - 20:00",
                        "Cultural"
                    ),
                    Event(
                        "22",
                        "Presentación de Libro: 'Universos Paralelos'",
                        "Biblioteca Central",
                        "16/05/2025",
                        "17:00 - 19:00",
                        "Cultural"
                    ),
                    Event(
                        "23",
                        "Competencia de Robótica",
                        "Laboratorio de Ingeniería",
                        "16/05/2025",
                        "09:00 - 14:00",
                        "Académico"
                    ),
                    Event(
                        "24",
                        "Conferencia: Avances en Medicina Preventiva",
                        "Auditorio de Medicina",
                        "16/05/2025",
                        "11:00 - 13:00",
                        "Conferencia"
                    ),
                    Event(
                        "25",
                        "Torneo de Baloncesto Interfacultades",
                        "Cancha Principal",
                        "16/05/2025",
                        "15:00 - 19:00",
                        "Deportivo"
                    )
                )
            }

            5 -> { // Saturday (May 17) - Now with no activities
                listOf(
                    Event(
                        "26",
                        "Fin de Semana - Universidad Cerrada",
                        "Campus Universitario",
                        "17/05/2025",
                        "Todo el día",
                        "Informativo"
                    )
                )
            }

            else -> emptyList()
        }

        // Agregar los nuevos eventos a la lista
        eventsList.addAll(newEvents)

        // Actualizar evento destacado basado en el día
        updateFeaturedEvent(dayIndex)

        // Actualizar adaptador si ya está inicializado
        if (::eventsAdapter.isInitialized) {
            eventsAdapter.updateEvents(eventsList)
        }

        // Actualizar texto del encabezado
        val dayNames = listOf("Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado")
        val eventsLabel: TextView = findViewById(R.id.events_label)
        eventsLabel.text = "Eventos del ${dayNames[dayIndex]}"
    }

    private fun updateFeaturedEvent(dayIndex: Int) {
        // Featured event details
        val featuredTitles = listOf(
            "Jornada de Innovación Científica",
            "Foro de Empleabilidad Internacional",
            "29ª Feria de Proyectos de Aula",
            "Jornada de Salud Mental",
            "Festival de Arte y Música",
            "Sin eventos destacados"
        )

        val featuredLocations = listOf(
            "Auditorio Principal",
            "Centro de Conferencias",
            "Hall principal, piso 1-Módulo 2",
            "Facultad de Psicología",
            "Plaza Central",
            ""
        )

        val featuredTimes = listOf(
            "10:00 - 13:00",
            "11:00 - 14:00",
            "8:00 - 18:00",
            "09:00 - 15:00",
            "16:00 - 22:00",
            ""
        )

        val featuredDates = listOf(
            "12 Mayo, 2025",
            "13 Mayo, 2025",
            "14 Mayo, 2025",
            "15 Mayo, 2025",
            "16 Mayo, 2025",
            "17 Mayo, 2025"
        )

        // Featured event IDs for navigation
        val featuredIds = listOf(
            "featured_event_1",
            "featured_event_2",
            "featured_event_3",
            "featured_event_4",
            "featured_event_5",
            "featured_event_6"
        )

        // Update UI with featured event info
        findViewById<TextView>(R.id.featured_event_title).text = featuredTitles[dayIndex]
        findViewById<TextView>(R.id.featured_event_location).text = featuredLocations[dayIndex]
        findViewById<TextView>(R.id.featured_event_time).text = featuredTimes[dayIndex]
        findViewById<TextView>(R.id.featured_event_date).text = featuredDates[dayIndex]

        // Handle "Sin eventos destacados" case
        if (dayIndex == 5) { // Saturday now has no featured events
            findViewById<CardView>(R.id.featured_event_card).visibility = View.GONE
            findViewById<TextView>(R.id.featured_label).visibility = View.GONE
        } else {
            findViewById<CardView>(R.id.featured_event_card).visibility = View.VISIBLE
            findViewById<TextView>(R.id.featured_label).visibility = View.VISIBLE

            // Update click listener for the featured event card
            val featuredEventCard: CardView = findViewById(R.id.featured_event_card)
            featuredEventCard.setOnClickListener {
                // Navigate to event details screen with the current day's featured event info
                val intent = Intent(this, EventoDetalle::class.java).apply {
                    putExtra("EVENT_ID", featuredIds[dayIndex])
                    putExtra("EVENT_TITLE", featuredTitles[dayIndex])
                }
                startActivity(intent)
            }
        }
    }

    // Data class for Events
    data class Event(
        val id: String,
        val title: String,
        val location: String,
        val date: String,
        val time: String,
        val category: String
    )

    // RecyclerView Adapter for Events
    class EventsAdapter(
        private var events: List<Event>,
        private val onEventClick: (Event) -> Unit
    ) : RecyclerView.Adapter<EventsAdapter.EventViewHolder>() {

        fun updateEvents(newEvents: List<Event>) {
            events = newEvents
            notifyDataSetChanged()
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_event, parent, false)
            return EventViewHolder(view)
        }

        override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
            val event = events[position]
            holder.bind(event)
            holder.itemView.setOnClickListener { onEventClick(event) }
        }

        override fun getItemCount() = events.size

        class EventViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            private val eventTitle: TextView = itemView.findViewById(R.id.event_title)
            private val eventLocation: TextView = itemView.findViewById(R.id.event_location)
            private val eventTime: TextView = itemView.findViewById(R.id.event_time)
            private val eventCategory: TextView = itemView.findViewById(R.id.event_category)

            fun bind(event: Event) {
                eventTitle.text = event.title
                eventLocation.text = event.location
                eventTime.text = event.time
                eventCategory.text = event.category

                // Set category background color based on category
                val categoryBackground = when (event.category) {
                    "Académico" -> R.drawable.academic_category_background
                    "Cultural" -> R.drawable.cultural_category_background
                    "Deportivo" -> R.drawable.sports_category_background
                    "Conferencia" -> R.drawable.conference_category_background
                    else -> R.drawable.default_category_background
                }
                eventCategory.setBackgroundResource(categoryBackground)
            }
        }
    }
}