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
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedListItem
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

public fun LazyListScope.preference(
    key: String,
    index: Int,
    count: Int,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier.fillMaxWidth(),
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical? = null,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    widget: @Composable (() -> Unit)? = null,
    onClick: (() -> Unit)? = null,
) {
    item(key = key, contentType = "Preference") {
        Preference(
            shapes = ListItemDefaults.segmentedShapes(index = index, count = count),
            title = title,
            modifier = modifier,
            colors = colors ?: PreferenceDefaults.colors(),
            contentPadding = contentPadding,
            verticalAlignment = verticalAlignment ?: ListItemDefaults.verticalAlignment(),
            enabled = enabled,
            icon = icon,
            summary = summary,
            widget = widget,
            onClick = onClick,
        )
    }
}

@Composable
public fun Preference(
    shapes: ListItemShapes,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    widget: @Composable (() -> Unit)? = null,
    onClick: (() -> Unit)? = null,
) {
    if (onClick != null) {
        SegmentedListItem(
            onClick = onClick,
            shapes = shapes.withoutSelected(),
            modifier = modifier,
            enabled = enabled,
            leadingContent = preferenceContent(icon),
            trailingContent = preferenceContent(widget),
            supportingContent = summary,
            verticalAlignment = verticalAlignment,
            colors = colors.withoutSelected(),
            contentPadding = contentPadding,
            content = title,
        )
    } else {
        SegmentedListItem(
            shapes = shapes.withoutSelected(),
            modifier = modifier,
            enabled = enabled,
            leadingContent = preferenceContent(icon),
            trailingContent = preferenceContent(widget),
            supportingContent = summary,
            verticalAlignment = verticalAlignment,
            colors = colors.withoutSelected(),
            contentPadding = contentPadding,
            content = title,
        )
    }
}

@Composable
public fun Preference(
    shapes: ListItemShapes,
    selected: Boolean,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    widget: @Composable (() -> Unit)? = null,
    onClick: () -> Unit,
) {
    SegmentedListItem(
        selected = selected,
        onClick = onClick,
        shapes = shapes.withoutSelected(),
        modifier = modifier,
        enabled = enabled,
        leadingContent = preferenceContent(icon),
        trailingContent = preferenceContent(widget),
        supportingContent = summary,
        verticalAlignment = verticalAlignment,
        colors = colors.withoutSelected(),
        contentPadding = contentPadding,
        content = title,
    )
}

@Composable
public fun Preference(
    shapes: ListItemShapes,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    widget: @Composable (() -> Unit)? = null,
) {
    SegmentedListItem(
        checked = checked,
        onCheckedChange = onCheckedChange,
        shapes = shapes.withoutSelected(),
        modifier = modifier,
        enabled = enabled,
        leadingContent = preferenceContent(icon),
        trailingContent = preferenceContent(widget),
        supportingContent = summary,
        verticalAlignment = verticalAlignment,
        colors = colors.withoutSelected(),
        contentPadding = contentPadding,
        content = title,
    )
}

public object PreferenceDefaults {
    @Composable
    public fun colors(): ListItemColors =
        ListItemDefaults.segmentedColors(containerColor = MaterialTheme.colorScheme.surfaceBright)
            .withoutSelected()

    @Composable public fun containerColor(): Color = MaterialTheme.colorScheme.surfaceContainer

    public val SectionGap: Dp = 16.dp - ListItemDefaults.SegmentedGap
}

internal fun ListItemShapes.withoutSelected(): ListItemShapes =
    if (selectedShape != shape) copy(selectedShape = shape) else this

private fun preferenceContent(content: @Composable (() -> Unit)?): @Composable (() -> Unit)? =
    content?.let {
        {
            Box(
                modifier = Modifier.defaultMinSize(40.dp, 40.dp),
                contentAlignment = Alignment.Center,
            ) {
                it()
            }
        }
    }

internal fun ListItemColors.withoutSelected(): ListItemColors =
    if (
        selectedContainerColor != containerColor ||
            selectedContentColor != contentColor ||
            selectedLeadingContentColor != leadingContentColor ||
            selectedTrailingContentColor != trailingContentColor ||
            selectedOverlineContentColor != overlineContentColor ||
            selectedSupportingContentColor != supportingContentColor
    ) {
        copy(
            selectedContainerColor = containerColor,
            selectedContentColor = contentColor,
            selectedLeadingContentColor = leadingContentColor,
            selectedTrailingContentColor = trailingContentColor,
            selectedOverlineContentColor = overlineContentColor,
            selectedSupportingContentColor = supportingContentColor,
        )
    } else {
        this
    }
