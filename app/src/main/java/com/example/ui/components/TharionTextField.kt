package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.motion.MotionTokens
import com.example.ui.theme.TharionBorderFocused
import com.example.ui.theme.TharionBorderSubtle
import com.example.ui.theme.TharionError
import com.example.ui.theme.TharionErrorBorder
import com.example.ui.theme.TharionSurface
import com.example.ui.theme.TharionSurfaceElevated
import com.example.ui.theme.TharionTextPlaceholder
import com.example.ui.theme.TharionTextPrimary
import com.example.ui.theme.TharionTextSecondary
import com.example.ui.theme.TharionTypeTokens

/**
 * Custom-styled obsidian input field with animated border focus, restrained error
 * transitions, full accessibility touch targets, and optional password visibility toggle.
 */
@Composable
fun TharionTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    testTag: String,
    modifier: Modifier = Modifier,
    errorText: String? = null,
    isPassword: Boolean = false,
    isPasswordVisible: Boolean = false,
    onTogglePasswordVisibility: (() -> Unit)? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val hasError = errorText != null

    val borderColor by animateColorAsState(
        targetValue = when {
            hasError -> TharionErrorBorder
            isFocused -> TharionBorderFocused
            else -> TharionBorderSubtle
        },
        animationSpec = tween(durationMillis = MotionTokens.INPUT_BORDER_MS),
        label = "input_border_color",
    )

    val containerColor by animateColorAsState(
        targetValue = if (isFocused) TharionSurfaceElevated else TharionSurface,
        animationSpec = tween(durationMillis = MotionTokens.INPUT_BORDER_MS),
        label = "input_container_color",
    )

    val labelColor by animateColorAsState(
        targetValue = when {
            hasError -> TharionError
            isFocused -> TharionTextPrimary
            else -> TharionTextSecondary
        },
        animationSpec = tween(durationMillis = MotionTokens.INPUT_BORDER_MS),
        label = "input_label_color",
    )

    val borderWidth = if (isFocused || hasError) 1.25.dp else 1.dp
    val fieldShape = MaterialTheme.shapes.medium

    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = label,
            style = TharionTypeTokens.InputLabel,
            color = labelColor,
            modifier = Modifier.padding(start = 2.dp, bottom = 8.dp),
        )

        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            textStyle = TharionTypeTokens.InputText.copy(color = TharionTextPrimary),
            cursorBrush = SolidColor(TharionTextPrimary),
            visualTransformation = if (isPassword && !isPasswordVisible) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            interactionSource = interactionSource,
            modifier = Modifier
                .fillMaxWidth()
                .testTag(testTag)
                .semantics {
                    if (errorText != null) {
                        error(errorText)
                    }
                },
            decorationBox = { innerTextField ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 54.dp)
                        .clip(fieldShape)
                        .background(containerColor)
                        .border(width = borderWidth, color = borderColor, shape = fieldShape)
                        .padding(
                            start = 16.dp,
                            end = if (isPassword) 4.dp else 16.dp,
                        ),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(vertical = 15.dp),
                        contentAlignment = Alignment.CenterStart,
                    ) {
                        if (value.isEmpty()) {
                            Text(
                                text = placeholder,
                                style = TharionTypeTokens.InputText,
                                color = TharionTextPlaceholder,
                            )
                        }
                        innerTextField()
                    }

                    if (isPassword && onTogglePasswordVisibility != null) {
                        Spacer(modifier = Modifier.width(4.dp))
                        IconButton(
                            onClick = onTogglePasswordVisibility,
                            modifier = Modifier.testTag("${testTag}_visibility_toggle"),
                        ) {
                            Icon(
                                imageVector = if (isPasswordVisible) {
                                    Icons.Outlined.VisibilityOff
                                } else {
                                    Icons.Outlined.Visibility
                                },
                                contentDescription = stringResource(
                                    if (isPasswordVisible) {
                                        R.string.cd_hide_password
                                    } else {
                                        R.string.cd_show_password
                                    },
                                ),
                                tint = TharionTextSecondary,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                }
            },
        )

        AnimatedVisibility(
            visible = errorText != null,
            enter = fadeIn(tween(MotionTokens.ERROR_REVEAL_MS)) +
                expandVertically(tween(MotionTokens.ERROR_REVEAL_MS)),
            exit = fadeOut(tween(MotionTokens.ERROR_REVEAL_MS)) +
                shrinkVertically(tween(MotionTokens.ERROR_REVEAL_MS)),
        ) {
            Column {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = errorText.orEmpty(),
                    style = TharionTypeTokens.HelperCaption,
                    color = TharionError,
                    modifier = Modifier
                        .padding(start = 2.dp)
                        .testTag("${testTag}_error"),
                )
            }
        }
    }
}
