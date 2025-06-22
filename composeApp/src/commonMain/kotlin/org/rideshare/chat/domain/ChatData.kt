package org.rideshare.chat.domain

/**
 * Simple representation of a chat conversation.
 */
data class ChatData(
    val id: String,
    val userName: String,
    val lastMessage: String,
    val time: String,
    val userImageUrl: String? = null,
)
