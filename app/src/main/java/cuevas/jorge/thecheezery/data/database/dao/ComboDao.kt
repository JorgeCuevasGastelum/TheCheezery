package cuevas.jorge.thecheezery.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import cuevas.jorge.thecheezery.data.database.entity.ComboEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ComboDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCombo(combo: ComboEntity): Long

    @Update
    suspend fun updateCombo(combo: ComboEntity)

    @Delete
    suspend fun deleteCombo(combo: ComboEntity)

    @Query("SELECT * FROM Combos")
    fun getAllCombos(): Flow<List<ComboEntity>>

    @Query("SELECT * FROM Combos WHERE comboId = :comboId")
    suspend fun getComboById(comboId: Int): ComboEntity?
}
