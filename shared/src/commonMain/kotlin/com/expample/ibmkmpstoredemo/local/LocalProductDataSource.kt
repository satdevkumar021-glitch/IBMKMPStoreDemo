package com.expample.ibmkmpstoredemo.local

import com.example.ibmkmpstoredemo.database.ProductEntity
import com.expample.ibmkmpstoredemo.data.remote.ProductDto
import com.expample.ibmkmpstoredemo.database.StoreDatabase
import com.expample.ibmkmpstoredemo.model.Product

class LocalProductDataSource(
    private val database: StoreDatabase
) {
    private val queries = database.productQueries
    fun clearProducts() {
        queries.deleteAllProducts()
    }

    fun insertProducts(products: List<ProductDto>) {
        database.transaction {
            products.forEach { product ->
                queries.insertProduct(
                    id = product.id.toLong(),
                    title = product.title,
                    price = product.price,
                    description = product.description,
                    category = product.category,
                    image = product.image,
                    ratingRate = product.rating.rate,
                    ratingCount = product.rating.count.toLong()
                )
            }
        }
    }

    fun getAllProducts(): List<Product> {
        return queries.selectAllProducts().executeAsList().map { entity -> entity.toProduct() }
    }

    fun getProductById(id: Long): Product? {
        return queries.selectProductById(id).executeAsOneOrNull()?.toProduct()
    }


    fun getProductByCategory(category: String): List<Product> {
        return queries.selectProductsByCategory(category)
            .executeAsList().map { entity -> entity.toProduct() }

    }

    private fun ProductEntity.toProduct(): Product {
        return Product(
            id = id,
            title = title,
            price = price,
            description = description,
            category = category,
            image = image,
            ratingRate = ratingRate,
            ratingCount = ratingCount
        )
    }
}