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

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp

public inline fun <T> LazyListScope.textFieldPreference(
    key: String,
    index: Int,
    count: Int,
    defaultValue: T,
    crossinline title: @Composable (T) -> Unit,
    noinline textToValue: (String) -> T?,
    modifier: Modifier = Modifier.fillMaxWidth(),
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical? = null,
    crossinline rememberState: @Composable () -> MutableState<T> = {
        rememberPreferenceState(key, defaultValue)
    },
    crossinline enabled: (T) -> Boolean = { true },
    noinline icon: @Composable ((T) -> Unit)? = null,
    noinline summary: @Composable ((T) -> Unit)? = null,
    noinline valueToText: (T) -> String = { it.toString() },
    noinline alertDialogConfirmButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogConfirmButton,
    noinline alertDialogDismissButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogDismissButton,
    noinline textField:
        @Composable
        (
            value: TextFieldValue,
            onValueChange: (TextFieldValue) -> Unit,
            onConfirm: () -> Unit,
        ) -> Unit =
        TextFieldPreferenceDefaults.TextField,
) {
    item(key = key, contentType = "TextFieldPreference") {
        val state = rememberState()
        val value by state
        TextFieldPreference(
            shapes = ListItemDefaults.segmentedShapes(index = index, count = count),
            state = state,
            title = { title(value) },
            textToValue = textToValue,
            modifier = modifier,
            colors = colors ?: PreferenceDefaults.colors(),
            contentPadding = contentPadding,
            verticalAlignment = verticalAlignment ?: ListItemDefaults.verticalAlignment(),
            enabled = enabled(value),
            icon = icon?.let { { it(value) } },
            summary = summary?.let { { it(value) } },
            valueToText = valueToText,
            alertDialogConfirmButton = alertDialogConfirmButton,
            alertDialogDismissButton = alertDialogDismissButton,
            textField = textField,
        )
    }
}

public fun <T> LazyListScope.textFieldPreference(
    key: String,
    index: Int,
    count: Int,
    value: T,
    onValueChange: (T) -> Unit,
    title: @Composable () -> Unit,
    textToValue: (String) -> T?,
    modifier: Modifier = Modifier.fillMaxWidth(),
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical? = null,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    valueToText: (T) -> String = { it.toString() },
    alertDialogConfirmButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogConfirmButton,
    alertDialogDismissButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogDismissButton,
    textField:
        @Composable
        (
            value: TextFieldValue,
            onValueChange: (TextFieldValue) -> Unit,
            onConfirm: () -> Unit,
        ) -> Unit =
        TextFieldPreferenceDefaults.TextField,
) {
    item(key = key, contentType = "TextFieldPreference") {
        TextFieldPreference(
            shapes = ListItemDefaults.segmentedShapes(index = index, count = count),
            value = value,
            onValueChange = onValueChange,
            title = title,
            textToValue = textToValue,
            modifier = modifier,
            colors = colors ?: PreferenceDefaults.colors(),
            contentPadding = contentPadding,
            verticalAlignment = verticalAlignment ?: ListItemDefaults.verticalAlignment(),
            enabled = enabled,
            icon = icon,
            summary = summary,
            valueToText = valueToText,
            alertDialogConfirmButton = alertDialogConfirmButton,
            alertDialogDismissButton = alertDialogDismissButton,
            textField = textField,
        )
    }
}

@Composable
public fun <T> TextFieldPreference(
    shapes: ListItemShapes,
    state: MutableState<T>,
    title: @Composable () -> Unit,
    textToValue: (String) -> T?,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    valueToText: (T) -> String = { it.toString() },
    alertDialogConfirmButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogConfirmButton,
    alertDialogDismissButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogDismissButton,
    textField:
        @Composable
        (
            value: TextFieldValue,
            onValueChange: (TextFieldValue) -> Unit,
            onConfirm: () -> Unit,
        ) -> Unit =
        TextFieldPreferenceDefaults.TextField,
) {
    var value by state
    TextFieldPreference(
        shapes = shapes,
        value = value,
        onValueChange = { value = it },
        title = title,
        textToValue = textToValue,
        modifier = modifier,
        colors = colors,
        contentPadding = contentPadding,
        verticalAlignment = verticalAlignment,
        enabled = enabled,
        icon = icon,
        summary = summary,
        valueToText = valueToText,
        alertDialogConfirmButton = alertDialogConfirmButton,
        alertDialogDismissButton = alertDialogDismissButton,
        textField = textField,
    )
}

@Composable
public fun <T> TextFieldPreference(
    shapes: ListItemShapes,
    value: T,
    onValueChange: (T) -> Unit,
    title: @Composable () -> Unit,
    textToValue: (String) -> T?,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    valueToText: (T) -> String = { it.toString() },
    alertDialogConfirmButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogConfirmButton,
    alertDialogDismissButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogDismissButton,
    textField:
        @Composable
        (
            value: TextFieldValue,
            onValueChange: (TextFieldValue) -> Unit,
            onConfirm: () -> Unit,
        ) -> Unit =
        TextFieldPreferenceDefaults.TextField,
) {
    var openDialog by rememberSaveable { mutableStateOf(false) }
    Preference(
        shapes = shapes,
        title = title,
        modifier = modifier,
        colors = colors,
        contentPadding = contentPadding,
        verticalAlignment = verticalAlignment,
        enabled = enabled,
        icon = icon,
        summary = summary,
        onClick = { openDialog = true },
    )
    if (openDialog) {
        var dialogText by
            rememberSaveable(stateSaver = TextFieldValue.Saver) {
                val text = valueToText(value)
                mutableStateOf(TextFieldValue(text, TextRange(text.length)))
            }
        val onConfirm = {
            val dialogValue = textToValue(dialogText.text)
            if (dialogValue != null) {
                onValueChange(dialogValue)
                openDialog = false
            }
        }
        PreferenceAlertDialog(
            onDismissRequest = { openDialog = false },
            confirmButton = { alertDialogConfirmButton(onConfirm) },
            dismissButton = { alertDialogDismissButton { openDialog = false } },
            title = title,
        ) {
            val focusRequester = remember { FocusRequester() }
            Box(
                modifier =
                    Modifier.fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .focusRequester(focusRequester),
            ) {
                textField(dialogText, { dialogText = it }, onConfirm)
            }
            LaunchedEffect(focusRequester) { focusRequester.requestFocus() }
        }
    }
}

public object TextFieldPreferenceDefaults {
    public val TextField:
        @Composable
        (
            value: TextFieldValue,
            onValueChange: (TextFieldValue) -> Unit,
            onConfirm: () -> Unit,
        ) -> Unit =
        { value, onValueChange, onConfirm ->
            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                keyboardActions = KeyboardActions { onConfirm() },
                singleLine = true,
            )
        }
}
