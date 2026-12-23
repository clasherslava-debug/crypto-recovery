package com.cryptorecovery.demo.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import retrofit2.http.GET

/**
 * Retrofit-ready API contract for future backend integration.
 * Replace base URL in BuildConfig.API_BASE_URL or Settings screen when connecting a server.
 */
interface CryptoRecoveryApiService {
    @GET("dashboard")
    suspend fun fetchDashboard(): DemoAppState
}

class DemoRepository(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    fun loadState(): DemoAppState {
        val raw = prefs.getString(KEY_STATE, null) ?: return DemoAppState()
        return runCatching { json.decodeFromString<DemoAppState>(raw) }
            .getOrElse { DemoAppState() }
    }

    fun saveState(state: DemoAppState) {
        prefs.edit()
            .putString(KEY_STATE, json.encodeToString(state))
            .apply()
    }

    fun resetState(): DemoAppState {
        prefs.edit().remove(KEY_STATE).apply()
        return DemoAppState()
    }

    companion object {
        private const val PREFS_NAME = "crypto_recovery_demo_prefs"
        private const val KEY_STATE = "demo_state_json_v1"
    }
}
