package com.example.bankaccountapp_3003_2.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.bankaccountapp_3003_2.AccountBalanceApp
import com.example.bankaccountapp_3003_2.domain.BankAccountAPI
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BankAccountViewModel(private val api: BankAccountAPI) : ViewModel() {

    companion object {
        // BankAccountViewModel.createFactory()
        fun createFactory(): ViewModelProvider.Factory = viewModelFactory {
            initializer {

                val app =
                    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AccountBalanceApp
                val api = app.api

                BankAccountViewModel(api)
            }
        }
    }

    private val _accountsState = MutableStateFlow(AccountsState())
    val accountsState = _accountsState.asStateFlow()

    init {
        getAccounts()
    }

    fun getAccounts() {
        viewModelScope.launch {
            try {

                _accountsState.update { currentState ->
                    currentState.copy(loading = true)
                }
                val accounts = api.getAccounts()
                _accountsState.update { currentState ->
                    currentState.copy(items = accounts)
                }

            } catch (e: Exception) {
                _accountsState.update { currentState -> currentState.copy(err = e.message) }
            } finally {
                _accountsState.update { currentState ->
                    currentState.copy(loading = false)
                }
            }
        }
    }




}