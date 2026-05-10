package com.example.financetracker

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

/**
 * PHASE 2: ViewModel + Lifecycle
 *
 * Урок: ViewModel — это "хранилище" данных, которое живет дольше, чем экран (Activity).
 * Когда ты поворачиваешь телефон, Activity уничтожается и создается заново,
 * но ViewModel остается в памяти.
 */
class FinanceViewModel : ViewModel() {

    // Состояние полей ввода (UI State)
    // Мы перенесли это из Composable сюда
    var title = mutableStateOf("")
        private set // Изменять может только ViewModel

    var amount = mutableStateOf("")
        private set

    // Список транзакций
    // Теперь он не пропадет при повороте экрана!
    private val _transactions = mutableStateListOf<Transaction>()
    val transactions: List<Transaction> = _transactions

    // Вычисляемый баланс
    val totalBalance: Double
        get() = _transactions.sumOf { it.amount }

    // Бизнес-логика изменения полей
    fun onTitleChange(newTitle: String) {
        title.value = newTitle
    }

    fun onAmountChange(newAmount: String) {
        // Простая валидация внутри ViewModel
        if (newAmount.isEmpty() || newAmount.toDoubleOrNull() != null) {
            amount.value = newAmount
        }
    }

    // Бизнес-логика добавления транзакции
    fun addTransaction() {
        val value = amount.value.toDoubleOrNull() ?: 0.0
        if (title.value.isNotBlank() && value > 0) {
            _transactions.add(
                Transaction(
                    id = _transactions.size,
                    title = title.value,
                    amount = value
                )
            )
            // Сбрасываем поля
            title.value = ""
            amount.value = ""
        }
    }
}
