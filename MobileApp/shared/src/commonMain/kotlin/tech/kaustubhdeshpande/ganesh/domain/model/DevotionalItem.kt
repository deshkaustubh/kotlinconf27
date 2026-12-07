package tech.kaustubhdeshpande.ganesh.domain.model

data class DevotionalItem(
    val id: String,
    val title: String,
    val category: String,
    val text: String,
    val isFavorite: Boolean,
)
