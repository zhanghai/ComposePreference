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

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

public fun LazyListScope.footerPreference(
    key: String,
    index: Int,
    count: Int,
    summary: @Composable () -> Unit,
    modifier: Modifier = Modifier.fillMaxWidth(),
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    icon: @Composable () -> Unit = FooterPreferenceDefaults.Icon,
) {
    item(key = key, contentType = "FooterPreference") {
        FooterPreference(
            shapes = ListItemDefaults.segmentedShapes(index = index, count = count),
            summary = summary,
            modifier = modifier,
            colors = colors ?: PreferenceDefaults.colors(),
            contentPadding = contentPadding,
            icon = icon,
        )
    }
}

@Composable
public fun FooterPreference(
    shapes: ListItemShapes,
    summary: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    icon: @Composable () -> Unit = FooterPreferenceDefaults.Icon,
) {
    Preference(
        shapes = shapes,
        modifier = modifier,
        colors = colors,
        contentPadding = contentPadding,
        title = {},
        summary = {
            Column {
                icon()
                Spacer(modifier = Modifier.height(8.dp))
                summary()
            }
        },
    )
}

public object FooterPreferenceDefaults {
    public val Icon: @Composable () -> Unit = {
        Icon(imageVector = Icons.Info, contentDescription = null)
    }
}
