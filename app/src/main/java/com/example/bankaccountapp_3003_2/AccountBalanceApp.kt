package com.example.bankaccountapp_3003_2

import android.app.Application
import com.example.bankaccountapp_3003_2.data.BankAccountAPIImpl
import com.example.bankaccountapp_3003_2.domain.BankAccountAPI

class AccountBalanceApp : Application() {
    val api : BankAccountAPI  by lazy {
        BankAccountAPIImpl()
    }
}