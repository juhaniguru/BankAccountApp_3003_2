package com.example.bankaccountapp_3003_2.data

import com.example.bankaccountapp_3003_2.domain.BankAccount
import com.example.bankaccountapp_3003_2.domain.BankAccountAPI


class BankAccountAPIImpl : BankAccountAPI {
    override suspend fun getAccounts(): List<BankAccount> {
        return listOf(BankAccount(1, "FI-123456", "Koti"))
    }

}