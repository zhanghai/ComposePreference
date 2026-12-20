/*
 * Copyright 2026 Google LLC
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
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Switch
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

public inline fun LazyListScope.mainSwitchPreference(
    key: String,
    defaultValue: Boolean,
    crossinline title: @Composable (Boolean) -> Unit,
    modifier: Modifier = Modifier.fillMaxWidth(),
    shapes: ListItemShapes? = null,
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = MainSwitchPreferenceDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    crossinline rememberState: @Composable () -> MutableState<Boolean> = {
        rememberPreferenceState(key, defaultValue)
    },
    crossinline enabled: (Boolean) -> Boolean = { true },
    noinline icon: @Composable ((Boolean) -> Unit)? = null,
    noinline summary: @Composable ((Boolean) -> Unit)? = null,
    noinline thumbContent: @Composable ((Boolean) -> Unit)? = null,
) {
    item(key = key, contentType = "MainSwitchPreference") {
        val state = rememberState()
        val value by state
        MainSwitchPreference(
            state = state,
            title = { title(value) },
            modifier = modifier,
            shapes = shapes ?: MainSwitchPreferenceDefaults.shapes(),
            colors = colors ?: MainSwitchPreferenceDefaults.colors(),
            contentPadding = contentPadding,
            verticalAlignment = verticalAlignment,
            enabled = enabled(value),
            icon = icon?.let { { it(value) } },
            summary = summary?.let { { it(value) } },
            thumbContent = thumbContent?.let { { it(value) } },
        )
    }
}

public fun LazyListScope.mainSwitchPreference(
    key: String,
    value: Boolean,
    onValueChange: (Boolean) -> Unit,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier.fillMaxWidth(),
    shapes: ListItemShapes? = null,
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = MainSwitchPreferenceDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    thumbContent: @Composable (() -> Unit)? = null,
) {
    item(key = key, contentType = "MainSwitchPreference") {
        MainSwitchPreference(
            value = value,
            onValueChange = onValueChange,
            title = title,
            modifier = modifier,
            shapes = shapes ?: MainSwitchPreferenceDefaults.shapes(),
            colors = colors ?: MainSwitchPreferenceDefaults.colors(),
            contentPadding = contentPadding,
            verticalAlignment = verticalAlignment,
            enabled = enabled,
            icon = icon,
            summary = summary,
            thumbContent = thumbContent,
        )
    }
}

@Composable
public fun MainSwitchPreference(
    state: MutableState<Boolean>,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    shapes: ListItemShapes = MainSwitchPreferenceDefaults.shapes(),
    colors: ListItemColors = MainSwitchPreferenceDefaults.colors(),
    contentPadding: PaddingValues = MainSwitchPreferenceDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    thumbContent: @Composable (() -> Unit)? = null,
) {
    var value by state
    MainSwitchPreference(
        value = value,
        onValueChange = { value = it },
        title = title,
        modifier = modifier,
        shapes = shapes,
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
public fun MainSwitchPreference(
    value: Boolean,
    onValueChange: (Boolean) -> Unit,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    shapes: ListItemShapes = MainSwitchPreferenceDefaults.shapes(),
    colors: ListItemColors = MainSwitchPreferenceDefaults.colors(),
    contentPadding: PaddingValues = MainSwitchPreferenceDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    thumbContent: @Composable (() -> Unit)? = null,
) {
    Preference(
        shapes = shapes,
        checked = value,
        onCheckedChange = onValueChange,
        title = {
            ProvideTextStyle(
                value = MaterialTheme.typography.titleMediumEmphasized,
                content = title,
            )
        },
        modifier = modifier,
        colors = colors,
        contentPadding = contentPadding,
        verticalAlignment = verticalAlignment,
        enabled = enabled,
        icon = icon,
        summary =
            summary?.let {
                { ProvideTextStyle(value = MaterialTheme.typography.labelMedium, content = it) }
            },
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

public object MainSwitchPreferenceDefaults {
    @Composable
    public fun shapes(): ListItemShapes =
        ListItemDefaults.shapes(shape = RoundedCornerShape(42.dp)).withoutSelected()

    @Composable
    public fun colors(): ListItemColors {
        val containerColor = MaterialTheme.colorScheme.primaryContainer
        val contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        return ListItemColors(
            containerColor = containerColor,
            contentColor = contentColor,
            leadingContentColor = contentColor,
            trailingContentColor = contentColor,
            overlineContentColor = contentColor,
            supportingContentColor = contentColor,
            disabledContainerColor = containerColor,
            disabledContentColor = contentColor,
            disabledLeadingContentColor = contentColor,
            disabledTrailingContentColor = contentColor,
            disabledOverlineContentColor = contentColor,
            disabledSupportingContentColor = contentColor,
            selectedContainerColor = containerColor,
            selectedContentColor = contentColor,
            selectedLeadingContentColor = contentColor,
            selectedTrailingContentColor = contentColor,
            selectedOverlineContentColor = contentColor,
            selectedSupportingContentColor = contentColor,
            draggedContainerColor = containerColor,
            draggedContentColor = contentColor,
            draggedLeadingContentColor = contentColor,
            draggedTrailingContentColor = contentColor,
            draggedOverlineContentColor = contentColor,
            draggedSupportingContentColor = contentColor,
        )
    }

    public val ContentPadding: PaddingValues =
        PaddingValues(start = 32.dp, top = 16.dp, end = 20.dp, bottom = 16.dp)
}
