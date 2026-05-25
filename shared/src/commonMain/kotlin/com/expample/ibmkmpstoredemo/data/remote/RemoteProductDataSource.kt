package com.expample.ibmkmpstoredemo.data.remote
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
class RemoteProductDataSource(
    private val httpClient: HttpClient
){
    private val baseUrl = "https://fakestoreapi.com"
    
    suspend fun getProducts() : List<ProductDto> {
        return httpClient
            .get("$baseUrl/products").body()
    }
}