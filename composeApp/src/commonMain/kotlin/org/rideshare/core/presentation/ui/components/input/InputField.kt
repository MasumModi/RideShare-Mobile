package org.rideshare.core.presentation.ui.components.input
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.OutlinedTextFieldDefaults.contentPadding
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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
    readOnly: Boolean = false,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    
    Column(
        modifier = modifier
    ) {
        if (label.isNotEmpty()) {
            Text(label)
            Spacer(modifier = Modifier.height(Sizing.Size4))
        }
        
        if (readOnly && onClick != null) {
            // Use a simple clickable Box that looks like a text field
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(Sizing.Size56) // Standard text field height
                    .clickable { onClick() }
            ) {
                // Create a fake text field appearance using DecorationBox
                OutlinedTextFieldDefaults.DecorationBox(
                    value = value,
                    innerTextField = {
                        Text(
                            text = if (value.isEmpty() && placeholder.isNotEmpty()) placeholder else value,
                            color = if (value.isEmpty() && placeholder.isNotEmpty()) Color.Gray else MaterialTheme.colorScheme.onSurface,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    },
                    leadingIcon = icon?.let { { 
                        Icon(
                            it, 
                            contentDescription = null,
                            tint = IconColor
                        ) 
                    } },
                    singleLine = true,
                    placeholder = null, // We handle placeholder in innerTextField
                    enabled = true,
                    interactionSource = interactionSource,
                    contentPadding = contentPadding(
                        Spacing.Spacing16,
                        Spacing.Spacing12,
                        Spacing.Spacing16,
                        Spacing.Spacing12,
                    ),
                    trailingIcon = null, // No clear button for read-only fields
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
                            interactionSource = interactionSource,
                            shape = RoundedCornerShape(Radius.Radius8),
                        )
                    }
                )
            }
        } else {
            // Use BasicTextField for regular editable fields
            BasicTextField(
                value = value,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(Sizing.Size56)
                    .minimumInteractiveComponentSize(),
                onValueChange = onValueChange,
                keyboardOptions = keyboardOptions,
                keyboardActions = keyboardActions,
                singleLine = true,
                maxLines = 1,
                readOnly = readOnly,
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
                        interactionSource = interactionSource,
                        contentPadding = contentPadding(
                            Spacing.Spacing16,
                            Spacing.Spacing12,
                            Spacing.Spacing16,
                            Spacing.Spacing12,
                        ),
                        trailingIcon = {
                            androidx.compose.animation.AnimatedVisibility(
                                visible = value.isNotBlank() && !readOnly,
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
                                interactionSource = interactionSource,
                                shape = RoundedCornerShape(Radius.Radius8),
                            )
                        }
                    )
                }
            )
        }
    }
}
