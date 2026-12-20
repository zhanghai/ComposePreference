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
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

public fun LazyListScope.twoTargetIconButtonPreference(
    key: String,
    index: Int,
    count: Int,
    title: @Composable () -> Unit,
    iconButtonIcon: @Composable () -> Unit,
    onIconButtonClick: () -> Unit,
    modifier: Modifier = Modifier,
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical? = null,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    iconButtonEnabled: Boolean = enabled,
    onClick: () -> Unit,
) {
    item(key = key, contentType = "TwoTargetIconButtonPreference") {
        TwoTargetIconButtonPreference(
            shapes = ListItemDefaults.segmentedShapes(index = index, count = count),
            title = title,
            iconButtonIcon = iconButtonIcon,
            onIconButtonClick = onIconButtonClick,
            modifier = modifier,
            colors = colors ?: PreferenceDefaults.colors(),
            contentPadding = contentPadding,
            verticalAlignment = verticalAlignment ?: ListItemDefaults.verticalAlignment(),
            enabled = enabled,
            icon = icon,
            summary = summary,
            iconButtonEnabled = iconButtonEnabled,
            onClick = onClick,
        )
    }
}

@Composable
public fun TwoTargetIconButtonPreference(
    shapes: ListItemShapes,
    title: @Composable () -> Unit,
    iconButtonIcon: @Composable () -> Unit,
    onIconButtonClick: () -> Unit,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    iconButtonEnabled: Boolean = enabled,
    onClick: () -> Unit,
) {
    TwoTargetPreference(
        shapes = shapes,
        title = title,
        widget = {
            IconButton(
                onClick = onIconButtonClick,
                enabled = iconButtonEnabled,
                content = iconButtonIcon,
            )
        },
        modifier = modifier,
        colors = colors,
        contentPadding = contentPadding,
        verticalAlignment = verticalAlignment,
        enabled = enabled,
        icon = icon,
        summary = summary,
        onClick = onClick,
    )
}
