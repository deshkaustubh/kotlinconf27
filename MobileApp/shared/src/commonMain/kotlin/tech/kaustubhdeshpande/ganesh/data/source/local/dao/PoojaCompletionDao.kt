package tech.kaustubhdeshpande.ganesh.data.source.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Query
import androidx.room3.Upsert
import kotlinx.coroutines.flow.Flow
import tech.kaustubhdeshpande.ganesh.data.source.local.entity.PoojaCompletionEntity

@Dao
interface PoojaCompletionDao {
    @Query("SELECT * FROM pooja_completion WHERE id = :id")
    suspend fun getById(id: String): PoojaCompletionEntity?

    @Query("SELECT * FROM pooja_completion WHERE id = :id")
    fun getByIdFlow(id: String): Flow<PoojaCompletionEntity?>

    @Query("SELECT * FROM pooja_completion")
    fun getAllFlow(): Flow<List<PoojaCompletionEntity>>

    @Query("SELECT * FROM pooja_completion")
    suspend fun getAll(): List<PoojaCompletionEntity>

    @Query("SELECT * FROM pooja_completion WHERE pooja_id = :poojaId ORDER BY completed_at_epoch_millis DESC")
    fun getCompletionsForPooja(poojaId: String): Flow<List<PoojaCompletionEntity>>

    @Upsert
    suspend fun upsert(entity: PoojaCompletionEntity)

    @Query("DELETE FROM pooja_completion WHERE id = :id")
    suspend fun deleteById(id: String)

    @Delete
    suspend fun delete(entity: PoojaCompletionEntity)

    @Query("DELETE FROM pooja_completion")
    suspend fun deleteAll()
}
