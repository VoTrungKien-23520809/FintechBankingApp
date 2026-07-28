package com.kienvo.fintechbankingapp.ui.transactions

import com.kienvo.fintechbankingapp.domain.model.Transaction
import com.kienvo.fintechbankingapp.domain.model.TransactionCategory
import com.kienvo.fintechbankingapp.domain.model.TransactionStatus
import com.kienvo.fintechbankingapp.domain.model.TransactionType
import com.kienvo.fintechbankingapp.domain.repository.TransactionRepository
import com.kienvo.fintechbankingapp.domain.usecase.ObserveTransactionsUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.*
import kotlin.test.*
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Instant

@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
class TransactionsViewModelTest {

    @BeforeTest
    fun setUp(){
        Dispatchers.setMain(
            StandardTestDispatcher()
        )
    }

    @AfterTest
    fun tearDown(){
        Dispatchers.resetMain()
    }

    @Test
    fun `loads transactions and sorts newest first`() = runTest {
        val repository = TestTransactionRepository(
            transactions = testTransactions()
        )

        val viewModel = createViewModel(repository)

        runCurrent()

        assertTrue(
            viewModel.uiState.value.isLoading
        )

        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertNull(state.errorMessage)
        assertEquals(4, state.transactions.size)

        assertEquals(
            listOf(
                "transaction-newest",
                "transaction-income",
                "transaction-food",
                "transaction-oldest"
            ),
            state.transactions.map { transaction ->
                transaction.id
            }
        )
    }

    @Test
    fun `filters income transactions`() = runTest {
        val repository = TestTransactionRepository(
            transactions = testTransactions()
        )

        val viewModel = createViewModel(repository)

        advanceUntilIdle()

        viewModel.onFilterSelected(
            TransactionFilter.INCOME
        )

        val state = viewModel.uiState.value

        assertEquals(
            TransactionFilter.INCOME,
            state.selectedFilter
        )

        assertEquals(
            1,
            state.transactions.size
        )

        assertTrue(
            state.transactions.all { transaction ->
                transaction.type == TransactionType.INCOME
            }
        )
    }

    @Test
    fun `filters expense transactions`() = runTest {
        val repository = TestTransactionRepository(
            transactions = testTransactions()
        )

        val viewModel = createViewModel(repository)

        advanceUntilIdle()

        viewModel.onFilterSelected(
            TransactionFilter.EXPENSE
        )

        val state = viewModel.uiState.value

        assertEquals(
            3,
            state.transactions.size
        )

        assertTrue(
            state.transactions.all { transaction ->
                transaction.type == TransactionType.EXPENSE
            }
        )
    }

    @Test
    fun `searches by title ignoring letter case`() = runTest {
        val repository = TestTransactionRepository(
            transactions = testTransactions()
        )

        val viewModel = createViewModel(repository)

        advanceUntilIdle()

        viewModel.onSearchQueryChanged("coffee")

        val state = viewModel.uiState.value

        assertEquals("coffee", state.searchQuery)
        assertEquals(1, state.transactions.size)
        assertEquals(
            "Highlands Coffee",
            state.transactions.first().title
        )
    }

    @Test
    fun `searches by transaction description`() = runTest {
        val repository = TestTransactionRepository(
            transactions = testTransactions()
        )

        val viewModel = createViewModel(repository)

        advanceUntilIdle()

        viewModel.onSearchQueryChanged("điện")

        val state = viewModel.uiState.value

        assertEquals(1, state.transactions.size)
        assertEquals(
            "EVN",
            state.transactions.first().title
        )
    }

    @Test
    fun `combines search query and selected filter`() = runTest {
        val repository = TestTransactionRepository(
            transactions = testTransactions()
        )

        val viewModel = createViewModel(repository)

        advanceUntilIdle()

        viewModel.onFilterSelected(
            TransactionFilter.EXPENSE
        )

        viewModel.onSearchQueryChanged("lương")

        val state = viewModel.uiState.value

        assertTrue(state.transactions.isEmpty())
    }

    @Test
    fun `shows error and loads data after retry`() = runTest {
        val repository = TestTransactionRepository(
            transactions = testTransactions(),
            failuresRemaining = 1
        )

        val viewModel = createViewModel(repository)

        advanceUntilIdle()

        val errorState = viewModel.uiState.value

        assertFalse(errorState.isLoading)
        assertEquals(true, errorState.errorMessage?.isNotBlank())
        assertTrue(errorState.transactions.isEmpty())

        viewModel.retry()

        advanceUntilIdle()

        val successState = viewModel.uiState.value

        assertFalse(successState.isLoading)
        assertNull(successState.errorMessage)
        assertEquals(
            4,
            successState.transactions.size
        )
    }

    private fun createViewModel(
        repository: TransactionRepository
    ): TransactionsViewModel {
        return TransactionsViewModel(
            observeTransactionsUseCase =
                ObserveTransactionsUseCase(
                    transactionRepository = repository
                )
        )
    }

    private fun testTransactions(): List<Transaction> {
        return listOf(
            createTransaction(
                id = "transaction-oldest",
                title = "Grab",
                description = "Di chuyển",
                type = TransactionType.EXPENSE,
                occurredAt = "2026-07-20T01:00:00Z"
            ),
            createTransaction(
                id = "transaction-food",
                title = "Highlands Coffee",
                description = "Thanh toán đồ uống",
                type = TransactionType.EXPENSE,
                occurredAt = "2026-07-25T01:00:00Z"
            ),
            createTransaction(
                id = "transaction-income",
                title = "Lương tháng 7",
                description = "Công ty Fintech Việt Nam",
                type = TransactionType.INCOME,
                occurredAt = "2026-07-26T01:00:00Z"
            ),
            createTransaction(
                id = "transaction-newest",
                title = "EVN",
                description = "Hóa đơn điện",
                type = TransactionType.EXPENSE,
                occurredAt = "2026-07-27T01:00:00Z"
            )
        )
    }

    private fun createTransaction(
        id: String,
        title: String,
        description: String,
        type: TransactionType,
        occurredAt: String
    ): Transaction {
        return Transaction(
            id = id,
            title = title,
            description = description,
            amount = 100_000L,
            currencyCode = "VND",
            type = type,
            category = TransactionCategory.OTHER,
            status = TransactionStatus.COMPLETED,
            occurredAt = Instant.parse(occurredAt)
        )
    }

    private class TestTransactionRepository(
        private val transactions: List<Transaction>,
        private var failuresRemaining: Int = 0
    ) : TransactionRepository {

        override fun observeTransactions():
                Flow<List<Transaction>> = flow {

            delay(100.milliseconds)

            if (failuresRemaining > 0) {
                failuresRemaining -= 1

                throw IllegalStateException(
                    "Test repository failure"
                )
            }

            emit(transactions)
        }
    }

}















