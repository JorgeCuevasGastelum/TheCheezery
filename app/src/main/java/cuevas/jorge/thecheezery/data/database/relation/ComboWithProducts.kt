package cuevas.jorge.thecheezery.data.database.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import cuevas.jorge.thecheezery.data.database.entity.ComboEntity
import cuevas.jorge.thecheezery.data.database.entity.ProductComboEntity
import cuevas.jorge.thecheezery.data.database.entity.ProductEntity

data class ComboWithProducts(
    @Embedded
    val combo: ComboEntity,

    @Relation(
        parentColumn = "comboId",
        entityColumn = "productId",
        associateBy = Junction(
            value = ProductComboEntity::class,
            parentColumn = "comboId",
            entityColumn = "productId"
        )
    )
    val products: List<ProductEntity>
)
