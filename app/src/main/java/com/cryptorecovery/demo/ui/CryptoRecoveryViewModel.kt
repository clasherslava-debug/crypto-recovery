package com.cryptorecovery.demo.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.cryptorecovery.demo.data.DemoAppState
import com.cryptorecovery.demo.data.DemoRepository
import com.cryptorecovery.demo.data.SupportTicketItem
import com.cryptorecovery.demo.data.TicketMessage
import com.cryptorecovery.demo.data.TransactionCategory
import com.cryptorecovery.demo.data.TransactionItem
import com.cryptorecovery.demo.data.UserSettings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.max

class CryptoRecoveryViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = DemoRepository(application.applicationContext)
    private val _state = MutableStateFlow(repository.loadState())
    val state: StateFlow<DemoAppState> = _state.asStateFlow()

    private val promoMap = mapOf(
        "DEMO100" to 100.0,
        "WELCOME50" to 50.0,
        "BONUS250" to 250.0
    )

    private fun update(transform: (DemoAppState) -> DemoAppState) {
        val next = transform(_state.value)
        _state.value = next
        repository.saveState(next)
    }

    fun submitDemoWithdraw(amountUsd: Double, walletLabel: String): Result<String> {
        if (amountUsd <= 0.0) return Result.failure(IllegalArgumentException("Введіть коректну суму."))
        val current = _state.value
        if (amountUsd > current.balanceUsd) {
            return Result.failure(IllegalArgumentException("Сума перевищує DEMO-баланс."))
        }
        val ref = "DEMO-WD-${System.currentTimeMillis() % 10000}"
        val tx = TransactionItem(
            id = "tx-${System.currentTimeMillis()}",
            category = TransactionCategory.PAYOUT,
            title = "Виведення коштів (USDT · DEMO)",
            subtitle = "На: ${walletLabel.ifBlank { "DEMO-WALLET" }} · DEMO",
            amountUsd = amountUsd,
            isPositive = false,
            dateLabel = "Щойно",
            status = "В обробці",
            referenceCode = ref
        )
        update {
            it.copy(
                balanceUsd = max(0.0, it.balanceUsd - amountUsd),
                transactions = listOf(tx) + it.transactions
            )
        }
        return Result.success(ref)
    }

    fun advanceCurrentTask() {
        update { current ->
            if (current.currentTask.completed) return@update current
            val nextProgress = (current.currentTask.progress + 16).coerceAtMost(100)
            val isDone = nextProgress >= 100
            val updatedTask = current.currentTask.copy(
                progress = nextProgress,
                remainingTime = if (isDone) "Завершено" else "45 хв",
                completed = isDone
            )
            if (!isDone) {
                current.copy(currentTask = updatedTask)
            } else {
                val rewardTx = TransactionItem(
                    id = "tx-${System.currentTimeMillis()}",
                    category = TransactionCategory.TASK,
                    title = updatedTask.title,
                    subtitle = "DEMO-винагорода нарахована",
                    amountUsd = updatedTask.rewardUsd,
                    isPositive = true,
                    dateLabel = "Щойно",
                    status = "Виконано",
                    referenceCode = "DEMO-TK-${System.currentTimeMillis() % 10000}"
                )
                current.copy(
                    currentTask = updatedTask,
                    balanceUsd = current.balanceUsd + updatedTask.rewardUsd,
                    totalIncomeUsd = current.totalIncomeUsd + updatedTask.rewardUsd,
                    homeChecksCount = current.homeChecksCount + 1,
                    profileChecksCount = current.profileChecksCount + 1,
                    transactions = listOf(rewardTx) + current.transactions
                )
            }
        }
    }

    fun createSupportTicket(title: String, body: String): Result<Unit> {
        if (title.isBlank() || body.isBlank()) {
            return Result.failure(IllegalArgumentException("Заповніть тему та опис."))
        }
        val ticket = SupportTicketItem(
            id = "tk-${System.currentTimeMillis()}",
            title = title.trim(),
            preview = body.trim(),
            timeLabel = "Щойно",
            status = "В очікуванні",
            messages = listOf(
                TicketMessage("m1-${System.currentTimeMillis()}", true, body.trim(), "Щойно"),
                TicketMessage(
                    "m2-${System.currentTimeMillis()}",
                    false,
                    "Дякуємо! Ваше DEMO-звернення збережено локально.",
                    "Щойно"
                )
            )
        )
        update { it.copy(tickets = listOf(ticket) + it.tickets) }
        return Result.success(Unit)
    }

    fun redeemPromo(rawCode: String): Result<Double> {
        val code = rawCode.trim().uppercase()
        val bonus = promoMap[code]
            ?: return Result.failure(IllegalArgumentException("Спробуйте DEMO100, WELCOME50 або BONUS250."))
        if (_state.value.redeemedPromos.contains(code)) {
            return Result.failure(IllegalArgumentException("Промокод уже активовано."))
        }
        val tx = TransactionItem(
            id = "tx-${System.currentTimeMillis()}",
            category = TransactionCategory.BONUS,
            title = "Промокод $code",
            subtitle = "Демо-бонус · DEMO",
            amountUsd = bonus,
            isPositive = true,
            dateLabel = "Щойно",
            status = "Нараховано",
            referenceCode = "DEMO-PR-$code"
        )
        update {
            it.copy(
                balanceUsd = it.balanceUsd + bonus,
                totalIncomeUsd = it.totalIncomeUsd + bonus,
                redeemedPromos = it.redeemedPromos + code,
                transactions = listOf(tx) + it.transactions
            )
        }
        return Result.success(bonus)
    }

    fun updateSettings(transform: (UserSettings) -> UserSettings) {
        update { it.copy(settings = transform(it.settings)) }
    }

    fun setSignedOut(signedOut: Boolean) {
        update { it.copy(signedOut = signedOut) }
    }

    fun resetDemo() {
        _state.value = repository.resetState()
    }
}
