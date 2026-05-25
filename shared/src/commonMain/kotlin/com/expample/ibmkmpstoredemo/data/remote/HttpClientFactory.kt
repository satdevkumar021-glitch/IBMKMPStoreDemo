package com.expample.ibmkmpstoredemo.data.remote
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import kotlinx.serialization.json.Json
import io.ktor.serialization.kotlinx.json.json
object HttpClientFactory  {
    fun create(): HttpClient{
        return HttpClient {
            install(ContentNegotiation){
                json(
                    Json{
                        ignoreUnknownKeys = true
                        isLenient = true
                        coerceInputValues = true
                    }
                )
            }
        }
    }
}