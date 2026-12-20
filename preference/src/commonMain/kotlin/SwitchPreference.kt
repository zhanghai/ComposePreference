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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

public inline fun LazyListScope.switchPreference(
    key: String,
    index: Int,
    count: Int,
    defaultValue: Boolean,
    crossinline title: @Composable (Boolean) -> Unit,
    modifier: Modifier = Modifier.fillMaxWidth(),
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical? = null,
    crossinline rememberState: @Composable () -> MutableState<Boolean> = {
        rememberPreferenceState(key, defaultValue)
    },
    crossinline enabled: (Boolean) -> Boolean = { true },
    noinline icon: @Composable ((Boolean) -> Unit)? = null,
    noinline summary: @Composable ((Boolean) -> Unit)? = null,
    noinline thumbContent: @Composable ((Boolean) -> Unit)? = null,
) {
    item(key = key, contentType = "SwitchPreference") {
        val state = rememberState()
        val value by state
        SwitchPreference(
            shapes = ListItemDefaults.segmentedShapes(index = index, count = count),
            state = state,
            title = { title(value) },
            modifier = modifier,
            colors = colors ?: PreferenceDefaults.colors(),
            contentPadding = contentPadding,
            verticalAlignment = verticalAlignment ?: ListItemDefaults.verticalAlignment(),
            enabled = enabled(value),
            icon = icon?.let { { it(value) } },
            summary = summary?.let { { it(value) } },
            thumbContent = thumbContent?.let { { it(value) } },
        )
    }
}

public fun LazyListScope.switchPreference(
    key: String,
    index: Int,
    count: Int,
    value: Boolean,
    onValueChange: (Boolean) -> Unit,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier.fillMaxWidth(),
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical? = null,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    thumbContent: @Composable (() -> Unit)? = null,
) {
    item(key = key, contentType = "SwitchPreference") {
        SwitchPreference(
            shapes = ListItemDefaults.segmentedShapes(index = index, count = count),
            value = value,
            onValueChange = onValueChange,
            title = title,
            modifier = modifier,
            colors = colors ?: PreferenceDefaults.colors(),
            contentPadding = contentPadding,
            verticalAlignment = verticalAlignment ?: ListItemDefaults.verticalAlignment(),
            enabled = enabled,
            icon = icon,
            summary = summary,
            thumbContent = thumbContent,
        )
    }
}

@Composable
public fun SwitchPreference(
    shapes: ListItemShapes,
    state: MutableState<Boolean>,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    thumbContent: @Composable (() -> Unit)? = null,
) {
    var value by state
    SwitchPreference(
        shapes = shapes,
        value = value,
        onValueChange = { value = it },
        title = title,
        modifier = modifier,
        colors = colors,
        contentPadding = contentPadding,
        verticalAlignment = verticalAlignment,
        enabled = enabled,
        icon = icon,
        summary = summary,
        thumbContent = thumbContent,
    )
}

@Composable
public fun SwitchPreference(
    shapes: ListItemShapes,
    value: Boolean,
    onValueChange: (Boolean) -> Unit,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    thumbContent: @Composable (() -> Unit)? = null,
) {
    Preference(
        shapes = shapes,
        checked = value,
        onCheckedChange = onValueChange,
        title = title,
        modifier = modifier,
        colors = colors,
        contentPadding = contentPadding,
        verticalAlignment = verticalAlignment,
        enabled = enabled,
        icon = icon,
        summary = summary,
        widget = {
            Switch(
                checked = value,
                onCheckedChange = null,
                thumbContent = thumbContent,
                enabled = enabled,
            )
        },
    )
}

public object SwitchPreferenceDefaults {
    public val IconThumbContent: @Composable (Boolean) -> Unit = { value ->
        if (value) {
            CheckedIconThumbContent()
        } else {
            UncheckedIconThumbContent()
        }
    }

    public val CheckedOnlyIconThumbContent: @Composable (Boolean) -> Unit = { value ->
        if (value) {
            CheckedIconThumbContent()
        }
    }

    @Composable
    public fun CheckedIconThumbContent() {
        Icon(
            imageVector = Icons.Check,
            contentDescription = null,
            modifier = Modifier.size(SwitchDefaults.IconSize),
        )
    }

    @Composable
    public fun UncheckedIconThumbContent() {
        Icon(
            imageVector = Icons.Close,
            contentDescription = null,
            modifier = Modifier.size(SwitchDefaults.IconSize),
        )
    }
}
