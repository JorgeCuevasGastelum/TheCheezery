package cuevas.jorge.thecheezery.data.repository

import cuevas.jorge.thecheezery.data.database.AppDatabase
import cuevas.jorge.thecheezery.data.database.entity.ComboEntity
import cuevas.jorge.thecheezery.data.database.entity.ProductComboEntity
import cuevas.jorge.thecheezery.data.database.entity.ProductEntity
import cuevas.jorge.thecheezery.data.database.relation.ComboWithProducts
import kotlinx.coroutines.flow.Flow

class CheezeryRepository(private val database: AppDatabase) {

    private val productDao = database.productDao()
    private val comboDao = database.comboDao()
    private val productComboDao = database.productComboDao()

    // Products

    suspend fun insertProduct(product: ProductEntity): Long {
        return productDao.insertProduct(product)
    }

    suspend fun updateProduct(product: ProductEntity) {
        productDao.updateProduct(product)
    }

    suspend fun deleteProduct(product: ProductEntity) {
        productDao.deleteProduct(product)
    }

    fun getAllProducts(): Flow<List<ProductEntity>> {
        return productDao.getAllProducts()
    }

    suspend fun getProductById(id: Int): ProductEntity? {
        return productDao.getProductById(productId = id)
    }

    fun getProductsByType(type: String): Flow<List<ProductEntity>> {
        return productDao.getProductsByType(type)
    }

    fun searchProducts(name: String): Flow<List<ProductEntity>> {
        return productDao.searchProducts(name)
    }

    // Combos

    suspend fun insertCombo(combo: ComboEntity): Long {
        return comboDao.insertCombo(combo)
    }

    suspend fun updateCombo(combo: ComboEntity) {
        comboDao.updateCombo(combo)
    }

    suspend fun deleteCombo(combo: ComboEntity) {
        comboDao.deleteCombo(combo)
    }

    fun getAllCombos(): Flow<List<ComboEntity>> {
        return comboDao.getAllCombos()
    }

    suspend fun getComboById(comboId: Int): ComboEntity? {
        return comboDao.getComboById(comboId)
    }

    // ProductCombo (M:N)

    suspend fun insertProductCombo(productCombo: ProductComboEntity): Long {
        return productComboDao.insertProductCombo(productCombo)
    }

    fun getCombosWithProducts(): Flow<List<ComboWithProducts>> {
        return productComboDao.getCombosWithProducts()
    }

    fun getComboWithProducts(comboId: Int): Flow<ComboWithProducts?> {
        return productComboDao.getComboWithProducts(comboId)
    }
}
