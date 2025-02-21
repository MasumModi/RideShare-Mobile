package org.rideshare.core.presentation.ui.components.input
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.OutlinedTextFieldDefaults.contentPadding
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.VisualTransformation
import org.rideshare.core.presentation.ui.theme.FormOutline
import org.rideshare.core.presentation.ui.theme.IconColor
import org.rideshare.core.presentation.ui.theme.Radius
import org.rideshare.core.presentation.ui.theme.Sizing
import org.rideshare.core.presentation.ui.theme.Spacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String = "",
    placeholder: String = "",
    isError: Boolean = false,
    icon: Painter? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions(
        imeAction = ImeAction.Next
    ),
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        if (label.isNotEmpty()) {
            Text(label)
            Spacer(modifier = Modifier.height(Sizing.Size4))
        }
        BasicTextField(
            value = value,
            modifier = Modifier
                .height(Sizing.Size40)
                .fillMaxSize()
                .minimumInteractiveComponentSize(),
            onValueChange = onValueChange,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            singleLine = true,
            maxLines = 1,
            decorationBox = @Composable { innerTextField ->
                OutlinedTextFieldDefaults.DecorationBox(
                    value = value,
                    innerTextField = innerTextField,
                    leadingIcon = icon?.let { { Icon(
                        it, contentDescription = null,
                        tint = IconColor
                    ) } },
                    singleLine = true,
                    placeholder = {
                        if (placeholder.isNotEmpty()) {
                            Text(
                                text = placeholder,
                                color = Color.Gray
                            )
                        }
                    },
                    enabled = true,
                    interactionSource = MutableInteractionSource(),
                    contentPadding = contentPadding(
                        Spacing.Spacing16,
                        Spacing.Spacing4,
                        Spacing.Spacing16,
                        Spacing.Spacing4,
                    ),
                    trailingIcon = {
                        androidx.compose.animation.AnimatedVisibility(
                            visible = value.isNotBlank(),
                        ) {
                            IconButton(
                                onClick = {
                                    onValueChange("")
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Close Icon",
                                    tint = Color.Gray
                                )
                            }
                        }
                    },
                    visualTransformation = VisualTransformation.None,
                    isError = isError,
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = MaterialTheme.colorScheme.background,
                        focusedContainerColor = MaterialTheme.colorScheme.background,
                        unfocusedIndicatorColor = FormOutline,
                        focusedIndicatorColor = MaterialTheme.colorScheme.primary
                    ),
                    container = {
                        OutlinedTextFieldDefaults.Container(
                            enabled = true,
                            isError = isError,
                            colors = TextFieldDefaults.colors(
                                unfocusedContainerColor = MaterialTheme.colorScheme.background,
                                focusedContainerColor = MaterialTheme.colorScheme.background,
                                unfocusedIndicatorColor = FormOutline,
                                focusedIndicatorColor = MaterialTheme.colorScheme.primary
                            ),
                            interactionSource = MutableInteractionSource(),
                            shape = RoundedCornerShape(Radius.Radius8),
                        )
                    }
                )
            }
        )
    }
}
