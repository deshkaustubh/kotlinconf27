package tech.kaustubhdeshpande.ganesh.domain.model

data class PoojaCompletion(
    val id: String,
    val poojaId: String,
    val completedAtEpochMillis: Long,
)
