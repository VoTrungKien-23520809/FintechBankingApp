package com.kienvo.fintechbankingapp.ui.transactions

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kienvo.fintechbankingapp.data.repository.FakeTransactionRepository
import com.kienvo.fintechbankingapp.domain.usecase.ObserveTransactionsUseCase
import kotlinx.datetime.TimeZone

@Composable
fun TransactionsRoute() {
    val viewModel = viewModel {
        TransactionsViewModel(
            observeTransactionsUseCase =
                ObserveTransactionsUseCase(
                    transactionRepository =
                        FakeTransactionRepository()
                )
        )
    }

    val uiState by viewModel.uiState
        .collectAsStateWithLifecycle()

    val transactionFormatter  = remember {
        TransactionFormatter(
            timeZone = TimeZone.currentSystemDefault(),
        )
    }

    TransactionsScreen(
        uiState = uiState,
        onSearchQueryChanged = viewModel::onSearchQueryChanged,
        onFilterSelected = viewModel::onFilterSelected,
        transactionFormatter = transactionFormatter,
        onRetry = viewModel::retry
    )


}