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

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp

public inline fun <T> LazyListScope.multiSelectListPreference(
    key: String,
    index: Int,
    count: Int,
    defaultValue: Set<T>,
    values: List<T>,
    crossinline title: @Composable (Set<T>) -> Unit,
    modifier: Modifier = Modifier.fillMaxWidth(),
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical? = null,
    crossinline rememberState: @Composable () -> MutableState<Set<T>> = {
        rememberPreferenceState(key, defaultValue)
    },
    crossinline enabled: (Set<T>) -> Boolean = { true },
    noinline icon: @Composable ((Set<T>) -> Unit)? = null,
    noinline summary: @Composable ((Set<T>) -> Unit)? = null,
    noinline valueToText: @Composable (T) -> AnnotatedString = { AnnotatedString(it.toString()) },
    noinline alertDialogConfirmButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogConfirmButton,
    noinline alertDialogDismissButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogDismissButton,
    noinline item:
        @Composable
        (value: T, currentValues: Set<T>, onToggle: (Boolean) -> Unit) -> Unit =
        MultiSelectListPreferenceDefaults.item(valueToText),
) {
    item(key = key, contentType = "MultiSelectListPreference") {
        val state = rememberState()
        val value by state
        MultiSelectListPreference(
            shapes = ListItemDefaults.segmentedShapes(index = index, count = count),
            state = state,
            values = values,
            title = { title(value) },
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
            item = item,
        )
    }
}

public fun <T> LazyListScope.multiSelectListPreference(
    key: String,
    index: Int,
    count: Int,
    value: Set<T>,
    onValueChange: (Set<T>) -> Unit,
    values: List<T>,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier.fillMaxWidth(),
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical? = null,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    valueToText: @Composable (T) -> AnnotatedString = { AnnotatedString(it.toString()) },
    alertDialogConfirmButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogConfirmButton,
    alertDialogDismissButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogDismissButton,
    item: @Composable (value: T, currentValues: Set<T>, onToggle: (Boolean) -> Unit) -> Unit =
        MultiSelectListPreferenceDefaults.item(valueToText),
) {
    item(key = key, contentType = "MultiSelectListPreference") {
        MultiSelectListPreference(
            shapes = ListItemDefaults.segmentedShapes(index = index, count = count),
            value = value,
            onValueChange = onValueChange,
            values = values,
            title = title,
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
            item = item,
        )
    }
}

@Composable
public fun <T> MultiSelectListPreference(
    shapes: ListItemShapes,
    state: MutableState<Set<T>>,
    values: List<T>,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    valueToText: @Composable (T) -> AnnotatedString = { AnnotatedString(it.toString()) },
    alertDialogConfirmButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogConfirmButton,
    alertDialogDismissButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogDismissButton,
    item: @Composable (value: T, currentValues: Set<T>, onToggle: (Boolean) -> Unit) -> Unit =
        MultiSelectListPreferenceDefaults.item(valueToText),
) {
    var value by state
    MultiSelectListPreference(
        shapes = shapes,
        value = value,
        onValueChange = { value = it },
        values = values,
        title = title,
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
        item = item,
    )
}

@Composable
public fun <T> MultiSelectListPreference(
    shapes: ListItemShapes,
    value: Set<T>,
    onValueChange: (Set<T>) -> Unit,
    values: List<T>,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    valueToText: @Composable (T) -> AnnotatedString = { AnnotatedString(it.toString()) },
    alertDialogConfirmButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogConfirmButton,
    alertDialogDismissButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogDismissButton,
    item: @Composable (value: T, currentValues: Set<T>, onToggle: (Boolean) -> Unit) -> Unit =
        MultiSelectListPreferenceDefaults.item(valueToText),
) {
    var openDialog by rememberSaveable { mutableStateOf(false) }
    SegmentedListItem(
        onClick = { openDialog = true },
        shapes = shapes,
        modifier = modifier,
        colors = colors,
        contentPadding = contentPadding,
        verticalAlignment = verticalAlignment,
        enabled = enabled,
        leadingContent = icon,
        supportingContent = summary,
        content = title,
    )
    if (openDialog) {
        var dialogValue by rememberSaveable { mutableStateOf(value) }
        PreferenceAlertDialog(
            onDismissRequest = { openDialog = false },
            confirmButton = {
                alertDialogConfirmButton {
                    onValueChange(dialogValue)
                    openDialog = false
                }
            },
            dismissButton = {
                alertDialogDismissButton { openDialog = false }
            },
            title = title,
        ) {
            val lazyListState = rememberLazyListState()
            LazyColumn(
                modifier = Modifier.fillMaxWidth().verticalScrollIndicators(lazyListState),
                state = lazyListState,
            ) {
                items(values) { itemValue ->
                    item(itemValue, dialogValue) {
                        dialogValue = if (it) dialogValue + itemValue else dialogValue - itemValue
                    }
                }
            }
        }
    }
}

public object MultiSelectListPreferenceDefaults {
    @PublishedApi
    internal fun <T> item(
        valueToText: @Composable (T) -> AnnotatedString,
    ): @Composable (value: T, currentValues: Set<T>, onToggle: (Boolean) -> Unit) -> Unit =
        { value, currentValues, onToggle ->
            Item(value, currentValues, valueToText, onToggle)
        }

    @Composable
    public fun <T> Item(
        value: T,
        currentValues: Set<T>,
        valueToText: @Composable (T) -> AnnotatedString,
        onToggle: (Boolean) -> Unit,
    ) {
        val checked = value in currentValues
        ListItem(
            checked = checked,
            onCheckedChange = onToggle,
            leadingContent = {
                Checkbox(
                    checked = checked,
                    onCheckedChange = null,
                    modifier = Modifier.padding(end = 8.dp),
                )
            },
            shapes = ListItemDefaults.shapes().withoutSelected(),
            colors = ListItemDefaults.colors(containerColor = Color.Transparent).withoutSelected(),
            contentPadding = ListItemDefaults.ContentPadding.copy(horizontal = 24.dp),
        ) {
            Text(text = valueToText(value))
        }
    }
}
