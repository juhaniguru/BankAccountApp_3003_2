package com.example.bankaccountapp_3003_2.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.bankaccountapp_3003_2.R
import com.example.bankaccountapp_3003_2.domain.BankAccount


@Composable
fun BankAccountScreenRoot(
    modifier: Modifier = Modifier,
    // vm-instanssi luodaan MainActivityssa, jonka koodi
    // lisätään vähän myöhemmin
    vm: BankAccountViewModel,
    // onAccountClick on callback joka määritetään MainActivityssa
    // sillä navigoidaan toiseen näkymään, kun käyttäjä valitsee tilin
    onAccountClick: (Int) -> Unit
) {
    val accountsState by vm.accountsState.collectAsStateWithLifecycle()

    BankAccountScreen(state = accountsState, onAccountClick = onAccountClick)
}

// BankAccountScreen näyttää virhetilanteessa textin
// dataa haettaessa latausikonin
// ja kaiken onnistuessa listan tilejä
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BankAccountScreen(
    modifier: Modifier = Modifier,
    state: AccountsState,
    onAccountClick: (Int) -> Unit
) {

    Scaffold(topBar = {
        TopAppBar(title = {
            Text(stringResource(R.string.accounts))
        })

    }) { innerPadding ->

        Box(

            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding),

            contentAlignment = Alignment.Center
        ) {
            when {

                state.loading -> CircularProgressIndicator()

                state.err != null -> Text(state.err)

                else -> {
                    AccountsList(accounts = state.items, onAccountClick = onAccountClick)
                }
            }
        }
    }
}


// tässä piirretään näytölle lazycolumn
// eli lista tilejä
@Composable
fun AccountsList(
    modifier: Modifier = Modifier,
    accounts: List<BankAccount>,
    onAccountClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        items(items = accounts, key = { it.id }) {
            AccountListItem(account = it, onAccountClick = onAccountClick)
        }
    }
}

// tämä on yksittäisen tilin näkymä listassa
@Composable
fun AccountListItem(
    modifier: Modifier = Modifier,
    account: BankAccount,
    onAccountClick: (Int) -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable {
                onAccountClick(account.id)
            }
            .padding(horizontal = 16.dp, vertical = 8.dp)
            ,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(40.dp)
            ) {/*
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = null,
                    modifier = Modifier.padding(8.dp),
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )*/
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = stringResource(R.string.account_number),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = account.accountNumber,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}



