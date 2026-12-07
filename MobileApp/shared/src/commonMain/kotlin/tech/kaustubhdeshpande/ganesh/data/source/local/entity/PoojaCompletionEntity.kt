@file:OptIn(ExperimentalUuidApi::class)

package tech.kaustubhdeshpande.ganesh.data.source.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey
import tech.kaustubhdeshpande.ganesh.domain.model.PoojaCompletion
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Entity(tableName = "pooja_completion")
data class PoojaCompletionEntity(
    @PrimaryKey @ColumnInfo("id") val id: String = Uuid.random().toString(),
    @ColumnInfo("pooja_id") val poojaId: String,
    @ColumnInfo("completed_at_epoch_millis") val completedAtEpochMillis: Long,
)

fun PoojaCompletionEntity.toModel(): PoojaCompletion = PoojaCompletion(id = id, poojaId = poojaId, completedAtEpochMillis = completedAtEpochMillis)

fun PoojaCompletion.toEntity(): PoojaCompletionEntity = PoojaCompletionEntity(id = id, poojaId = poojaId, completedAtEpochMillis = completedAtEpochMillis)
