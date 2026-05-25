package com.expample.ibmkmpstoredemo.repository

import com.expample.ibmkmpstoredemo.data.remote.RemoteProductDataSource
import com.expample.ibmkmpstoredemo.local.LocalProductDataSource
import com.expample.ibmkmpstoredemo.model.Product

class ProductRepository(
    private val remoteDataSource: RemoteProductDataSource,
    private val localDataSource: LocalProductDataSource
) {
    suspend fun refreshProducts(): List<Product> {
        println("Fetching products from the Remote Store API...")
        val remoteProducts = remoteDataSource.getProducts()
        println("Products Received from the API : $ {remoteProducts.size}")
        println("Clearing Old Products from SQLDelight")
        localDataSource.clearProducts()
        println("Saving Latest Products into SQLDelight...")
        localDataSource.insertProducts(remoteProducts)
        val localProducts = localDataSource.getAllProducts()
        println("Products read from local database : $ {localProducts.size}")
        return localProducts
    }

    suspend fun refreshProductsOrGetCached(): List<Product> {
        return try {
            refreshProducts()
        } catch (e: Exception) {
            println("Refresh Failed , Returning the Cached Products. Error : ${e.message}")
            localDataSource.getAllProducts()
        }
    }

    fun getCachedProducts(): List<Product> = localDataSource.getAllProducts()

    fun getProductById(id: Long): Product? = localDataSource.getProductById(id)

    fun getProductsByCategory(category: String): List<Product> = localDataSource.getProductByCategory(category)

}