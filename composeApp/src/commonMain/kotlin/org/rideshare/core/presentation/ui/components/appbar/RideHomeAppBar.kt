package org.rideshare.core.presentation.ui.components.appbar

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import org.rideshare.core.presentation.ui.components.input.InputField
import org.rideshare.core.presentation.ui.theme.BorderWidth
import org.rideshare.core.presentation.ui.theme.FormOutline
import org.rideshare.core.presentation.ui.theme.Radius
import org.rideshare.core.presentation.ui.theme.Sizing
import org.rideshare.core.presentation.ui.theme.Spacing
import rideshare.composeapp.generated.resources.Res
import rideshare.composeapp.generated.resources.filter
import rideshare.composeapp.generated.resources.search

@Composable
fun RideHomeAppBar(
    query: String,
    onQueryChanged: (String) -> Unit,
    onImeSearch: () -> Unit,
    onFilterClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        InputField(
            value = query,
            onValueChange = onQueryChanged,
            placeholder = "Search by city...",
            icon = painterResource(Res.drawable.search),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Search
            ),
            keyboardActions = KeyboardActions(
                onSearch = {
                    onImeSearch()
                }
            ),
            modifier = Modifier.fillMaxWidth().weight(1f)
        )
        Icon(
            painter = painterResource(Res.drawable.filter),
            contentDescription = "Filter Icon",
            tint = Color.Gray,
            modifier = Modifier
                .clickable {
                    onFilterClicked.invoke()
                }
                .padding(start = Spacing.Spacing16)
                .size(Sizing.Size40)
                .border(
                    width = BorderWidth.Border1,
                    color = FormOutline,
                    shape = RoundedCornerShape(Radius.Radius8)
                )
                .padding(Spacing.Spacing12)
        )
    }
}