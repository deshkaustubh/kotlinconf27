package tech.kaustubhdeshpande.ganesh.data.source.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Query
import androidx.room3.Upsert
import kotlinx.coroutines.flow.Flow
import tech.kaustubhdeshpande.ganesh.data.source.local.entity.PoojaEntity

@Dao
interface PoojaDao {
    @Query("SELECT * FROM pooja WHERE id = :id")
    suspend fun getById(id: String): PoojaEntity?

    @Query("SELECT * FROM pooja WHERE id = :id")
    fun getByIdFlow(id: String): Flow<PoojaEntity?>

    @Query("SELECT * FROM pooja")
    fun getAllFlow(): Flow<List<PoojaEntity>>

    @Query("SELECT * FROM pooja")
    suspend fun getAll(): List<PoojaEntity>

    @Upsert
    suspend fun upsert(entity: PoojaEntity)

    @Query("DELETE FROM pooja WHERE id = :id")
    suspend fun deleteById(id: String)

    @Delete
    suspend fun delete(entity: PoojaEntity)

    @Query("DELETE FROM pooja")
    suspend fun deleteAll()
}
