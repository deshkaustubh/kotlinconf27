package tech.kaustubhdeshpande.ganesh.domain.model

data class PoojaStep(
    val id: String,
    val poojaId: String,
    val title: String,
    val instruction: String,
    val order: Int,
)
