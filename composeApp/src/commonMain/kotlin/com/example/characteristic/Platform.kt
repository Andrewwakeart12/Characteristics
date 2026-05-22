package com.example.characteristic

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform