package com.expample.ibmkmpstoredemo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform