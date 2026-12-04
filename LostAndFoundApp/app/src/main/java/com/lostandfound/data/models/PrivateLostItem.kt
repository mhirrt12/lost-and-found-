package com.lostandfound.data.models

/**
 * Private information about a lost item.
 * Only the trusted backend should access this data.
 */
data class PrivateLostItem(
    val itemId: String = "",
    val contactEmail: String = "",
    val contactPhone: String = "",

    val answer1: Boolean = false,
    val answer2: Boolean = false,
    val answer3: Boolean = false,
    val answer4: Boolean = false
)
