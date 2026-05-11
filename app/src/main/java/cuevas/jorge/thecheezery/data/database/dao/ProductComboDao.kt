package cuevas.jorge.thecheezery.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import cuevas.jorge.thecheezery.data.database.entity.ProductComboEntity
import cuevas.jorge.thecheezery.data.database.relation.ComboWithProducts
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductComboDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProductCombo(productCombo: ProductComboEntity): Long

    @Transaction
    @Query("SELECT * FROM Combos")
    fun getCombosWithProducts(): Flow<List<ComboWithProducts>>

    @Transaction
    @Query("SELECT * FROM Combos WHERE comboId = :comboId")
    fun getComboWithProducts(comboId: Int): Flow<ComboWithProducts?>
}
