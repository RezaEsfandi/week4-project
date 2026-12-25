package com.mse.expensesplit.data

data class ExpenseErrors(
    val title: String? = null,
    val amount: String? = null,
    val payer: String? = null,
    val participants: String? = null
)

object ExpenseValidator {
    fun validate(
        title: String,
        amountText: String,
        payerId: String?,
        participantIds: List<String>,
        members: List<Member>
    ): ExpenseErrors {
        val amount = amountText.toLongOrNull()
        val amountError = if (amount == null || amount <= 0) "Enter a positive whole-toman amount" else null
        val memberIds = members.map { it.id }.toSet()
        val participantsError = when {
            participantIds.isEmpty() -> "Select at least one participant"
            participantIds.any { it !in memberIds } -> "Participants must be group members"
            else -> null
        }
        return ExpenseErrors(amount = amountError, participants = participantsError)
    }
}