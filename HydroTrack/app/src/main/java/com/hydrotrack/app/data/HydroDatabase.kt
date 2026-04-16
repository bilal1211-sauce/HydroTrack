package com.hydrotrack.app.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "drink_logs")
data class DrinkLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val amountMl: Int,
    val timestamp: Long = System.currentTimeMillis(),
    val date: String
)

@Dao
interface DrinkLogDao {
    @Insert
    suspend fun insert(log: DrinkLog)

    @Query("SELECT SUM(amountMl) FROM drink_logs WHERE date = :date")
    fun getTotalForDate(date: String): Flow<Int?>

    @Query("SELECT * FROM drink_logs WHERE date = :date ORDER BY timestamp DESC")
    fun getLogsForDate(date: String): Flow<List<DrinkLog>>

    @Query("SELECT date, SUM(amountMl) as total FROM drink_logs GROUP BY date ORDER BY date DESC LIMIT 7")
    fun getWeeklyTotals(): Flow<List<DailyTotal>>
}

data class DailyTotal(val date: String, val total: Int)

@Database(entities = [DrinkLog::class], version = 1, exportSchema = false)
abstract class HydroDatabase : RoomDatabase() {
    abstract fun drinkLogDao(): DrinkLogDao

    companion object {
        @Volatile private var INSTANCE: HydroDatabase? = null
        fun get(context: Context): HydroDatabase = INSTANCE ?: synchronized(this) {
            Room.databaseBuilder(context.applicationContext, HydroDatabase::class.java, "hydro_db")
                .build().also { INSTANCE = it }
        }
    }
}
