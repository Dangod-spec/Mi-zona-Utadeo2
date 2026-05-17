package com.example.ptoyecto

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class EventoDetalle : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_evento_detalle)

        // Get event data from intent
        val eventId = intent.getStringExtra("EVENT_ID") ?: ""
        val eventTitle = intent.getStringExtra("EVENT_TITLE") ?: ""

        // Set up UI
        setupUI(eventId, eventTitle)

        // Handle back button
        val backButton: Button = findViewById(R.id.back_button)
        backButton.setOnClickListener {
            finish()
        }

        // Handle window insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupUI(eventId: String, eventTitle: String) {
        // Set event title
        findViewById<TextView>(R.id.event_title).text = eventTitle

        // Set event details based on event ID
        when (eventId) {
            // Eventos destacados
            "featured_event_1" -> setupFeaturedEventMonday()
            "featured_event_2" -> setupFeaturedEventTuesday()
            "featured_event_3" -> setupFeaturedEventWednesday()
            "featured_event_4" -> setupFeaturedEventThursday()
            "featured_event_5" -> setupFeaturedEventFriday()
            "featured_event_6" -> setupFeaturedEventSaturday()

            // Lunes - 12 de Mayo
            "1" -> setupAndroidWorkshop()
            "2" -> setupAIConference()
            "3" -> setupArtExhibition()
            "4" -> setupFootballTournament()
            "5" -> setupExchangeTalk()

            // Martes - 13 de Mayo
            "6" -> setupFinalProjects()
            "7" -> setupClassicalConcert()
            "8" -> setupbardica1()
            "9" -> setupPhotographyWorkshop()
            "10" -> setupChessTournament()

            // Miércoles - 14 de Mayo
            "11" -> setupEntrepreneurshipFair()
            "12" -> setupSustainabilityConference()
            "13" -> setupFirstAidWorkshop()
            "14" -> setupIndependentCinema()
            "15" -> setupSwimmingCompetition()

            // Jueves - 15 de Mayo
            "16" -> setupJobFair()
            "17" -> setupClimateDebate()
            "18" -> setupVolleyballTournament()
            "19" -> setupPhotoExhibition()
            "20" -> setupCreativeWritingWorkshop()

            // Viernes - 16 de Mayo
            "21" -> setupGastronomicFestival()
            "22" -> setupBookPresentation()
            "23" -> setupRoboticsCompetition()
            "24" -> setupMedicineConference()
            "25" -> setupBasketballTournament()

            // Sábado - 17 de Mayo
            "26" -> setupWeekendClosed()

            // Default fallback
            else -> {
                // Default event details
                findViewById<TextView>(R.id.event_description).text =
                    "Información detallada sobre este evento próximamente."
                findViewById<TextView>(R.id.event_date).text = "Fecha: Por determinar"
                findViewById<TextView>(R.id.event_time).text = "Hora: Por determinar"
                findViewById<TextView>(R.id.event_location).text = "Ubicación: Por determinar"
                findViewById<TextView>(R.id.event_organizer).text = "Organiza: Universidad"
                findViewById<TextView>(R.id.event_category_label).text = "General"
            }
        }
    }

    // EVENTOS DESTACADOS

    private fun setupFeaturedEventMonday() {
        // Set banner image
        findViewById<ImageView>(R.id.event_banner).setImageResource(R.drawable.event_banner)

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 12 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 10:00 - 13:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Auditorio Principal"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Facultad de Ciencias"
        findViewById<TextView>(R.id.event_category_label).text = "Académico"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
            La Jornada de Innovación Científica reúne a investigadores, académicos y estudiantes para presentar los últimos avances en ciencia y tecnología dentro de nuestra universidad.
            
            Durante este evento, tendrás la oportunidad de conocer proyectos innovadores, participar en talleres prácticos y establecer contacto con expertos en diversas áreas científicas.
            
            Agenda:
            
            10:00 - 10:30: Inauguración y presentación
            10:30 - 11:30: Conferencia magistral: "Ciencia para el futuro"
            11:30 - 12:00: Pausa para café
            12:00 - 13:00: Presentación de proyectos estudiantiles
            
            La entrada es libre para todos los estudiantes y personal universitario. ¡Te esperamos!
        """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Ponentes:"
        findViewById<TextView>(R.id.speakers_list).text = """
            • Dra. María Rodriguez - Directora de Investigación
            • Dr. Carlos Jiménez - Investigador Principal
            • Ing. Laura Martínez - Coordinadora de Innovación
        """.trimIndent()
    }

    private fun setupFeaturedEventTuesday() {
        // Set banner image
        findViewById<ImageView>(R.id.event_banner).setImageResource(R.drawable.event_banner)

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 13 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 11:00 - 14:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Centro de Conferencias"
        findViewById<TextView>(R.id.event_organizer).text =
            "Organiza: Departamento de Relaciones Internacionales"
        findViewById<TextView>(R.id.event_category_label).text = "Académico"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
            El Foro de Empleabilidad Internacional es una oportunidad única para conectar con empresas y organizaciones globales que buscan talentos universitarios.
            
            Este evento incluye:
            - Stands de empresas internacionales
            - Sesiones de networking
            - Talleres de preparación para entrevistas en inglés
            - Asesoramiento sobre visas de trabajo
            
            Agenda:
            
            11:00 - 11:30: Apertura y bienvenida
            11:30 - 12:30: Panel "Tendencias globales de contratación 2025"
            12:30 - 13:00: Coffee break
            13:00 - 14:00: Sesiones de Speed Networking con representantes de empresas
            
            Se recomienda traer copias impresas de tu CV y vestimenta formal.
        """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Participantes:"
        findViewById<TextView>(R.id.speakers_list).text = """
            • Representantes de Google, Microsoft y Amazon
            • Líderes de startups europeas
            • Embajadas de Canadá, Alemania y Singapur
            • Especialistas en RRHH internacional
        """.trimIndent()
    }

    private fun setupFeaturedEventWednesday() {
        // Set banner image
        findViewById<ImageView>(R.id.event_banner).setImageResource(R.drawable.event_banner)

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 14 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 10:00 - 18:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Plaza Principal"
        findViewById<TextView>(R.id.event_organizer).text =
            "Organiza: Centro de Emprendimiento Estudiantil"
        findViewById<TextView>(R.id.event_category_label).text = "Académico"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
            La Feria de Emprendimiento Estudiantil es el evento anual donde los estudiantes presentan sus proyectos e ideas de negocio a la comunidad universitaria e inversionistas.
            
            En esta edición contaremos con:
            - 50 stands de proyectos estudiantiles
            - Concurso de pitch con premios de hasta $5,000
            - Mentorías express con empresarios exitosos
            - Talleres de validación de modelos de negocio
            
            Agenda:
            
            10:00: Apertura de stands
            12:00: Inauguración oficial y palabras del Rector
            14:00 - 16:00: Competencia de pitch (Auditorio Anexo)
            17:00: Premiación
            18:00: Cierre
            
            Entrada libre para toda la comunidad universitaria y público general.
        """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Jurado de la competencia:"
        findViewById<TextView>(R.id.speakers_list).text = """
            • Ing. Roberto Álvarez - CEO de TechStart
            • Dra. Patricia Mendoza - Inversora Ángel
            • Prof. Daniel Torres - Director del Centro de Emprendimiento
            • Lic. Sofía Ramírez - Fundadora de EcoSolutions
        """.trimIndent()
    }

    private fun setupFeaturedEventThursday() {
        // Set banner image
        findViewById<ImageView>(R.id.event_banner).setImageResource(R.drawable.event_banner)

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 15 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 09:00 - 15:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Facultad de Psicología"
        findViewById<TextView>(R.id.event_organizer).text =
            "Organiza: Departamento de Bienestar Estudiantil"
        findViewById<TextView>(R.id.event_category_label).text = "Académico"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
            La Jornada de Salud Mental es un espacio dedicado al bienestar psicológico de toda la comunidad universitaria. Este año bajo el lema "Mente Sana, Universidad Plena".
            
            Actividades programadas:
            - Talleres de manejo del estrés y ansiedad
            - Consultas gratuitas con psicólogos
            - Charlas sobre equilibrio vida-estudio
            - Espacios de meditación y mindfulness
            - Actividades de expresión artística terapéutica
            
            Agenda:
            
            09:00 - 10:30: Conferencia inaugural "Salud mental en el entorno académico"
            10:30 - 12:30: Talleres simultáneos (requieren inscripción previa)
            12:30 - 13:30: Almuerzo saludable (gratuito para participantes)
            13:30 - 15:00: Panel de discusión y cierre
            
            Se otorgarán certificados de participación.
        """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Especialistas invitados:"
        findViewById<TextView>(R.id.speakers_list).text = """
            • Dra. Carmen Valdivia - Psiquiatra especialista en adultos jóvenes
            • Psic. Javier Méndez - Experto en terapia cognitivo-conductual
            • Mtra. Elena Torres - Instructora de yoga y mindfulness
            • Dr. Alejandro Ruiz - Director del Departamento de Psicología
        """.trimIndent()
    }

    private fun setupFeaturedEventFriday() {
        // Set banner image
        findViewById<ImageView>(R.id.event_banner).setImageResource(R.drawable.event_banner)

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 16 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 16:00 - 22:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Plaza Central"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Facultad de Artes y Cultura"
        findViewById<TextView>(R.id.event_category_label).text = "Cultural"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
            El Festival de Arte y Música es el evento cultural más grande del año académico, donde se celebran todas las expresiones artísticas de nuestra comunidad universitaria.
            
            Este año presentamos:
            - Conciertos de bandas estudiantiles y profesionales
            - Exposiciones de pintura, escultura y fotografía
            - Presentaciones de danza contemporánea y folklórica
            - Instalaciones de arte interactivo
            - Food trucks y bebidas
            
            Programa:
            
            16:00: Apertura e inauguración de exposiciones
            17:00 - 19:00: Presentaciones de danza y teatro
            19:00 - 20:30: Concierto de la Orquesta Universitaria
            20:30 - 22:00: Bandas invitadas y cierre
            
            Entrada gratuita presentando credencial universitaria.
            Entrada general para público externo: $50 pesos.
        """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Artistas destacados:"
        findViewById<TextView>(R.id.speakers_list).text = """
            • Orquesta Sinfónica Universitaria
            • Compañía de Danza Contemporánea "Movimiento"
            • Banda "Los Académicos" - Ganadores del Festival Universitario 2024
            • Colectivo de Artes Visuales "Perspectiva"
        """.trimIndent()
    }

    private fun setupFeaturedEventSaturday() {
        // Set banner image

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 17 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: Todo el día"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Campus Universitario"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Administración Universitaria"
        findViewById<TextView>(R.id.event_category_label).text = "Informativo"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
            La universidad permanecerá cerrada durante el fin de semana.
            
            El campus estará cerrado para actividades académicas regulares, pero algunas instalaciones pueden estar disponibles con autorización previa:
            
            - Biblioteca central (horario reducido: 10:00 - 14:00)
            - Laboratorios de investigación (solo con permiso del director de departamento)
            - Instalaciones deportivas (con reserva previa)
            
            Para solicitar acceso especial o hacer reservas de espacios, por favor contactar con Servicios Generales antes del viernes a las 13:00.
            
            Las actividades regulares se reanudarán el lunes 19 de mayo.
        """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Contactos de emergencia:"
        findViewById<TextView>(R.id.speakers_list).text = """
            • Seguridad Universitaria: ext. 8090
            • Servicios Generales: servicios.generales@universidad.edu
            • Mantenimiento: ext. 8055
        """.trimIndent()
    }

    // LUNES - 12 MAYO

    private fun setupAndroidWorkshop() {
        // Set banner image
        findViewById<ImageView>(R.id.event_banner).setImageResource(R.drawable.android_workshop)

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 12 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 14:00 - 16:00"
        findViewById<TextView>(R.id.event_location).text =
            "Ubicación: Facultad de Ingeniería, Aula 103"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Club de Desarrollo Móvil"
        findViewById<TextView>(R.id.event_category_label).text = "Académico"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
            Aprende a desarrollar aplicaciones Android desde cero con este taller práctico. 
            
            En esta sesión, cubriremos:
            - Configuración del entorno de desarrollo
            - Fundamentos de Kotlin
            - Creación de interfaces de usuario
            - Implementación de funcionalidades básicas
            
            Requisitos:
            - Computadora portátil con Android Studio instalado
            - Conocimientos básicos de programación
            
            Plazas limitadas. Se recomienda inscripción previa en el sitio web del Club de Desarrollo Móvil.
        """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Instructores:"
        findViewById<TextView>(R.id.speakers_list).text = """
            • Ing. Fernando López - Android Developer
            • Ana García - Estudiante de último año y desarrolladora freelance
        """.trimIndent()
    }

    private fun setupAIConference() {
        // Set banner image
        findViewById<ImageView>(R.id.event_banner).setImageResource(R.drawable.ic_conference)

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 12 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 15:30 - 17:30"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Auditorio Principal"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Departamento de Informática"
        findViewById<TextView>(R.id.event_category_label).text = "Conferencia"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
            Conferencia sobre los aspectos éticos y sociales de la Inteligencia Artificial en el mundo actual.
            
            Esta charla abordará temas cruciales como:
            - Sesgos algorítmicos y su impacto social
            - Privacidad y uso de datos personales
            - Transparencia en los sistemas de IA
            - Regulaciones actuales y futuras
            
            Se otorgará certificado de asistencia a los participantes que se registren al inicio del evento.
        """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Ponentes:"
        findViewById<TextView>(R.id.speakers_list).text = """
            • Dra. Elena Ruiz - Especialista en Ética de la IA
            • Prof. Miguel Hernández - Director del Laboratorio de IA
        """.trimIndent()
    }

    private fun setupArtExhibition() {
        // Set banner image

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 12 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 10:00 - 20:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Galería Central"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Facultad de Artes"
        findViewById<TextView>(R.id.event_category_label).text = "Cultural"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
            La Exposición de Arte Universitario presenta las obras de los estudiantes de la Facultad de Artes, con una selección especial de trabajos destacados del semestre.
            
            La exposición incluye:
            - Pinturas y dibujos
            - Esculturas y obras tridimensionales
            - Fotografía artística
            - Diseño gráfico y digital
            - Instalaciones multimedia
            
            Visitas guiadas:
            - 11:00 (Español)
            - 13:00 (Inglés)
            - 17:00 (Español)
            
            Actividad especial: Taller abierto de dibujo a las 15:00 (materiales incluidos).
            
            Entrada libre para todo público.
        """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Artistas destacados:"
        findViewById<TextView>(R.id.speakers_list).text = """
            • Carolina Martínez - Premio Nacional de Arte Joven 2024
            • Luis González - Estudiante destacado de Artes Visuales
            • Colectivo "Vanguardia" - Proyecto multimedia interactivo
            
            Curadora: Prof. Diana Sánchez
        """.trimIndent()
    }

    private fun setupFootballTournament() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 12 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 16:00 - 19:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Campo Deportivo Norte"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Departamento de Deportes"
        findViewById<TextView>(R.id.event_category_label).text = "Deportivo"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
            El Torneo de Fútbol Interfacultades es la competencia deportiva más esperada del semestre, donde los equipos de las diferentes facultades compiten por la copa universitaria.
            
            Programa de partidos:
            - 16:00: Ingeniería vs. Ciencias
            - 16:45: Medicina vs. Derecho
            - 17:30: Administración vs. Humanidades
            - 18:15: Final
            
            Cada partido tendrá una duración de 30 minutos (dos tiempos de 15 min).
            
            Durante el evento habrá:
            - Servicio de hidratación para deportistas
            - Zona de comida y bebidas para espectadores
            - Animación musical entre partidos
            
            Se invita a toda la comunidad universitaria a asistir y apoyar a su facultad.
        """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Equipos participantes:"
        findViewById<TextView>(R.id.speakers_list).text = """
            • Facultad de Ingeniería - Campeones 2024
            • Facultad de Ciencias - Subcampeones 2024
            • Facultad de Medicina
            • Facultad de Derecho
            • Facultad de Administración
            • Facultad de Humanidades
            
            Árbitro principal: Prof. Javier Morales
        """.trimIndent()
    }

    private fun setupExchangeTalk() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 12 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 11:00 - 12:30"
        findViewById<TextView>(R.id.event_location).text =
            "Ubicación: Edificio Internacional, Sala 2"
        findViewById<TextView>(R.id.event_organizer).text =
            "Organiza: Oficina de Relaciones Internacionales"
        findViewById<TextView>(R.id.event_category_label).text = "Académico"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
            Sesión informativa sobre los programas de intercambio académico disponibles para estudiantes de todas las carreras durante el próximo año.
            
            Temas a tratar:
            - Convenios con universidades en Europa, Asia y América
            - Becas y apoyos financieros disponibles
            - Requisitos académicos y de idioma
            - Proceso de solicitud y fechas límite
            - Experiencias de estudiantes anteriores
            
            Programa:
            
            11:00 - 11:30: Presentación de programas y requisitos
            11:30 - 12:00: Panel de estudiantes con experiencia en intercambios
            12:00 - 12:30: Preguntas y respuestas
            
            Al finalizar la charla, los asistentes podrán agendar citas personalizadas con los asesores de movilidad.
        """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Participantes:"
        findViewById<TextView>(R.id.speakers_list).text = """
            • Lic. Marta Jiménez - Coordinadora de Movilidad Internacional
            • Dr. Ricardo Vega - Director de Relaciones Internacionales
            • Estudiantes de intercambio:
              - Pablo Ruiz (España)
              - Sophia Wagner (Alemania)
              - Eduardo Méndez (regresó de Japón)
        """.trimIndent()
    }

    // MARTES - 13 MAYO

    private fun setupFinalProjects() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 13 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 09:00 - 12:00"
        findViewById<TextView>(R.id.event_location).text =
            "Ubicación: Facultad de Ciencias, Aula Magna"
        findViewById<TextView>(R.id.event_organizer).text =
            "Organiza: Departamento de Física y Matemáticas"
        findViewById<TextView>(R.id.event_category_label).text = "Académico"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
            Jornada de presentación de proyectos finales de los estudiantes de último año de licenciatura en Física, Matemáticas y Ciencias de la Computación.
            
            Esta sesión abierta permite a los estudiantes exponer sus investigaciones y desarrollos ante un panel de profesores y compañeros.
            
            Áreas de proyectos:
            - Física de partículas y astrofísica
            - Algoritmos avanzados y complejidad computacional
            - Matemática aplicada y estadística
            - Inteligencia artificial y ciencia de datos
            
            Programa:
            
            09:00 - 09:15: Bienvenida por el Director del Departamento
            09:15 - 10:30: Presentaciones orales (10 min por proyecto)
            10:30 - 10:45: Descanso
            10:45 - 12:00: Sesión de pósters científicos
            
            Abierto a toda la comunidad universitaria interesada en la ciencia.
        """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Proyectos destacados:"
        findViewById<TextView>(R.id.speakers_list).text = """
            • "Simulación de sistemas cuánticos con redes neuronales" - Andrea López
            • "Algoritmos genéticos aplicados a problemas de optimización urbana" - Carlos Mendoza
            • "Análisis estadístico de patrones climáticos en zonas metropolitanas" - Laura Gutiérrez
            • "Desarrollo de un modelo predictivo para el tráfico urbano" - Marco Rodríguez
            
            Coordinador: Dr. Fernando Ramírez
        """.trimIndent()
    }

    private fun setupClassicalConcert() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 13 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 19:00 - 21:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Auditorio de Bellas Artes"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Facultad de Música"
        findViewById<TextView>(R.id.event_category_label).text = "Cultural"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Concierto de música clásica a cargo de la Orquesta Sinfónica Universitaria, presentando un repertorio de obras maestras del romanticismo.
        
        Programa:
        - Obertura "Egmont" de Ludwig van Beethoven
        - Concierto para piano No. 2 de Frédéric Chopin
        - Sinfonía No. 4 "Italiana" de Felix Mendelssohn
        
        La Orquesta Sinfónica Universitaria está compuesta por estudiantes y profesores de la Facultad de Música, bajo la dirección del Maestro Antonio Méndez.
        
        Duración aproximada: 2 horas con intermedio.
        
        Entrada general: $100 pesos
        Estudiantes y personal universitario: $50 pesos (presentando credencial)
        Boletos disponibles en la taquilla del auditorio o en línea.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Artistas:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Mtro. Antonio Méndez - Director
        • Laura Sánchez - Piano solista
        • Orquesta Sinfónica Universitaria (60 integrantes)
    """.trimIndent()
    }

    private fun setupbardica1() {

        findViewById<ImageView>(R.id.event_banner).setImageResource(R.drawable.bardica)
        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 13 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 12:00 - 15:00"
        findViewById<TextView>(R.id.event_location).text =
            "Ubicación: Biblioteca UTADEO, tercer piso, Sala Infantil"
        findViewById<TextView>(R.id.event_organizer).text =
            "Organiza: Sistema de Bibliotecas UTADEO"
        findViewById<TextView>(R.id.event_category_label).text = "Club de Calabozos y Dragones"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
    Inspiración Bárdica
    
    Únete a nuestra sesión especial de Calabozos y Dragones donde exploraremos el arte de la narración y la creación de historias épicas en los juegos de rol.
    
    Este evento está diseñado para jugadores de todos los niveles, desde principiantes hasta veteranos, interesados en mejorar sus habilidades narrativas y expandir su creatividad en el mundo de D&D.
    
    Agenda:
    
    12:00 - 12:30: Introducción al arte bárdico en D&D
    12:30 - 13:30: Taller de creación de historias y personajes
    13:30 - 15:00: Sesión práctica de juego con énfasis en narración
    
    No es necesario traer materiales, contaremos con todo lo necesario para la actividad.
    ¡Te esperamos para una tarde llena de aventuras y creatividad!
""".trimIndent()

        // Set speakers/hosts
        findViewById<TextView>(R.id.speakers_title).text = "Dungeon Masters:"
        findViewById<TextView>(R.id.speakers_list).text = """
    • Maestro Carlos Jiménez - DM experimentado y narrador
    • Lucía Martínez - Especialista en creación de personajes
    • Daniel Torres - Director del Club de D&D UTADEO
""".trimIndent()
    }

    private fun setupPhotographyWorkshop() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 13 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 15:00 - 18:00"
        findViewById<TextView>(R.id.event_location).text =
            "Ubicación: Facultad de Artes, Estudio Fotográfico"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Club de Fotografía"
        findViewById<TextView>(R.id.event_category_label).text = "Taller"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Taller práctico de fotografía de retrato en estudio: técnicas de iluminación y composición.
        
        En este taller aprenderás:
        - Configuración básica de flashes de estudio
        - Esquemas de iluminación para retrato
        - Dirección de modelos
        - Técnicas de posprocesado básico
        
        El taller incluye sesión teórica y práctica con modelos en el estudio profesional de la Facultad de Artes.
        
        Requisitos:
        - Cámara DSLR o mirrorless (se tienen algunas disponibles para préstamo previa solicitud)
        - Conocimientos básicos de fotografía (exposición, apertura, velocidad, ISO)
        
        Plazas limitadas a 15 participantes.
        Inscripción previa en la página del Club de Fotografía.
        Costo: $50 pesos (incluye materiales y refrigerio)
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Instructores:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Roberto Juárez - Fotógrafo profesional y profesor asociado
        • Claudia Martínez - Especialista en retrato e iluminación
        • Modelos: Estudiantes del Taller de Actuación
    """.trimIndent()
    }

    private fun setupChessTournament() {
        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 13 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 16:00 - 20:00"
        findViewById<TextView>(R.id.event_location).text =
            "Ubicación: Biblioteca Central, Sala de Estudios 3"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Club de Ajedrez"
        findViewById<TextView>(R.id.event_category_label).text = "Deportivo"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Torneo de ajedrez rápido abierto a todos los niveles. Participación individual con sistema suizo a 6 rondas.
        
        Detalles del torneo:
        - Ritmo de juego: 15 minutos por jugador + 5 segundos de incremento por movimiento
        - Sistema de competición: Suizo a 6 rondas
        - Desempates: Buchholz, Sonneborn-Berger, resultado particular
        
        Cronograma:
        
        16:00 - 16:15: Registro y confirmación de participantes
        16:15 - 16:30: Sorteo y emparejamientos
        16:30 - 19:30: Desarrollo de las partidas
        19:30 - 20:00: Entrega de premios
        
        Premios:
        - 1er lugar: Trofeo + libro de ajedrez
        - 2do lugar: Medalla + libro de ajedrez
        - 3er lugar: Medalla
        - Premio especial al mejor jugador novato
        
        Inscripción gratuita. Se proporcionará material de juego.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Organización:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Prof. Manuel Rodríguez - Árbitro principal
        • Andrés González - Presidente del Club de Ajedrez
        • Carlos Vega - Maestro FIDE y asesor técnico
    """.trimIndent()
    }

// MIÉRCOLES - 14 MAYO

    private fun setupEntrepreneurshipFair() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 14 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 8:00 - 18:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Hall principal, piso 1 - Moduló 2"
        findViewById<TextView>(R.id.event_organizer).text =
            "Organiza: Facultad de Ciencias Naturales e Ingenierías"
        findViewById<TextView>(R.id.event_category_label).text = "Académico"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
Buen día, comunidad universitaria:

Con gran entusiasmo, les invitamos a la 29ª Feria de Proyectos de Aula, que se llevará a cabo el miércoles 14 de mayo de 2025, de 8:00 a.m. a 6:00 p.m., en el Hall principal del piso 1 – Módulo 2.

Este año, la feria llega renovada: más que una exposición académica, será una experiencia, donde la innovación, la creatividad y el talento de nuestros estudiantes se combinan con espacios de interacción, recreación y esparcimiento.

🎓 ¿Qué encontrarán en esta edición?
Exposición de proyectos destacados de aula
Actividades recreativas como rana, bolirana y bádminton
Concurso de cervezas
Zona de experiencia  para vivir la tecnología en primera persona
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Jurado de la competencia:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Ing. Roberto Álvarez - CEO de TechStart
        • Dra. Patricia Mendoza - Inversora Ángel
        • Prof. Daniel Torres - Director del Centro de Emprendimiento
        • Lic. Sofía Ramírez - Fundadora de EcoSolutions
    """.trimIndent()
    }

    private fun setupSustainabilityConference() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 14 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 11:00 - 14:00"
        findViewById<TextView>(R.id.event_location).text =
            "Ubicación: Centro de Congresos, Sala Verde"
        findViewById<TextView>(R.id.event_organizer).text =
            "Organiza: Facultad de Ciencias Ambientales"
        findViewById<TextView>(R.id.event_category_label).text = "Conferencia"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Conferencia internacional sobre sostenibilidad y cambio climático: "Construyendo un futuro sostenible desde la academia".
        
        Temas principales:
        - Crisis climática: situación actual y perspectivas
        - Economía circular y gestión de residuos
        - Energías renovables y transición energética
        - El papel de las universidades en la acción climática
        
        La conferencia reunirá a expertos internacionales y locales para discutir soluciones concretas y el rol de las instituciones educativas frente a la crisis climática.
        
        Agenda:
        
        11:00 - 11:30: Inauguración y presentación
        11:30 - 12:30: Conferencia magistral: "Educación para la sostenibilidad"
        12:30 - 13:00: Pausa café (con materiales biodegradables)
        13:00 - 14:00: Panel de discusión y preguntas
        
        Al finalizar se presentará la nueva iniciativa "Campus Verde 2030".
        Traducción simultánea disponible (español-inglés).
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Ponentes:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Dr. James Wilson - Universidad de Cambridge, especialista en políticas ambientales
        • Dra. Luisa Fernández - Directora del Instituto de Sostenibilidad
        • Ing. Javier Torres - Experto en energías renovables
        • Mtra. Carla Domínguez - Coordinadora de "Red Universitaria por el Clima"
    """.trimIndent()
    }

    private fun setupFirstAidWorkshop() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 14 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 15:00 - 17:30"
        findViewById<TextView>(R.id.event_location).text =
            "Ubicación: Facultad de Medicina, Aula Práctica 2"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Cruz Roja Universitaria"
        findViewById<TextView>(R.id.event_category_label).text = "Taller"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Taller práctico de primeros auxilios básicos para estudiantes y personal universitario.
        
        Aprenderás técnicas esenciales para situaciones de emergencia:
        - RCP (Reanimación Cardiopulmonar)
        - Maniobra de Heimlich para atragantamientos
        - Control de hemorragias
        - Atención a fracturas y esguinces
        - Manejo de crisis convulsivas
        
        El taller es 80% práctico y utilizará maniquíes y materiales profesionales para simulaciones.
        
        Cada participante recibirá:
        - Manual de primeros auxilios
        - Certificado oficial de la Cruz Roja (válido por 2 años)
        - Kit básico de primeros auxilios
        
        Cupo limitado a 25 personas.
        Costo: $200 pesos (incluye materiales y certificación)
        Inscripción previa en la oficina de Cruz Roja Universitaria.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Instructores:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Dra. Alejandra Gutiérrez - Médico de emergencias
        • Lic. Carlos Fuentes - Paramédico certificado
        • Equipo de voluntarios de Cruz Roja Universitaria
    """.trimIndent()
    }

    private fun setupIndependentCinema() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 14 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 18:00 - 21:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Cineteca Universitaria"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Club de Cine"
        findViewById<TextView>(R.id.event_category_label).text = "Cultural"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Ciclo de cine independiente latinoamericano: proyección especial de cortometrajes premiados en festivales internacionales.
        
        En esta sesión se proyectarán cinco cortometrajes que abordan diversas realidades sociales de América Latina, todos ellos reconocidos en festivales como Sundance, Berlinale y San Sebastián.
        
        Programa:
        
        18:00 - 18:15: Presentación del ciclo
        18:15 - 19:45: Proyección de cortometrajes:
          - "La frontera invisible" (México, 18 min)
          - "Amanecer en los Andes" (Perú, 15 min)
          - "El último pescador" (Colombia, 20 min)
          - "Memoria viva" (Argentina, 22 min)
          - "Ciudad de sombras" (Brasil, 15 min)
        19:45 - 21:00: Coloquio con directores invitados (presencial y virtual)
        
        Subtítulos en español e inglés disponibles.
        Entrada libre presentando credencial universitaria.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Participantes:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Carlos Mendoza - Director de "La frontera invisible"
        • Ana López - Crítica de cine y moderadora
        • Prof. Roberto Sánchez - Coordinador del Club de Cine
        • Directores adicionales (conexión virtual)
    """.trimIndent()
    }

    private fun setupSwimmingCompetition() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 14 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 16:00 - 19:00"
        findViewById<TextView>(R.id.event_location).text =
            "Ubicación: Centro Acuático Universitario"
        findViewById<TextView>(R.id.event_organizer).text =
            "Organiza: Departamento de Deportes Acuáticos"
        findViewById<TextView>(R.id.event_category_label).text = "Deportivo"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Competencia universitaria de natación con participación de los equipos representativos de todas las facultades.
        
        Categorías y pruebas:
        - 50m, 100m y 200m estilo libre
        - 50m y 100m dorso
        - 50m y 100m pecho
        - 50m y 100m mariposa
        - Relevos 4x50m libres mixtos
        - Relevos 4x50m combinados
        
        Programa:
        
        16:00 - 16:30: Calentamiento
        16:30 - 16:45: Ceremonia de apertura
        16:45 - 18:30: Eliminatorias
        18:30 - 19:00: Finales y premiación
        
        Se premiará a los tres primeros lugares de cada prueba y a la facultad con mayor puntuación.
        
        Entrada libre para espectadores. Aforo limitado por orden de llegada.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Equipos participantes:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Facultad de Ingeniería - Campeones 2024
        • Facultad de Ciencias - Subcampeones 2024
        • Facultad de Medicina
        • Facultad de Derecho
        • Facultad de Educación Física (favoritos)
        • Equipo representativo general
        
        Juez principal: Prof. Martín González
    """.trimIndent()
    }

// JUEVES - 15 MAYO

    private fun setupJobFair() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 15 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 10:00 - 16:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Pabellón Universitario"
        findViewById<TextView>(R.id.event_organizer).text =
            "Organiza: Departamento de Vinculación Profesional"
        findViewById<TextView>(R.id.event_category_label).text = "Académico"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Feria de empleo universitaria con la participación de más de 50 empresas de diferentes sectores que ofrecen oportunidades laborales y prácticas profesionales.
        
        Servicios disponibles:
        - Stands informativos de empresas
        - Recepción de CV y entrevistas exprés
        - Talleres de preparación para entrevistas de trabajo
        - Revisión profesional de CV
        - Asesoría para registro en bolsas de trabajo
        - Fotografía profesional gratuita para CV
        
        Sectores participantes:
        - Tecnología e informática
        - Ingeniería y manufactura
        - Servicios financieros y consultoría
        - Salud y farmacéutica
        - Comunicación y marketing
        - Sector público
        
        Se recomienda asistir con varias copias de CV y vestimenta formal o business casual.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Empresas destacadas:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Google
        • Grupo Modelo
        • BBVA
        • Pfizer
        • Nestlé
        • PwC
        • Amazon
        • PEMEX
        
        Coordinadora: Mtra. Gabriela Sandoval
    """.trimIndent()
    }

    private fun setupClimateDebate() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 15 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 13:00 - 15:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Anfiteatro de Humanidades"
        findViewById<TextView>(R.id.event_organizer).text =
            "Organiza: Facultad de Ciencias Políticas"
        findViewById<TextView>(R.id.event_category_label).text = "Académico"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Debate académico: "Políticas climáticas: ¿responsabilidad gubernamental o acción ciudadana?"
        
        Este debate moderado confrontará diferentes perspectivas sobre la responsabilidad principal en la acción climática, analizando el papel de gobiernos, empresas y ciudadanos.
        
        Formato:
        - Exposición inicial de cada ponente (10 minutos)
        - Ronda de preguntas entre panelistas
        - Preguntas del público
        - Conclusiones finales
        
        El objetivo es analizar las diferentes aproximaciones políticas y sociales a la crisis climática actual, evaluando la efectividad de distintas estrategias y la distribución de responsabilidades.
        
        Se emitirá una memoria digital del debate que estará disponible posteriormente en la biblioteca virtual de la universidad.
        
        Entrada libre. Se recomienda registro previo en la web de la facultad.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Participantes:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Dr. Javier Martínez - Especialista en políticas públicas ambientales
        • Dra. Carmen Vega - Representante de la sociedad civil ecologista
        • Lic. Roberto Sanz - Ex-subsecretario de Medio Ambiente
        • Ing. Lucía Ramírez - Directora de Sustentabilidad Corporativa
        
        Moderador: Dr. Fernando López, Decano de la Facultad de Ciencias Políticas
    """.trimIndent()
    }

    private fun setupVolleyballTournament() {
        // Set banner image

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 15 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 15:00 - 19:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Gimnasio Cubierto"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Club de Voleibol"
        findViewById<TextView>(R.id.event_category_label).text = "Deportivo"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Torneo interno de voleibol con la participación de equipos mixtos representando a diferentes carreras y facultades.
        
        Sistema de competición:
        - Fase de grupos: 4 grupos de 3 equipos
        - Cuartos de final, semifinales y final
        - Partidos a 2 sets de 25 puntos (tie break a 15)
        
        Normas específicas:
        - Equipos mixtos con mínimo 2 jugadores de cada género en cancha
        - Máximo 10 jugadores por equipo
        - Rotación obligatoria de todos los jugadores
        
        Horario:
        
        15:00 - 16:30: Fase de grupos
        16:30 - 18:00: Fase eliminatoria
        18:00 - 19:00: Finales y premiación
        
        Premios para equipos finalistas y reconocimientos individuales al mejor atacante, mejor defensa y MVP del torneo.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Equipos participantes:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Engineers Power (Ingeniería) - Campeones defensor
        • Medical Spikers (Medicina)
        • Law Blockers (Derecho)
        • Admin Net (Administración)
        • Science Smash (Ciencias)
        • Arts Attack (Artes)
        • Y más...
        
        Árbitros: Federación Estatal de Voleibol
    """.trimIndent()
    }

    private fun setupPhotoExhibition() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 15 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 12:00 - 20:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Galería de Arte Universitaria"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Taller de Fotografía"
        findViewById<TextView>(R.id.event_category_label).text = "Cultural"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Exposición fotográfica "Miradas Urbanas": un recorrido visual por la transformación de la ciudad a través de la lente de estudiantes y profesores.
        
        La exposición reúne más de 100 fotografías que documentan los cambios urbanísticos, sociales y culturales de nuestra ciudad en los últimos 10 años, capturados por estudiantes y profesores del Taller de Fotografía.
        
        Secciones de la exposición:
        - Arquitectura en transformación
        - Rostros de la ciudad
        - Espacios olvidados
        - Naturaleza urbana
        - Contrastes sociales
        
        Actividades especiales:
        
        12:00: Inauguración oficial
        16:00: Visita guiada con los fotógrafos
        18:00: Charla "Fotografía documental como herramienta social"
        
        La exposición permanecerá abierta hasta el 30 de mayo.
        Entrada libre.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Fotógrafos destacados:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Prof. Alejandro Méndez - Curador de la exposición
        • Marina González - Premio Nacional de Fotografía Joven
        • Carlos Ramírez - Documentalista urbano
        • Colectivo "Enfoque Social" - Proyecto colaborativo de estudiantes
        • Laura Vázquez - Fotógrafa especializada en arquitectura
        • Daniel Ortiz - Fotoperiodista
        
        Comisaria: Dra. Patricia Moreno, Directora del Departamento de Artes Visuales
    """.trimIndent()
    }

    private fun setupCreativeWritingWorkshop() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 15 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 17:00 - 19:30"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Biblioteca Central, Sala de Seminarios"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Facultad de Letras"
        findViewById<TextView>(R.id.event_category_label).text = "Cultural"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Taller de escritura creativa: "Narrativas contemporáneas: técnicas y enfoques"
        
        Un taller práctico para explorar técnicas narrativas modernas y desarrollar la voz propia como escritor/a. Dirigido tanto a principiantes como a personas con experiencia previa en escritura creativa.
        
        Programa:
        - Ejercicios de escritura espontánea
        - Técnicas para desarrollar personajes complejos
        - Construcción de diálogos efectivos
        - Estructura narrativa no lineal
        - Feedback constructivo entre participantes
        
        Los participantes trabajarán en microrrelatos que serán compartidos al final de la sesión. El taller combina teoría, ejemplos de autores contemporáneos y práctica intensiva.
        
        Se proporcionará material de escritura, pero se recomienda traer laptop o libreta personal si se prefiere.
        
        Plazas limitadas a 25 participantes. Inscripción previa en el Departamento de Letras o en la web oficial.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Facilitadores:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Ana María Sánchez - Novelista y docente de escritura creativa
        • Dr. Ricardo Fuentes - Premio Nacional de Literatura 2023
        • Colectivo "Letras Vivas" - Grupo literario universitario
        
        Coordinadora: Profa. Elena Quiroga, Departamento de Literatura Contemporánea
    """.trimIndent()
    }

    // VIERNES - 16 MAYO

    private fun setupGastronomicFestival() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 16 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 11:00 - 17:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Explanada Principal"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Escuela de Gastronomía"
        findViewById<TextView>(R.id.event_category_label).text = "Cultural"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Festival Gastronómico Universitario: "Sabores del Mundo"
        
        Muestra gastronómica internacional con la participación de estudiantes y profesores de la Escuela de Gastronomía, quienes presentarán platillos tradicionales de diferentes países y regiones.
        
        Actividades:
        - Degustación de platillos internacionales (costo simbólico)
        - Demostración de técnicas culinarias
        - Concurso de cocina entre facultades
        - Cata de café y chocolate
        - Charlas sobre alimentación sustentable
        
        Países representados:
        - México (gastronomía regional)
        - Japón
        - Italia
        - Perú
        - India
        - Francia
        - Tailandia
        
        El 20% de lo recaudado será donado al comedor comunitario universitario.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Chefs invitados:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Chef Rodrigo Pacheco - Especialista en cocina tradicional mexicana
        • Chef Isabella Moretti - Restaurante "La Toscana"
        • Chef Hiroshi Tanaka - Maestro de cocina japonesa
        • Sommelier Pablo Estévez - Maridajes internacionales
        
        Director del evento: Chef Manuel Torres, Director de la Escuela de Gastronomía
    """.trimIndent()
    }

    private fun setupBookPresentation() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 16 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 18:00 - 20:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Auditorio de Humanidades"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Editorial Universitaria"
        findViewById<TextView>(R.id.event_category_label).text = "Cultural"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Presentación del libro: "Fronteras Invisibles: Migración y Derechos Humanos en América Latina"
        
        La Editorial Universitaria presenta esta obra colectiva que aborda la compleja realidad migratoria en el continente desde una perspectiva multidisciplinaria, con énfasis en los derechos humanos y las políticas públicas.
        
        Programa:
        - Bienvenida por parte del Rector
        - Presentación de la obra por la coordinadora del volumen
        - Comentarios de especialistas invitados
        - Lectura de fragmentos seleccionados
        - Sesión de preguntas y respuestas
        - Firma de ejemplares
        
        El libro contiene investigaciones realizadas por académicos de nuestra universidad y de instituciones internacionales, presentando casos de estudio, análisis estadísticos y propuestas de políticas migratorias.
        
        Se ofrecerá un vino de honor al finalizar la presentación.
        Habrá ejemplares disponibles para compra con 20% de descuento durante el evento.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Participantes:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Dra. Claudia Hernández - Coordinadora y editora de la obra
        • Dr. Miguel Ángel Rodríguez - Investigador en Derechos Humanos
        • Dra. Sofía Valenzuela - Especialista en política migratoria
        • Mtro. Juan Pablo Escobar - Representante de ONG "Sin Fronteras"
        
        Moderador: Dr. Luis Felipe Torres, Director de la Editorial Universitaria
    """.trimIndent()
    }

    private fun setupRoboticsCompetition() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 16 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 09:00 - 18:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Laboratorio de Robótica"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Facultad de Ingeniería"
        findViewById<TextView>(R.id.event_category_label).text = "Académico"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Competencia Interuniversitaria de Robótica: "Desafío Tecnológico 2025"
        
        Competencia que reúne a los mejores equipos de robótica de universidades estatales y nacionales para enfrentarse en diferentes categorías y retos tecnológicos.
        
        Categorías de competencia:
        - Robots seguidores de línea (9:00 - 11:00)
        - Robots de combate ligero (11:30 - 13:30)
        - Drones autónomos (14:30 - 16:00)
        - Robots de servicio y asistencia (16:30 - 18:00)
        
        Cada equipo tendrá un máximo de 5 integrantes y podrá participar en múltiples categorías. Los robots deben cumplir con las especificaciones técnicas publicadas en el sitio web del evento.
        
        Premios para los tres primeros lugares de cada categoría y reconocimiento especial al diseño más innovador.
        
        Abierto al público. Se transmitirá en vivo por el canal de YouTube de la universidad.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Jurado:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Dr. Ernesto Guzmán - Director del Instituto de Inteligencia Artificial
        • Ing. Mariana Velasco - Especialista en robótica industrial
        • Dr. Andrés Martínez - Investigador en sistemas autónomos
        • Ing. Roberto Calderón - Representante de empresa patrocinadora "Tech Innovations"
        
        Director de la competencia: Dr. Jorge Méndez, Coordinador del Laboratorio de Robótica
    """.trimIndent()
    }

    private fun setupMedicineConference() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 16 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 10:00 - 14:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Auditorio de Medicina"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Facultad de Medicina"
        findViewById<TextView>(R.id.event_category_label).text = "Académico"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Conferencia: "Avances en Inteligencia Artificial aplicada a la Medicina"
        
        Ciclo de conferencias sobre las aplicaciones actuales y futuras de la inteligencia artificial en el campo de la medicina, desde el diagnóstico asistido hasta la cirugía robótica y la medicina personalizada.
        
        Programa:
        
        10:00 - 10:15: Inauguración
        10:15 - 11:00: "IA en diagnóstico por imagen: presente y futuro"
        11:00 - 11:45: "Sistemas de apoyo a la decisión clínica basados en IA"
        11:45 - 12:15: Receso y networking
        12:15 - 13:00: "Ética y regulación de la IA en entornos clínicos"
        13:00 - 14:00: Mesa redonda: "Formando al médico del futuro"
        
        La conferencia está dirigida a estudiantes y profesionales de medicina, ingeniería biomédica, informática y áreas afines. Se emitirán certificados de asistencia válidos para créditos de educación continua.
        
        Inscripción previa requerida en la secretaría de la Facultad de Medicina.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Ponentes:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Dra. Elena Márquez - Jefa de Radiología Hospital Universitario
        • Dr. Francisco Jiménez - Investigador en Bioinformática
        • Dra. Gabriela Rojas - Comité de Ética Médica
        • Dr. Luis Herrera - Director de Innovación Médica
        • Ing. Sandra Torres - Desarrolladora de software médico
        
        Coordinadora: Dra. Carmen Soto, Vicedecana de Investigación
    """.trimIndent()
    }

    private fun setupBasketballTournament() {
        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 16 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: 16:00 - 20:00"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Polideportivo Universitario"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Club de Baloncesto"
        findViewById<TextView>(R.id.event_category_label).text = "Deportivo"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Final del Torneo Interfacultades de Baloncesto
        
        Gran final del torneo semestral de baloncesto que ha enfrentado a equipos de todas las facultades durante los últimos dos meses. Se disputarán los partidos por el tercer puesto y la gran final.
        
        Programa:
        
        16:00 - 17:15: Partido por el tercer puesto (Masculino)
        17:15 - 18:30: Partido por el tercer puesto (Femenino)
        18:30 - 19:15: Exhibición de Slam Dunk y concurso de triples
        19:15 - 20:00: Finales y ceremonia de premiación
        
        Durante el evento habrá música en vivo, zona de hidratación gratuita y stands de productos deportivos universitarios.
        
        Al finalizar se realizará un reconocimiento especial a los graduados del equipo representativo que participaron en la liga nacional universitaria.
        
        Entrada libre con credencial universitaria.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Equipos finalistas:"
        findViewById<TextView>(R.id.speakers_list).text = """
        Categoría masculina:
        • Ingenierías Bulldogs vs. Medicina Healers
        
        Categoría femenina:
        • Economía Warriors vs. Química Stars
        
        Árbitros: Federación Estatal de Baloncesto
        
        Coordinador: Prof. Antonio Ramírez, Entrenador del Equipo Representativo
    """.trimIndent()
    }

    // SÁBADO - 17 MAYO

    private fun setupWeekendClosed() {

        // Set event details
        findViewById<TextView>(R.id.event_date).text = "Fecha: 17 de Mayo, 2025"
        findViewById<TextView>(R.id.event_time).text = "Hora: Todo el día"
        findViewById<TextView>(R.id.event_location).text = "Ubicación: Universidad"
        findViewById<TextView>(R.id.event_organizer).text = "Organiza: Administración Universitaria"
        findViewById<TextView>(R.id.event_category_label).text = "Institucional"

        // Set event description
        findViewById<TextView>(R.id.event_description).text = """
        Campus cerrado por mantenimiento general
        
        El campus universitario permanecerá cerrado durante todo el día para realizar labores de:
        
        - Mantenimiento general de instalaciones
        - Actualización de sistemas informáticos
        - Limpieza profunda de áreas comunes
        - Revisión de sistemas de seguridad
        - Preparación para la semana de exámenes
        
        Servicios disponibles en línea:
        - Biblioteca digital
        - Plataforma educativa
        - Sistema de gestión académica
        
        En caso de emergencia, contactar al número de guardia: 555-123-4567
        
        Las actividades regulares se reanudarán el lunes 19 de mayo.
        
        Nota: El acceso estará restringido incluso para personal académico y administrativo, salvo personal autorizado de mantenimiento y seguridad.
    """.trimIndent()

        // Set speakers
        findViewById<TextView>(R.id.speakers_title).text = "Información de contacto:"
        findViewById<TextView>(R.id.speakers_list).text = """
        • Departamento de Mantenimiento: mant@universidad.edu
        • Soporte Técnico (servicios en línea): soporte@universidad.edu
        • Seguridad Universitaria: seguridad@universidad.edu
        
        Responsable: Ing. Martín López, Director de Servicios Generales
    """.trimIndent()
    }
}




