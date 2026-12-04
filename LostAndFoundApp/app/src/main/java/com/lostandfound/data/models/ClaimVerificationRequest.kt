package com.lostandfound.data.models

/**
 * Request sent from Android to the secure verification backend.
 */
data class ClaimVerificationRequest(
    val itemId: String = "",
    val itemType: String = "", // "FOUND" or "LOST"

    val answer1: Boolean = false,
    val answer2: Boolean = false,
    val answer3: Boolean = false,
    val answer4: Boolean = false
)
