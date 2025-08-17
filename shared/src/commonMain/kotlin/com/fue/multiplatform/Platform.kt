package com.fue.multiplatform

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform