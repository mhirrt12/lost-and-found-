
package com.lostandfound.data.models
/**
 * Public information about a lost item.
 */
data class PublicLostItem(
    val id: String = "",
    val reporterId: String = "",
    val itemName: String = "",
    val category: String = "",
    val generalDescription: String = "",
    val locationLost: String = "",
    val dateLost: Long = 0L,
    val imageUrl: String? = null,

    // Public verification questions only.
    val question1: String = "",
    val question2: String = "",
    val question3: String = "",
    val question4: String = "",

    val status: SimpleItemStatus = SimpleItemStatus.ACTIVE,
    val createdAt: Long = 0L
)
