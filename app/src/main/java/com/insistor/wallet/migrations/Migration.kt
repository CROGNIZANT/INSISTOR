package com.insistor.wallet.migrations

interface Migration {
    val key: String

    suspend fun migrate()
}
