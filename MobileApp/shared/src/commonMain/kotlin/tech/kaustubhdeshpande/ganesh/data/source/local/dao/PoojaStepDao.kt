package tech.kaustubhdeshpande.ganesh.data.source.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Query
import androidx.room3.Upsert
import kotlinx.coroutines.flow.Flow
import tech.kaustubhdeshpande.ganesh.data.source.local.entity.PoojaStepEntity

@Dao
interface PoojaStepDao {
    @Query("SELECT * FROM pooja_step WHERE id = :id")
    suspend fun getById(id: String): PoojaStepEntity?

    @Query("SELECT * FROM pooja_step WHERE id = :id")
    fun getByIdFlow(id: String): Flow<PoojaStepEntity?>

    @Query("SELECT * FROM pooja_step")
    fun getAllFlow(): Flow<List<PoojaStepEntity>>

    @Query("SELECT * FROM pooja_step")
    suspend fun getAll(): List<PoojaStepEntity>

    @Query("SELECT * FROM pooja_step WHERE pooja_id = :poojaId ORDER BY step_order ASC")
    fun getStepsForPooja(poojaId: String): Flow<List<PoojaStepEntity>>

    @Upsert
    suspend fun upsert(entity: PoojaStepEntity)

    @Query("DELETE FROM pooja_step WHERE id = :id")
    suspend fun deleteById(id: String)

    @Delete
    suspend fun delete(entity: PoojaStepEntity)

    @Query("DELETE FROM pooja_step")
    suspend fun deleteAll()
}
