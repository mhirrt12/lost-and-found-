
package com.lostandfound.data.models

/**
 * Private information about an item.
 * This data must only be accessed by the trusted backend.
 */
data class PrivateFoundItem(
    val itemId: String = "",
    val contactEmail: String = "",
    val contactPhone: String = "",

    // Correct answers must never be exposed to claimants.
    val answer1: Boolean = false,
    val answer2: Boolean = false,
    val answer3: Boolean = false,
    val answer4: Boolean = false
)
