package tech.kaustubhdeshpande.ganesh.data.source.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Query
import androidx.room3.Upsert
import kotlinx.coroutines.flow.Flow
import tech.kaustubhdeshpande.ganesh.data.source.local.entity.DevotionalItemEntity

@Dao
interface DevotionalItemDao {
    @Query("SELECT * FROM devotional_item WHERE id = :id")
    suspend fun getById(id: String): DevotionalItemEntity?

    @Query("SELECT * FROM devotional_item WHERE id = :id")
    fun getByIdFlow(id: String): Flow<DevotionalItemEntity?>

    @Query("SELECT * FROM devotional_item")
    fun getAllFlow(): Flow<List<DevotionalItemEntity>>

    @Query("SELECT * FROM devotional_item")
    suspend fun getAll(): List<DevotionalItemEntity>

    @Query("SELECT * FROM devotional_item WHERE category = :category ORDER BY title ASC")
    fun getByCategory(category: String): Flow<List<DevotionalItemEntity>>

    @Query("SELECT * FROM devotional_item WHERE title LIKE '%' || :query || '%' OR text LIKE '%' || :query || '%' ORDER BY title ASC")
    fun search(query: String): Flow<List<DevotionalItemEntity>>

    @Upsert
    suspend fun upsert(entity: DevotionalItemEntity)

    @Query("DELETE FROM devotional_item WHERE id = :id")
    suspend fun deleteById(id: String)

    @Delete
    suspend fun delete(entity: DevotionalItemEntity)

    @Query("DELETE FROM devotional_item")
    suspend fun deleteAll()
}
