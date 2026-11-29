package com.insistor.data.datastore

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

typealias InsistorDataStore = DataStore<Preferences>

val Context.dataStore: InsistorDataStore by preferencesDataStore(
    name = "insistor_wallet_datastore_v1"
)

@Composable
fun datastore(): InsistorDataStore {
    return LocalContext.current.dataStore
}
