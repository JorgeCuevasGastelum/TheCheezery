package cuevas.jorge.thecheezery.data

import android.content.ContentValues
import cuevas.jorge.thecheezery.data.CheezeryContract.CombosEntry
import cuevas.jorge.thecheezery.data.CheezeryContract.ProductsComboEntry
import cuevas.jorge.thecheezery.data.CheezeryContract.ProductsEntry
import cuevas.jorge.thecheezery.domain.Combo
import cuevas.jorge.thecheezery.domain.ComboWithProducts
import cuevas.jorge.thecheezery.domain.Product
import cuevas.jorge.thecheezery.domain.ProductsCombo

class CombosDAO(private val dbHelper: DatabaseHelper) {

    fun insertCombo(combo: Combo): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(CombosEntry.COLUMN_NAME, combo.name)
            put(CombosEntry.COLUMN_PRICE, combo.price)
        }
        return db.insert(CombosEntry.TABLE_NAME, null, values)
    }

    fun insertProductCombo(productsCombo: ProductsCombo): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(ProductsComboEntry.COLUMN_PRODUCT_ID, productsCombo.productId)
            put(ProductsComboEntry.COLUMN_COMBO_ID, productsCombo.comboId)
        }
        return db.insert(ProductsComboEntry.TABLE_NAME, null, values)
    }

    fun getAllCombos(): List<Combo> {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            CombosEntry.TABLE_NAME,
            arrayOf(CombosEntry.COLUMN_ID, CombosEntry.COLUMN_NAME, CombosEntry.COLUMN_PRICE),
            null, null, null, null, null
        )
        val combos = mutableListOf<Combo>()
        with(cursor) {
            while (moveToNext()) {
                val id = getInt(getColumnIndexOrThrow(CombosEntry.COLUMN_ID))
                val name = getString(getColumnIndexOrThrow(CombosEntry.COLUMN_NAME))
                val price = getFloat(getColumnIndexOrThrow(CombosEntry.COLUMN_PRICE))
                combos.add(Combo(id, name, price))
            }
        }
        cursor.close()
        return combos
    }

    fun getComboWithProducts(comboId: Int): ComboWithProducts? {
        val db = dbHelper.readableDatabase

        val comboCursor = db.query(
            CombosEntry.TABLE_NAME,
            arrayOf(CombosEntry.COLUMN_ID, CombosEntry.COLUMN_NAME, CombosEntry.COLUMN_PRICE),
            "${CombosEntry.COLUMN_ID} = ?",
            arrayOf(comboId.toString()),
            null, null, null
        )
        val combo = comboCursor.use {
            if (it.moveToFirst()) {
                Combo(
                    id = it.getInt(it.getColumnIndexOrThrow(CombosEntry.COLUMN_ID)),
                    name = it.getString(it.getColumnIndexOrThrow(CombosEntry.COLUMN_NAME)),
                    price = it.getFloat(it.getColumnIndexOrThrow(CombosEntry.COLUMN_PRICE))
                )
            } else null
        } ?: return null

        val productsCursor = db.rawQuery(
            """
            SELECT p.${ProductsEntry.COLUMN_ID}, p.${ProductsEntry.COLUMN_NAME},
                   p.${ProductsEntry.COLUMN_PRICE}, p.${ProductsEntry.COLUMN_IMAGE},
                   p.${ProductsEntry.COLUMN_DESCRIPTION}, p.${ProductsEntry.COLUMN_TYPE}
            FROM ${ProductsEntry.TABLE_NAME} p
            INNER JOIN ${ProductsComboEntry.TABLE_NAME} pc
                ON p.${ProductsEntry.COLUMN_ID} = pc.${ProductsComboEntry.COLUMN_PRODUCT_ID}
            WHERE pc.${ProductsComboEntry.COLUMN_COMBO_ID} = ?
            """.trimIndent(),
            arrayOf(comboId.toString())
        )
        val products = mutableListOf<Product>()
        with(productsCursor) {
            while (moveToNext()) {
                products.add(
                    Product(
                        id = getInt(getColumnIndexOrThrow(ProductsEntry.COLUMN_ID)),
                        name = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_NAME)),
                        price = getFloat(getColumnIndexOrThrow(ProductsEntry.COLUMN_PRICE)),
                        image = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_IMAGE)),
                        description = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_DESCRIPTION)),
                        type = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_TYPE))
                    )
                )
            }
        }
        productsCursor.close()

        return ComboWithProducts(combo, products)
    }
}
