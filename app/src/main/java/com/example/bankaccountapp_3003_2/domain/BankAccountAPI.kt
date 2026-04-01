package com.example.bankaccountapp_3003_2.domain


interface BankAccountAPI {
    suspend fun getAccounts() : List<BankAccount>
}