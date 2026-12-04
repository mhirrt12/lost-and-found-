
package com.lostandfound.data.models

/**
 * Response returned by the secure verification backend.
 */
data class ClaimVerificationResponse(
    val success: Boolean = false,
    val message: String = "",
    val claimId: String? = null,
    val contactEmail: String? = null,
    val contactPhone: String? = null
)
