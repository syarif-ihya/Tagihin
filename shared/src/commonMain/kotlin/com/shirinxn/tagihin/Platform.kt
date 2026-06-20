package com.shirinxn.tagihin

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform