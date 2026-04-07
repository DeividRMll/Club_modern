package com.club.club_modern

data class ContentItem(
    val title: String,
    val description: String,
    val price: String,
    val imagePlaceholderColor: String = "#80CBC4" // Just a default tint
)

object DataProvider {
    val categories = listOf("Apartasuite", "Galería", "Oferta", "Servicios", "PQRS")

    fun getItemsForCategory(category: String): List<ContentItem> {
        return when (category) {
            "Apartasuite" -> listOf(
                ContentItem("Apartasuite Animalistas", "Disfruta con tu mascota en un entorno ideal.", "$150,000 COP", "#a8e6cf"),
                ContentItem("Apartasuite Romming", "Ambiente acogedor para descansar plácidamente.", "$120,000 COP", "#dcedc1"),
                ContentItem("Apartasuite Artístico", "Espacio rodeado de obras inspiradoras.", "$180,000 COP", "#ffd3b6")
            )
            "Galería" -> listOf(
                ContentItem("Zonas Verdes", "Camina por nuestros senderos naturales.", "Gratis", "#ffaaa5"),
                ContentItem("Zonas de Recreación", "Para todas las edades.", "Incluido", "#90caf9"),
                ContentItem("Zonas de Piscinas", "Piscinas de olas y relajación.", "Incluido", "#81d4fa"),
                ContentItem("Zonas de Juego", "Billares, bolos y tenis de mesa.", "Variable", "#ce93d8"),
                ContentItem("Zona Bar", "Cocteles y bebidas.", "Múltiple", "#ef9a9a")
            )
            "Oferta" -> listOf(
                ContentItem("3x1", "Afíliese a recreación y estadía anual y reciba un descuento.", "$1,500,000 COP", "#b2dfdb"),
                ContentItem("Día romántico", "Específico para ambientes de pareja (Spa incluido).", "$300,000 COP", "#f8bbd0"),
                ContentItem("Actividad de semana en deporte", "Estadía por una semana, torneos (5 días, 4 noches).", "$850,000 COP", "#c8e6c9"),
                ContentItem("Luna de Miel", "Cubre turnos, spa y momentos románticos.", "$1,200,000 COP", "#e1bee7")
            )
            "Servicios" -> listOf(
                ContentItem("Empresa", "Reserva de cabañas con paquetes todo incluido.", "A cotizar", "#dcedc1"),
                ContentItem("Agencia", "Reserva para agencias con mayor descuento.", "A cotizar", "#fff9c4"),
                ContentItem("Eventos", "En las zonas verdes o espacios deportivos.", "Desde $2M", "#ffcc80"),
                ContentItem("Salón de reuniones", "Matrimonios, conferencias, etc.", "$1M / día", "#bcaaa4"),
                ContentItem("Recreación (Mas)", "Bingos, rumba-aerobics, etc.", "Gratis con entrada", "#a1887f"),
                ContentItem("Promociones", "Estadía y alimentos", "Consultar", "#cfd8dc")
            )
            "PQRS" -> listOf(
                ContentItem("Quejas y Reclamos", "Aquí puede hacernos llegar las indicaciones de fallas y quejas.", "Generar Ticket", "#e0e0e0")
            )
            else -> emptyList()
        }
    }
}
