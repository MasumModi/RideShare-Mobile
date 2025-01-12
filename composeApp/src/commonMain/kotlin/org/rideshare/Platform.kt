package org.rideshare

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform