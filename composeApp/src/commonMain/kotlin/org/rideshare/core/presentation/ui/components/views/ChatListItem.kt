package org.rideshare.core.presentation.ui.components.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import coil3.compose.rememberAsyncImagePainter
import org.jetbrains.compose.resources.painterResource
import org.rideshare.chat.domain.ChatData
import org.rideshare.core.presentation.ui.theme.HelperText
import org.rideshare.core.presentation.ui.theme.Sizing
import org.rideshare.core.presentation.ui.theme.Spacing
import org.rideshare.core.presentation.ui.theme.TextBlack
import rideshare.composeapp.generated.resources.Res
import rideshare.composeapp.generated.resources.person

@Composable
fun ChatListItem(
    chat: ChatData,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Spacing.Spacing16, vertical = Spacing.Spacing12),
        verticalAlignment = Alignment.CenterVertically
    ) {
        val painter = if (chat.userImageUrl != null) {
            rememberAsyncImagePainter(chat.userImageUrl)
        } else {
            painterResource(Res.drawable.person)
        }
        Image(
            painter = painter,
            contentDescription = chat.userName,
            modifier = Modifier
                .size(Sizing.Size40)
                .clip(CircleShape),
            contentScale = if (chat.userImageUrl != null) ContentScale.Crop else ContentScale.Fit,
        )
        Column(
            modifier = Modifier
                .padding(start = Spacing.Spacing12)
                .weight(1f)
        ) {
            Text(
                text = chat.userName,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                color = TextBlack,
            )
            Text(
                text = chat.lastMessage,
                style = MaterialTheme.typography.bodySmall,
                color = HelperText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Box(
            modifier = Modifier.padding(start = Spacing.Spacing12)
        ) {
            Text(
                text = chat.time,
                style = MaterialTheme.typography.bodySmall,
                color = HelperText,
            )
        }
    }
}
