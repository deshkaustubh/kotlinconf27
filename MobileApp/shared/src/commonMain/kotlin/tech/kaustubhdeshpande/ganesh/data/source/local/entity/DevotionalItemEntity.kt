@file:OptIn(ExperimentalUuidApi::class)

package tech.kaustubhdeshpande.ganesh.data.source.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey
import tech.kaustubhdeshpande.ganesh.domain.model.DevotionalItem
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Entity(tableName = "devotional_item")
data class DevotionalItemEntity(
    @PrimaryKey @ColumnInfo("id") val id: String = Uuid.random().toString(),
    @ColumnInfo("title") val title: String,
    @ColumnInfo("category") val category: String,
    @ColumnInfo("text") val text: String,
    @ColumnInfo("is_favorite") val isFavorite: Boolean,
)

fun DevotionalItemEntity.toModel(): DevotionalItem = DevotionalItem(id = id, title = title, category = category, text = text, isFavorite = isFavorite)

fun DevotionalItem.toEntity(): DevotionalItemEntity = DevotionalItemEntity(id = id, title = title, category = category, text = text, isFavorite = isFavorite)
