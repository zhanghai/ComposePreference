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

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.unit.dp

public fun LazyListScope.cardPreference(
    key: String,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier.fillMaxWidth(),
    shapes: ListItemShapes? = null,
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    widget: @Composable (() -> Unit)? = null,
    onClick: (() -> Unit)? = null,
) {
    item(key = key, contentType = "CardPreference") {
        CardPreference(
            title = title,
            modifier = modifier,
            shapes = shapes ?: CardPreferenceDefaults.shapes(),
            colors = colors ?: CardPreferenceDefaults.colors(),
            contentPadding = contentPadding,
            verticalAlignment = verticalAlignment,
            enabled = enabled,
            icon = icon,
            summary = summary,
            widget = widget,
            onClick = onClick,
        )
    }
}

@Composable
public fun CardPreference(
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    shapes: ListItemShapes = CardPreferenceDefaults.shapes(),
    colors: ListItemColors = CardPreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    widget: @Composable (() -> Unit)? = null,
    onClick: (() -> Unit)? = null,
) {
    Preference(
        shapes = shapes,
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
        icon =
            icon?.let {
                {
                    Box(
                        modifier =
                            Modifier.size(40.dp).drawBehind { drawCircle(colors.contentColor) },
                        contentAlignment = Alignment.Center,
                    ) {
                        it()
                    }
                }
            },
        summary =
            summary?.let {
                { ProvideTextStyle(value = MaterialTheme.typography.labelMedium, content = it) }
            },
        widget = widget,
        onClick = onClick,
    )
}

public object CardPreferenceDefaults {
    @Composable
    public fun shapes(): ListItemShapes =
        ListItemDefaults.shapes(shape = RoundedCornerShape(42.dp)).withoutSelected()

    @Composable
    public fun colors(): ListItemColors {
        val containerColor = MaterialTheme.colorScheme.secondaryContainer
        val contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        val leadingContentColor = MaterialTheme.colorScheme.secondaryContainer
        return ListItemColors(
            containerColor = containerColor,
            contentColor = contentColor,
            leadingContentColor = leadingContentColor,
            trailingContentColor = contentColor,
            overlineContentColor = contentColor,
            supportingContentColor = contentColor,
            disabledContainerColor = containerColor,
            disabledContentColor = contentColor,
            disabledLeadingContentColor = leadingContentColor,
            disabledTrailingContentColor = contentColor,
            disabledOverlineContentColor = contentColor,
            disabledSupportingContentColor = contentColor,
            selectedContainerColor = containerColor,
            selectedContentColor = contentColor,
            selectedLeadingContentColor = leadingContentColor,
            selectedTrailingContentColor = contentColor,
            selectedOverlineContentColor = contentColor,
            selectedSupportingContentColor = contentColor,
            draggedContainerColor = containerColor,
            draggedContentColor = contentColor,
            draggedLeadingContentColor = leadingContentColor,
            draggedTrailingContentColor = contentColor,
            draggedOverlineContentColor = contentColor,
            draggedSupportingContentColor = contentColor,
        )
    }

    public val ContentPadding: PaddingValues =
        PaddingValues(start = 32.dp, top = 16.dp, end = 20.dp, bottom = 16.dp)
}
