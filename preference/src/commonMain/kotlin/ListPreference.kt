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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenuGroup
import androidx.compose.material3.DropdownMenuPopup
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.SelectableDropdownMenuItem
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
import androidx.compose.ui.util.fastForEachIndexed

public enum class ListPreferenceType {
    ALERT_DIALOG,
    DROPDOWN_MENU,
}

public inline fun <T> LazyListScope.listPreference(
    key: String,
    index: Int,
    count: Int,
    defaultValue: T,
    values: List<T>,
    crossinline title: @Composable (T) -> Unit,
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
    type: ListPreferenceType = ListPreferenceType.ALERT_DIALOG,
    noinline valueToText: @Composable (T) -> AnnotatedString = { AnnotatedString(it.toString()) },
    noinline alertDialogDismissButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogDismissButton,
    noinline item:
        @Composable
        (index: Int, count: Int, value: T, currentValue: T, onClick: () -> Unit) -> Unit =
        ListPreferenceDefaults.item(type, valueToText),
) {
    item(key = key, contentType = "ListPreference") {
        val state = rememberState()
        val value by state
        ListPreference(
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
            type = type,
            valueToText = valueToText,
            alertDialogDismissButton = alertDialogDismissButton,
            item = item,
        )
    }
}

public fun <T> LazyListScope.listPreference(
    key: String,
    index: Int,
    count: Int,
    value: T,
    onValueChange: (T) -> Unit,
    values: List<T>,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier.fillMaxWidth(),
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical? = null,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    type: ListPreferenceType = ListPreferenceType.ALERT_DIALOG,
    valueToText: @Composable (T) -> AnnotatedString = { AnnotatedString(it.toString()) },
    alertDialogDismissButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogDismissButton,
    item:
        @Composable
        (index: Int, count: Int, value: T, currentValue: T, onClick: () -> Unit) -> Unit =
        ListPreferenceDefaults.item(type, valueToText),
) {
    item(key = key, contentType = "ListPreference") {
        ListPreference(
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
            type = type,
            valueToText = valueToText,
            alertDialogDismissButton = alertDialogDismissButton,
            item = item,
        )
    }
}

@Composable
public fun <T> ListPreference(
    shapes: ListItemShapes,
    state: MutableState<T>,
    values: List<T>,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    type: ListPreferenceType = ListPreferenceType.ALERT_DIALOG,
    valueToText: @Composable (T) -> AnnotatedString = { AnnotatedString(it.toString()) },
    alertDialogDismissButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogDismissButton,
    item:
        @Composable
        (index: Int, count: Int, value: T, currentValue: T, onClick: () -> Unit) -> Unit =
        ListPreferenceDefaults.item(type, valueToText),
) {
    var value by state
    ListPreference(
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
        type = type,
        valueToText = valueToText,
        alertDialogDismissButton = alertDialogDismissButton,
        item = item,
    )
}

@Composable
public fun <T> ListPreference(
    shapes: ListItemShapes,
    value: T,
    onValueChange: (T) -> Unit,
    values: List<T>,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    type: ListPreferenceType = ListPreferenceType.ALERT_DIALOG,
    valueToText: @Composable (T) -> AnnotatedString = { AnnotatedString(it.toString()) },
    alertDialogDismissButton: @Composable (onClick: () -> Unit) -> Unit =
        PreferenceAlertDialogDefaults.AlertDialogDismissButton,
    item:
        @Composable
        (index: Int, count: Int, value: T, currentValue: T, onClick: () -> Unit) -> Unit =
        ListPreferenceDefaults.item(type, valueToText),
) {
    var openSelector by rememberSaveable { mutableStateOf(false) }
    // Put DropdownMenu before Preference so that it can anchor to the right position.
    if (openSelector) {
        when (type) {
            ListPreferenceType.ALERT_DIALOG -> {
                PreferenceAlertDialog(
                    onDismissRequest = { openSelector = false },
                    confirmButton = {},
                    dismissButton = { alertDialogDismissButton { openSelector = false } },
                    title = title,
                ) {
                    val lazyListState = rememberLazyListState()
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth().verticalScrollIndicators(lazyListState),
                        state = lazyListState,
                    ) {
                        itemsIndexed(values) { index, itemValue ->
                            item(index, values.size, itemValue, value) {
                                onValueChange(itemValue)
                                openSelector = false
                            }
                        }
                    }
                }
            }
            ListPreferenceType.DROPDOWN_MENU -> {
                Box(
                    modifier =
                        Modifier.fillMaxWidth()
                            .padding(ListItemDefaults.ContentPadding.copy(vertical = 0.dp)),
                ) {
                    DropdownMenuPopup(
                        expanded = openSelector,
                        onDismissRequest = { openSelector = false },
                    ) {
                        DropdownMenuGroup(
                            shapes = MenuDefaults.groupShape(index = 0, count = 1),
                            modifier = Modifier.verticalScroll(rememberScrollState()),
                        ) {
                            values.fastForEachIndexed { index, itemValue ->
                                item(index, values.size, itemValue, value) {
                                    onValueChange(itemValue)
                                    openSelector = false
                                }
                            }
                        }
                    }
                }
            }
        }
    }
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
        onClick = { openSelector = true },
    )
}

public object ListPreferenceDefaults {
    @PublishedApi
    internal fun <T> item(
        type: ListPreferenceType,
        valueToText: @Composable (T) -> AnnotatedString,
    ): @Composable
    (index: Int, count: Int, value: T, currentValue: T, onClick: () -> Unit) -> Unit =
        when (type) {
            ListPreferenceType.ALERT_DIALOG -> {
                { index, count, value, currentValue, onClick ->
                    DialogItem(index, count, value, currentValue, valueToText, onClick)
                }
            }
            ListPreferenceType.DROPDOWN_MENU -> {
                { index, count, value, currentValue, onClick ->
                    DropdownMenuItem(index, count, value, currentValue, valueToText, onClick)
                }
            }
        }

    @Composable
    public fun <T> DialogItem(
        index: Int,
        count: Int,
        value: T,
        currentValue: T,
        valueToText: @Composable (T) -> AnnotatedString,
        onClick: () -> Unit,
    ) {
        val selected = value == currentValue
        ListItem(
            selected = selected,
            onClick = onClick,
            leadingContent = {
                RadioButton(
                    selected = selected,
                    onClick = null,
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

    @Composable
    public fun <T> DropdownMenuItem(
        index: Int,
        count: Int,
        value: T,
        currentValue: T,
        valueToText: @Composable (T) -> AnnotatedString,
        onClick: () -> Unit,
    ) {
        val selected = value == currentValue
        SelectableDropdownMenuItem(
            selected = selected,
            onClick = onClick,
            text = { Text(text = valueToText(value)) },
            shapes = MenuDefaults.itemShape(index = index, count = count),
            selectedLeadingIcon =
                if (selected) {
                    {
                        Icon(
                            imageVector = Icons.Check,
                            contentDescription = null,
                            modifier = Modifier.size(MenuDefaults.LeadingIconSize),
                        )
                    }
                } else {
                    null
                },
        )
    }
}
