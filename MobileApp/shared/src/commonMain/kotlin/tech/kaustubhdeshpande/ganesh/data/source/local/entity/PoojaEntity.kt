@file:OptIn(ExperimentalUuidApi::class)

package tech.kaustubhdeshpande.ganesh.data.source.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey
import tech.kaustubhdeshpande.ganesh.domain.model.Pooja
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Entity(tableName = "pooja")
data class PoojaEntity(
    @PrimaryKey @ColumnInfo("id") val id: String = Uuid.random().toString(),
    @ColumnInfo("title") val title: String,
    @ColumnInfo("description") val description: String,
)

fun PoojaEntity.toModel(): Pooja = Pooja(id = id, title = title, description = description)

fun Pooja.toEntity(): PoojaEntity = PoojaEntity(id = id, title = title, description = description)
