package com.insistor.wallet.domain.data

import android.icu.util.Currency
import androidx.compose.runtime.Immutable
import com.insistor.legacy.utils.getDefaultFIATCurrency

@Immutable
data class InsistorCurrency(
    val code: String,
    val name: String,
    val isCrypto: Boolean
) {
    companion object {
        private const val CRYPTO_DECIMAL = 18
        private const val FIAT_DECIMAL = 2

        private val CRYPTO = setOf(
            InsistorCurrency(
                code = "BTC",
                name = "Bitcoin",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "ETH",
                name = "Ethereum",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "USDT",
                name = "Tether USD",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "BNB",
                name = "Binance Coin",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "ADA",
                name = "Cardano",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "XRP",
                name = "Ripple",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "DOGE",
                name = "Dogecoin",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "USDC",
                name = "USD Coin",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "DOT",
                name = "Polkadot",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "UNI",
                name = "Uniswap",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "BUSD",
                name = "Binance USD",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "BCH",
                name = "Bitcoin Cash",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "SOL",
                name = "Solana",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "LTC",
                name = "Litecoin",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "LINK",
                name = "ChainLink Token",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "SHIB",
                name = "Shiba Inu coin",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "LUNA",
                name = "Terra",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "AVAX",
                name = "Avalanche",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "MATIC",
                name = "Polygon",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "CRO",
                name = "Cronos",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "WBTC",
                name = "Wrapped Bitcoin",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "ALGO",
                name = "Algorand",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "XLM",
                name = "Stellar",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "MANA",
                name = "Decentraland",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "AXS",
                name = "Axie Infinity",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "DAI",
                name = "Dai",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "ICP",
                name = "Internet Computer",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "ATOM",
                name = "Cosmos",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "FIL",
                name = "Filecoin",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "ETC",
                name = "Ethereum Classic",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "DASH",
                name = "Dash",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "TRX",
                name = "Tron",
                isCrypto = true
            ),
            InsistorCurrency(
                code = "TON",
                name = "Tonchain",
                isCrypto = true
            ),
        )

        fun getAvailable(): List<InsistorCurrency> {
            return Currency.getAvailableCurrencies()
                .map {
                    InsistorCurrency(
                        code = it.currencyCode,
                        name = it.displayName,
                        isCrypto = false
                    )
                }
                .plus(CRYPTO)
        }

        fun fromCode(code: String): InsistorCurrency? {
            if (code.isBlank()) return null

            val crypto = CRYPTO.find { it.code == code }
            if (crypto != null) {
                return crypto
            }

            return try {
                val fiat = Currency.getInstance(code)
                InsistorCurrency(
                    fiatCurrency = fiat
                )
            } catch (e: Exception) {
                e.printStackTrace()
                null
            }
        }

        fun getDefault(): InsistorCurrency = InsistorCurrency(
            fiatCurrency = getDefaultFIATCurrency()
        )

        fun getDecimalPlaces(assetCode: String): Int =
            if (fromCode(assetCode) in CRYPTO) CRYPTO_DECIMAL else FIAT_DECIMAL
    }

    constructor(fiatCurrency: Currency) : this(
        code = fiatCurrency.currencyCode,
        name = fiatCurrency.displayName,
        isCrypto = false
    )
}
