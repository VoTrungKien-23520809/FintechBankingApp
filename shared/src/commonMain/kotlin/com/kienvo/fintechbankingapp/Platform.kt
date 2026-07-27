package com.kienvo.fintechbankingapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform