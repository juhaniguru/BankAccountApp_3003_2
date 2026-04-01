package com.example.bankaccountapp_3003_2.presentation

import com.example.bankaccountapp_3003_2.domain.BankAccount


data class AccountsState(
    val loading: Boolean = false,
    val err: String? = null,
    val items: List<BankAccount> = emptyList()
)