package com.mse.expensesplit

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mse.expensesplit.data.Expense
import com.mse.expensesplit.data.GroupStore
import com.mse.expensesplit.ui.screens.GroupScreen
import com.mse.expensesplit.ui.theme.ExpenseSplitTheme
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RemoveExpenseUiTest {

    @get:Rule
    val rule = createComposeRule()

    @Before
    fun setUp() {
        GroupStore.clear()
    }

    @Test
    fun removeExpense_removesRowAndResetsReceipt() {
        val group = GroupStore.createGroup("Trip")
        val sara = GroupStore.addMember(group.id, "Sara")
        val taxi = Expense(
            title = "Taxi",
            amount = 90_000L,
            paidById = sara.id,
            participantIds = listOf(sara.id)
        )
        GroupStore.addExpense(group.id, taxi)

        rule.setContent {
            ExpenseSplitTheme { GroupScreen(group.id) }
        }

        rule.onNodeWithTag("removeExpense_${taxi.id}").performScrollTo().performClick()

        rule.onNodeWithTag("receiptEmpty").performScrollTo().assertIsDisplayed()
        assertTrue(GroupStore.groupById(group.id)!!.expenses.isEmpty())
    }
}