package com.mse.expensesplit

import com.mse.expensesplit.data.BalanceCalculator
import com.mse.expensesplit.data.Expense
import com.mse.expensesplit.data.Member
import org.junit.Assert.assertEquals
import org.junit.Test

class BalanceCalculatorTest {
    private val sara = Member(id = "sara", name = "Sara")
    private val ali = Member(id = "ali", name = "Ali")
    private val nima = Member(id = "nima", name = "Nima")
    private val members = listOf(sara, ali, nima)

    @Test
    fun calculateNetBalances_noExpenses_returnsZeroForAllMembers() {
        val result = BalanceCalculator.calculateNetBalances(members, emptyList())
        assertEquals(mapOf(sara.id to 0L, ali.id to 0L, nima.id to 0L), result)
    }

    @Test
    fun calculateNetBalances_singleExpense_matchesExpectedShares() {
        val bus = Expense(
            title = "Bus",
            amount = 120_000L,
            paidById = sara.id,
            participantIds = listOf(sara.id, ali.id, nima.id)
        )
        val result = BalanceCalculator.calculateNetBalances(members, listOf(bus))
        assertEquals(mapOf(sara.id to 80_000L, ali.id to -40_000L, nima.id to -40_000L), result)
    }

    @Test
    fun calculateNetBalances_twoExpenses_matchesWeekendScenario() {
        val bus = Expense(
            title = "Bus",
            amount = 120_000L,
            paidById = sara.id,
            participantIds = listOf(sara.id, ali.id, nima.id)
        )
        val snacks = Expense(
            title = "Snacks",
            amount = 90_000L,
            paidById = ali.id,
            participantIds = listOf(sara.id, ali.id, nima.id)
        )
        val result = BalanceCalculator.calculateNetBalances(members, listOf(bus, snacks))
        assertEquals(mapOf(sara.id to 50_000L, ali.id to 20_000L, nima.id to -70_000L), result)
    }

    @Test
    fun calculateNetBalances_withRemainder_sumsToZero() {
        val snack = Expense(
            title = "Tea",
            amount = 100L,
            paidById = sara.id,
            participantIds = listOf(sara.id, ali.id, nima.id)
        )
        val result = BalanceCalculator.calculateNetBalances(members, listOf(snack))
        assertEquals(0L, result.values.sum())
    }
}