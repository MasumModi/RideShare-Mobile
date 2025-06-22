package org.rideshare.chat.presentation.chats_screen

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.rideshare.chat.domain.ChatData
import org.rideshare.core.presentation.ui.components.views.ChatListItem

@Composable
fun ChatsScreen(
    title: String,
    modifier: Modifier = Modifier
) {
    val dummyChats = listOf(
        ChatData("1", "John Doe", "Hey there!", "08:30"),
        ChatData("2", "Jane Smith", "Are we meeting today?", "Yesterday"),
        ChatData("3", "Alex Johnson", "I'll send the documents soon.", "Mon"),
        ChatData("4", "Emily Clark", "Thanks!", "Sun"),
    )

    val listState = rememberLazyListState()

    LazyColumn(
        modifier = modifier,
        state = listState
    ) {
        items(dummyChats) { chat ->
            ChatListItem(chat)
        }
    }
}
