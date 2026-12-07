@file:OptIn(ExperimentalUuidApi::class)

package tech.kaustubhdeshpande.ganesh.data.source.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey
import tech.kaustubhdeshpande.ganesh.domain.model.PoojaStep
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Entity(tableName = "pooja_step")
data class PoojaStepEntity(
    @PrimaryKey @ColumnInfo("id") val id: String = Uuid.random().toString(),
    @ColumnInfo("pooja_id") val poojaId: String,
    @ColumnInfo("title") val title: String,
    @ColumnInfo("instruction") val instruction: String,
    @ColumnInfo("step_order") val order: Int,
)

fun PoojaStepEntity.toModel(): PoojaStep = PoojaStep(id = id, poojaId = poojaId, title = title, instruction = instruction, order = order)

fun PoojaStep.toEntity(): PoojaStepEntity = PoojaStepEntity(id = id, poojaId = poojaId, title = title, instruction = instruction, order = order)
