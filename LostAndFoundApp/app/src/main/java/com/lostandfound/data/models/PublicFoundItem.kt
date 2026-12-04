package com.lostandfound.data.models
/**
 * Public information about a found item.
 * Does not contain contact details or correct answers.
 */
data class PublicFoundItem(
    val id: String = "",
    val reporterId: String = "",
    val itemName: String = "",
    val category: String = "",
    val generalDescription: String = "",
    val locationFound: String = "",
    val dateFound: Long = 0L,
    val imageUrl: String? = null,

    // Questions are public; their correct answers are private.
    val question1: String = "",
    val question2: String = "",
    val question3: String = "",
    val question4: String = "",

    val status: SimpleItemStatus = SimpleItemStatus.ACTIVE,
    val createdAt: Long = 0L
)
