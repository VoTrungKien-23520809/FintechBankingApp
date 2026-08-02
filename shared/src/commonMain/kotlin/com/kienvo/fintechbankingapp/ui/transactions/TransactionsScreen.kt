package com.kienvo.fintechbankingapp.ui.transactions

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.kienvo.fintechbankingapp.domain.model.Transaction
import com.kienvo.fintechbankingapp.domain.model.TransactionStatus
import com.kienvo.fintechbankingapp.domain.model.TransactionType

@Composable
fun TransactionsScreen(
    uiState: TransactionsUiState,
    onSearchQueryChanged: (String) -> Unit,
    onFilterSelected: (TransactionFilter) -> Unit,
    transactionFormatter: TransactionFormatter,
    onRetry: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize()
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(
                horizontal = 20.dp,
                vertical = 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = "Giao dịch",
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            item {
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = onSearchQueryChanged,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Tìm kiếm giao dịch")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Search,
                            contentDescription = null,
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(18.dp)
                )
            }

            item {
                TransactionFilters(
                    selectedFilter = uiState.selectedFilter,
                    onFilterSelected = onFilterSelected
                )
            }

            when {
                uiState.isLoading -> {
                    item {
                        LoadingContent()
                    }
                }

                uiState.errorMessage != null -> {
                    item {
                        ErrorContent(
                            message = uiState.errorMessage,
                            onRetry = onRetry
                        )
                    }
                }

                uiState.transactions.isEmpty() -> {
                    item {
                        EmptyContent()
                    }
                }

                else -> {
                    items(
                        items = uiState.transactions,
                        key = { transaction ->
                            transaction.id
                        }
                    ) {  transaction ->
                        TransactionItem(
                            transaction = transaction,
                            transactionFormatter = transactionFormatter
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TransactionFilters(
    selectedFilter: TransactionFilter,
    onFilterSelected: (TransactionFilter) -> Unit
){
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        TransactionFilter.entries.forEach { filter ->
            FilterChip(
                selected = selectedFilter == filter,
                onClick = {
                    onFilterSelected(filter)
                },
                label = {
                    Text(
                        text = when (filter) {
                            TransactionFilter.ALL -> "Tất cả"
                            TransactionFilter.INCOME -> "Tiền vào"
                            TransactionFilter.EXPENSE -> "Tiền ra"
                        }
                    )
                }
            )
        }
    }
}


@Composable
private fun TransactionItem(
    transaction: Transaction,
    transactionFormatter: TransactionFormatter,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(48.dp),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Box(
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = transaction.title
                            .take(2)
                            .uppercase(),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = transaction.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1
                )

                transaction.description?.let { description ->
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                            .copy(alpha = 0.6f),
                        maxLines = 1
                    )
                }

                Text(
                    text = transactionFormatter.formatDateTime(
                        transaction.occurredAt
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = transactionFormatter.formatAmount(transaction),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = if(
                        transaction.type == TransactionType.INCOME
                    ) {
                        MaterialTheme.colorScheme.secondary
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
                    textAlign = TextAlign.End,
                    maxLines = 1
                )

                if(transaction.status != TransactionStatus.COMPLETED) {
                    Text(
                        text = transactionFormatter.formatStatus(
                            transaction.status
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = statusColor(transaction.status),
                        textAlign = TextAlign.End,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun LoadingContent() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 56.dp),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorContent(
    message: String,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = message,
            color = MaterialTheme.colorScheme.error,
            textAlign = TextAlign.Center
        )

        Button(onClick = onRetry) {
            Text("Thử lại")
        }
    }
}

@Composable
private fun EmptyContent() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 56.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Không tìm thấy giao dịch",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Hãy thử thay đổi từ khóa hoặc bộ lọc.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
            textAlign = TextAlign.Center
        )
    }
}


@Composable
private fun statusColor(
    status: TransactionStatus
) = when (status) {
    TransactionStatus.COMPLETED ->
        MaterialTheme.colorScheme.secondary

    TransactionStatus.PENDING ->
        MaterialTheme.colorScheme.tertiary

    TransactionStatus.FAILED ->
        MaterialTheme.colorScheme.error
}













