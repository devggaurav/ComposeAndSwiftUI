package com.test.shareduimvp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform