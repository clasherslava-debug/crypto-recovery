package com.cryptorecovery.demo.data

import kotlinx.serialization.Serializable

@Serializable
enum class TransactionCategory { TASK, PAYOUT, BONUS }

@Serializable
data class ExchangeItem(
    val id: String,
    val name: String,
    val tasksCount: Int,
    val avgRewardUsd: Double,
    val status: String
)

@Serializable
data class TaskItem(
    val id: String,
    val title: String,
    val exchange: String,
    val remainingTime: String,
    val progress: Int,
    val rewardUsd: Double,
    val completed: Boolean = false
)

@Serializable
data class TransactionItem(
    val id: String,
    val category: TransactionCategory,
    val title: String,
    val subtitle: String,
    val amountUsd: Double,
    val isPositive: Boolean,
    val dateLabel: String,
    val status: String,
    val referenceCode: String,
    val foundUsd: Double? = null,
    val commissionPct: Int? = null
)

@Serializable
data class TicketMessage(
    val id: String,
    val fromUser: Boolean,
    val text: String,
    val time: String
)

@Serializable
data class SupportTicketItem(
    val id: String,
    val title: String,
    val preview: String,
    val timeLabel: String,
    val status: String,
    val messages: List<TicketMessage>
)

@Serializable
data class UserSettings(
    val displayName: String = "Crypto Admin",
    val telegramHandle: String = "@crypto_recovery_demo",
    val hideBalances: Boolean = false,
    val biometricLock: Boolean = true,
    val notifyTasks: Boolean = true,
    val notifyPayouts: Boolean = true,
    val notifySupport: Boolean = true,
    val notifyBonuses: Boolean = true,
    val apiBaseUrl: String = "https://api.example.com/v1/"
)

@Serializable
data class DemoAppState(
    val balanceUsd: Double = 2450.75,
    val totalIncomeUsd: Double = 18762.30,
    val todayGrowthPct: Double = 12.4,
    val homeChecksCount: Int = 127,
    val homeCommissionPct: Int = 25,
    val profileChecksCount: Int = 8543,
    val profileCommissionPct: Int = 30,
    val currentTask: TaskItem = TaskItem(
        id = "task-bybit",
        title = "Перевірити акаунт на Bybit",
        exchange = "Bybit",
        remainingTime = "1 год 24 хв",
        progress = 68,
        rewardUsd = 420.0
    ),
    val transactions: List<TransactionItem> = defaultTransactions(),
    val tickets: List<SupportTicketItem> = defaultTickets(),
    val redeemedPromos: List<String> = emptyList(),
    val settings: UserSettings = UserSettings(),
    val signedOut: Boolean = false
)

val defaultExchanges = listOf(
    ExchangeItem("binance", "Binance", 4, 1420.0, "Активно"),
    ExchangeItem("bybit", "Bybit", 3, 890.0, "Активно"),
    ExchangeItem("kraken", "Kraken", 2, 760.0, "Доступно"),
    ExchangeItem("kucoin", "KuCoin", 3, 540.0, "Доступно"),
    ExchangeItem("okx", "OKX", 2, 1180.0, "Активно")
)

fun defaultTransactions() = listOf(
    TransactionItem(
        id = "tx-1",
        category = TransactionCategory.TASK,
        title = "Перевірка акаунта на Binance",
        subtitle = "Знайдено: $7,420.50 · DEMO",
        amountUsd = 1855.13,
        isPositive = true,
        dateLabel = "Сьогодні, 21:42",
        status = "Виконано",
        referenceCode = "DEMO-BN-7420",
        foundUsd = 7420.50,
        commissionPct = 25
    ),
    TransactionItem(
        id = "tx-2",
        category = TransactionCategory.TASK,
        title = "Перевірка акаунта на Bybit",
        subtitle = "Знайдено: $3,280.20 · DEMO",
        amountUsd = 820.05,
        isPositive = true,
        dateLabel = "Сьогодні, 19:17",
        status = "Виконано",
        referenceCode = "DEMO-BB-3280",
        foundUsd = 3280.20,
        commissionPct = 25
    ),
    TransactionItem(
        id = "tx-3",
        category = TransactionCategory.BONUS,
        title = "Бонус за активність",
        subtitle = "Щотижневий бонус · DEMO",
        amountUsd = 250.00,
        isPositive = true,
        dateLabel = "Вчора, 12:00",
        status = "Нараховано",
        referenceCode = "DEMO-BN-WEEK"
    ),
    TransactionItem(
        id = "tx-4",
        category = TransactionCategory.TASK,
        title = "Перевірка акаунта на KuCoin",
        subtitle = "Знайдено: $1,120.00 · DEMO",
        amountUsd = 336.00,
        isPositive = true,
        dateLabel = "Вчора, 14:20",
        status = "Виконано",
        referenceCode = "DEMO-KC-1120",
        foundUsd = 1120.00,
        commissionPct = 30
    ),
    TransactionItem(
        id = "tx-5",
        category = TransactionCategory.PAYOUT,
        title = "Виведення коштів (USDT)",
        subtitle = "На гаманець: TQz7...kF3 · DEMO",
        amountUsd = 2000.00,
        isPositive = false,
        dateLabel = "Вчора, 13:50",
        status = "Виконано",
        referenceCode = "DEMO-WD-2000"
    ),
    TransactionItem(
        id = "tx-6",
        category = TransactionCategory.TASK,
        title = "Перевірка акаунта на OKX",
        subtitle = "Знайдено: $5,760.00 · DEMO",
        amountUsd = 1728.00,
        isPositive = true,
        dateLabel = "06.12.2025, 21:12",
        status = "Виконано",
        referenceCode = "DEMO-OK-5760",
        foundUsd = 5760.00,
        commissionPct = 30
    )
)

fun defaultTickets() = listOf(
    SupportTicketItem(
        id = "tk-1",
        title = "Виплата коштів",
        preview = "Дякую, демо-заявка підтверджена",
        timeLabel = "Сьогодні, 15:42",
        status = "Вирішено",
        messages = listOf(
            TicketMessage("m1", true, "Перевірте статус DEMO-WD-2000.", "15:39"),
            TicketMessage("m2", false, "DEMO-заявка успішно підтверджена.", "15:41")
        )
    ),
    SupportTicketItem(
        id = "tk-2",
        title = "Питання щодо завдання",
        preview = "Коли будуть нові демо-пакети?",
        timeLabel = "Сьогодні, 12:17",
        status = "Онлайн",
        messages = listOf(
            TicketMessage("m3", true, "Коли будуть нові демо-пакети?", "12:17")
        )
    ),
    SupportTicketItem(
        id = "tk-3",
        title = "Підтвердження перевірки",
        preview = "Опис DEMO-звіту надіслано",
        timeLabel = "Вчора, 21:36",
        status = "Вирішено",
        messages = listOf(
            TicketMessage("m4", false, "Демо-звіт перевірено успішно.", "21:37")
        )
    ),
    SupportTicketItem(
        id = "tk-4",
        title = "Бонус за активність",
        preview = "Дякую за нарахування!",
        timeLabel = "Вчора, 18:20",
        status = "Вирішено",
        messages = listOf(
            TicketMessage("m5", false, "Нараховано демо-бонус $250.00.", "18:19")
        )
    ),
    SupportTicketItem(
        id = "tk-5",
        title = "Технічне питання",
        preview = "Не відображалися завдання",
        timeLabel = "20.10.2026, 14:03",
        status = "Вирішено",
        messages = listOf(
            TicketMessage("m6", false, "Кеш оновлено, усе працює стабільно.", "14:04")
        )
    )
)
