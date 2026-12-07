package tech.kaustubhdeshpande.ganesh.data.source.local

import androidx.room3.ConstructedBy
import androidx.room3.Database
import androidx.room3.RoomDatabase
import androidx.room3.RoomDatabaseConstructor
import tech.kaustubhdeshpande.ganesh.data.source.local.dao.CreditTransactionDao
import tech.kaustubhdeshpande.ganesh.data.source.local.dao.DevotionalItemDao
import tech.kaustubhdeshpande.ganesh.data.source.local.dao.ExampleDao
import tech.kaustubhdeshpande.ganesh.data.source.local.dao.GenerationOutputDao
import tech.kaustubhdeshpande.ganesh.data.source.local.dao.PoojaCompletionDao
import tech.kaustubhdeshpande.ganesh.data.source.local.dao.PoojaDao
import tech.kaustubhdeshpande.ganesh.data.source.local.dao.PoojaStepDao
import tech.kaustubhdeshpande.ganesh.data.source.local.entity.CreditTransactionEntity
import tech.kaustubhdeshpande.ganesh.data.source.local.entity.DevotionalItemEntity
import tech.kaustubhdeshpande.ganesh.data.source.local.entity.ExampleEntity
import tech.kaustubhdeshpande.ganesh.data.source.local.entity.GenerationOutputEntity
import tech.kaustubhdeshpande.ganesh.data.source.local.entity.PoojaCompletionEntity
import tech.kaustubhdeshpande.ganesh.data.source.local.entity.PoojaEntity
import tech.kaustubhdeshpande.ganesh.data.source.local.entity.PoojaStepEntity

// The app's Room 3 database (lives in commonMain). Bump `version` and add a Migration when you
// change the schema after shipping; otherwise DatabaseModule drops all tables on schema change.
@Database(
    entities = [DevotionalItemEntity::class, PoojaCompletionEntity::class, PoojaStepEntity::class, PoojaEntity::class, GenerationOutputEntity::class, CreditTransactionEntity::class, ExampleEntity::class],
    version = 1,
)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun generationOutputDao(): GenerationOutputDao
    abstract fun creditTransactionDao(): CreditTransactionDao
    abstract fun exampleDao(): ExampleDao

    abstract fun poojaDao(): PoojaDao
    abstract fun poojaStepDao(): PoojaStepDao
    abstract fun poojaCompletionDao(): PoojaCompletionDao
    abstract fun devotionalItemDao(): DevotionalItemDao
    // Add new DAOs above — make_local.sh inserts here.
}

// Each platform supplies a DatabaseProvider actual that picks the right SQLite driver
// (bundled native on Android/iOS/JVM, web-worker on js/wasmJs).
interface DatabaseProvider {
    fun provideAppDatabaseBuilder(): RoomDatabase.Builder<AppDatabase>
}

// The Room compiler generates the `actual` implementations.
@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDatabase> {
    override fun initialize(): AppDatabase
}
