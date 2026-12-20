/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package me.zhanghai.compose.preference

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.plus
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ProvidedValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.takeOrElse
import androidx.compose.ui.window.DialogProperties
import composepreference.preference.generated.resources.Res
import composepreference.preference.generated.resources.cancel
import composepreference.preference.generated.resources.ok
import org.jetbrains.compose.resources.stringResource

// Copied from androidx.compose.material3.AlertDialog, added custom content without padding and
// reduced MICS for buttons.

@Composable
internal fun PreferenceAlertDialog(
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    dismissButton: @Composable (() -> Unit)? = null,
    icon: @Composable (() -> Unit)? = null,
    title: @Composable (() -> Unit)? = null,
    text: @Composable (() -> Unit)? = null,
    shape: Shape = AlertDialogDefaults.shape,
    containerColor: Color = AlertDialogDefaults.containerColor,
    iconContentColor: Color = AlertDialogDefaults.iconContentColor,
    titleContentColor: Color = AlertDialogDefaults.titleContentColor,
    textContentColor: Color = AlertDialogDefaults.textContentColor,
    tonalElevation: Dp = AlertDialogDefaults.TonalElevation,
    properties: DialogProperties = DialogProperties(),
    content: @Composable () -> Unit,
) {
    BasicAlertDialog(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        properties = properties,
    ) {
        AlertDialogContent(
            buttons = {
                val buttonPaddingFromMICS =
                    LocalMinimumInteractiveComponentSize.current.takeOrElse { 0.dp } -
                        ButtonDefaults.MinHeight
                AlertDialogFlowRow(
                    mainAxisSpacing = ButtonsMainAxisSpacing,
                    crossAxisSpacing =
                        (ButtonsCrossAxisSpacing - buttonPaddingFromMICS).coerceIn(
                            0.dp,
                            ButtonsCrossAxisSpacing,
                        ),
                ) {
                    confirmButton()
                    dismissButton?.invoke()
                }
            },
            icon = icon,
            title = title,
            text = text,
            shape = shape,
            containerColor = containerColor,
            tonalElevation = tonalElevation,
            // Note that a button content color is provided here from the dialog's token, but in
            // most cases, TextButtons should be used for dismiss and confirm buttons. TextButtons
            // will not consume this provided content color value, and will used their own defined
            // or default colors.
            buttonContentColor = DialogTokenValues.ActionLabelTextColor,
            iconContentColor = iconContentColor,
            titleContentColor = titleContentColor,
            textContentColor = textContentColor,
            content = content,
        )
    }
}

@Composable
private fun AlertDialogContent(
    buttons: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    icon: (@Composable () -> Unit)?,
    title: (@Composable () -> Unit)?,
    text: @Composable (() -> Unit)?,
    shape: Shape,
    containerColor: Color,
    tonalElevation: Dp,
    buttonContentColor: Color,
    iconContentColor: Color,
    titleContentColor: Color,
    textContentColor: Color,
    content: @Composable () -> Unit,
) {
    Surface(
        modifier = modifier,
        shape = shape,
        color = containerColor,
        tonalElevation = tonalElevation,
    ) {
        Column {
            icon?.let {
                CompositionLocalProvider(LocalContentColor provides iconContentColor) {
                    Box(
                        Modifier.padding(DialogPadding.copy(bottom = 0.dp) + IconPadding)
                            .align(Alignment.CenterHorizontally),
                    ) {
                        icon()
                    }
                }
            }
            title?.let {
                val textStyle = DialogTokenValues.HeadlineFont
                ProvideContentColorTextStyle(
                    contentColor = titleContentColor,
                    textStyle = textStyle,
                ) {
                    Box(
                        // Align the title to the center when an icon is present.
                        Modifier.padding(
                                DialogPadding.let {
                                    if (icon == null) {
                                        it.copy(bottom = 0.dp)
                                    } else {
                                        it.copy(vertical = 0.dp)
                                    }
                                } + TitlePadding,
                            )
                            .align(
                                if (icon == null) {
                                    Alignment.Start
                                } else {
                                    Alignment.CenterHorizontally
                                },
                            ),
                    ) {
                        title()
                    }
                }
            }
            text?.let {
                val textStyle = DialogTokenValues.SupportingTextFont
                ProvideContentColorTextStyle(
                    contentColor = textContentColor,
                    textStyle = textStyle,
                ) {
                    Box(
                        Modifier.padding(
                                DialogPadding.let {
                                    if (icon == null && title == null) {
                                        it.copy(bottom = 0.dp)
                                    } else {
                                        it.copy(vertical = 0.dp)
                                    }
                                } + TextPadding,
                            )
                            .align(Alignment.Start),
                    ) {
                        text()
                    }
                }
            }
            Box(Modifier.weight(weight = 1f, fill = false).align(Alignment.Start)) {
                content()
            }
            Box(
                modifier =
                    Modifier.padding(DialogPadding.copy(top = 0.dp) + ButtonPadding)
                        .align(Alignment.End),
            ) {
                val textStyle = DialogTokenValues.ActionLabelTextFont
                val mics =
                    (LocalMinimumInteractiveComponentSize.current.takeOrElse { 0.dp } -
                            ButtonPadding.calculateTopPadding() -
                            DialogPadding.calculateBottomPadding())
                        .coerceAtLeast(0.dp)
                ProvideContentColorTextStyle(
                    contentColor = buttonContentColor,
                    textStyle = textStyle,
                    LocalMinimumInteractiveComponentSize provides mics,
                    content = buttons,
                )
            }
        }
    }
}

@Composable
private fun AlertDialogFlowRow(
    mainAxisSpacing: Dp,
    crossAxisSpacing: Dp,
    content: @Composable () -> Unit,
) {
    val originalLayoutDirection = LocalLayoutDirection.current
    // The confirm button comes BEFORE the dismiss button when stacked vertically,
    // but AFTER the dismiss button when stacked horizontally.
    CompositionLocalProvider(LocalLayoutDirection provides originalLayoutDirection.flip()) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(mainAxisSpacing),
            verticalArrangement = Arrangement.spacedBy(crossAxisSpacing),
        ) {
            CompositionLocalProvider(
                LocalLayoutDirection provides originalLayoutDirection,
                content = content,
            )
        }
    }
}

private fun LayoutDirection.flip(): LayoutDirection =
    when (this) {
        LayoutDirection.Ltr -> LayoutDirection.Rtl
        LayoutDirection.Rtl -> LayoutDirection.Ltr
    }

private val ButtonsMainAxisSpacing
    get() = 8.dp
private val ButtonsCrossAxisSpacing
    get() = 8.dp

private val IconPadding = PaddingValues(bottom = 16.dp)
private val TitlePadding = PaddingValues(bottom = 16.dp)

private val DialogPadding = PaddingValues(all = 24.dp)
private val TextPadding = PaddingValues(bottom = 24.dp)
private val ButtonPadding = PaddingValues(top = 24.dp)

private object DialogTokenValues {
    inline val ActionLabelTextColor: Color
        @Composable get() = MaterialTheme.colorScheme.primary

    inline val ActionLabelTextFont: TextStyle
        @Composable get() = MaterialTheme.typography.labelLarge

    inline val HeadlineFont: TextStyle
        @Composable get() = MaterialTheme.typography.headlineSmall

    inline val SupportingTextFont: TextStyle
        @Composable get() = MaterialTheme.typography.bodyMedium
}

@Composable
private fun ProvideContentColorTextStyle(
    contentColor: Color,
    textStyle: TextStyle,
    content: @Composable () -> Unit,
) {
    val mergedStyle = LocalTextStyle.current.merge(textStyle)
    CompositionLocalProvider(
        LocalContentColor provides contentColor,
        LocalTextStyle provides mergedStyle,
        content = content,
    )
}

@Composable
private fun ProvideContentColorTextStyle(
    contentColor: Color,
    textStyle: TextStyle,
    vararg otherValues: ProvidedValue<*>,
    content: @Composable () -> Unit,
) {
    val mergedStyle = LocalTextStyle.current.merge(textStyle)
    CompositionLocalProvider(
        LocalContentColor provides contentColor,
        LocalTextStyle provides mergedStyle,
        *otherValues,
        content = content,
    )
}

public object PreferenceAlertDialogDefaults {
    public val AlertDialogConfirmButton: @Composable (() -> Unit) -> Unit = { onClick ->
        TextButton(onClick = onClick) {
            Text(text = stringResource(Res.string.ok))
        }
    }

    public val AlertDialogFilledConfirmButton: @Composable (() -> Unit) -> Unit = { onClick ->
        Button(onClick = onClick) {
            Text(text = stringResource(Res.string.ok))
        }
    }

    public val AlertDialogDismissButton: @Composable (() -> Unit) -> Unit = { onClick ->
        TextButton(onClick = onClick) {
            Text(text = stringResource(Res.string.cancel))
        }
    }

    public val AlertDialogOutlinedDismissButton: @Composable (() -> Unit) -> Unit = { onClick ->
        OutlinedButton(onClick = onClick) {
            Text(text = stringResource(Res.string.cancel))
        }
    }
}
