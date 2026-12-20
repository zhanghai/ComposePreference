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

import androidx.annotation.IntRange
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderState
import androidx.compose.material3.rememberSliderState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

public inline fun LazyListScope.sliderPreference(
    key: String,
    index: Int,
    count: Int,
    defaultValue: Float,
    crossinline title: @Composable (Float) -> Unit,
    modifier: Modifier = Modifier.fillMaxWidth(),
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical? = null,
    crossinline rememberState: @Composable () -> MutableState<Float> = {
        rememberPreferenceState(key, defaultValue)
    },
    crossinline enabled: (Float) -> Boolean = { true },
    noinline icon: @Composable ((Float) -> Unit)? = null,
    noinline summary: @Composable ((Float) -> Unit)? = null,
    noinline valueText: @Composable ((Float) -> Unit)? = null,
    @IntRange(from = 0) sliderSteps: Int = 0,
    sliderRange: ClosedFloatingPointRange<Float> = 0f..1f,
    sliderState: SliderState? = null,
    noinline onSliderValueChange: ((Float) -> Unit)? = null,
) {
    item(key = key, contentType = "SliderPreference") {
        val state = rememberState()
        val value by state
        val sliderState = sliderState ?: rememberSliderState(value, sliderSteps, sliderRange)
        SliderPreference(
            shapes = ListItemDefaults.segmentedShapes(index = index, count = count),
            state = state,
            title = { title(sliderState.value) },
            modifier = modifier,
            colors = colors ?: PreferenceDefaults.colors(),
            contentPadding = contentPadding,
            verticalAlignment = verticalAlignment ?: ListItemDefaults.verticalAlignment(),
            enabled = enabled(value),
            icon = icon?.let { { it(sliderState.value) } },
            summary = summary?.let { { it(sliderState.value) } },
            valueText = valueText?.let { { it(sliderState.value) } },
            sliderState = sliderState,
            onSliderValueChange = onSliderValueChange ?: { sliderState.value = it },
        )
    }
}

public fun LazyListScope.sliderPreference(
    key: String,
    index: Int,
    count: Int,
    value: Float,
    onValueChange: (Float) -> Unit,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier.fillMaxWidth(),
    colors: ListItemColors? = null,
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical? = null,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    valueText: @Composable (() -> Unit)? = null,
    @IntRange(from = 0) sliderSteps: Int = 0,
    sliderRange: ClosedFloatingPointRange<Float> = 0f..1f,
    sliderState: SliderState? = null,
    onSliderValueChange: ((Float) -> Unit)? = null,
) {
    item(key = key, contentType = "SliderPreference") {
        val sliderState = sliderState ?: rememberSliderState(value, sliderSteps, sliderRange)
        SliderPreference(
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
            valueText = valueText,
            sliderState = sliderState,
            onSliderValueChange = onSliderValueChange ?: { sliderState.value = it },
        )
    }
}

@Composable
public fun SliderPreference(
    shapes: ListItemShapes,
    state: MutableState<Float>,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    valueText: @Composable (() -> Unit)? = null,
    sliderState: SliderState = rememberSliderState(state.value),
    onSliderValueChange: (Float) -> Unit = { sliderState.value = it },
) {
    var value by state
    SliderPreference(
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
        valueText = valueText,
        sliderState = sliderState,
        onSliderValueChange = onSliderValueChange,
    )
}

@Composable
public fun SliderPreference(
    shapes: ListItemShapes,
    value: Float,
    onValueChange: (Float) -> Unit,
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    colors: ListItemColors = PreferenceDefaults.colors(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    summary: @Composable (() -> Unit)? = null,
    valueText: @Composable (() -> Unit)? = null,
    sliderState: SliderState = rememberSliderState(value),
    onSliderValueChange: (Float) -> Unit = { sliderState.value = it },
) {
    var lastValue by remember { mutableFloatStateOf(value) }
    SideEffect {
        if (value != lastValue) {
            onSliderValueChange(value)
            lastValue = value
        }
    }
    Preference(
        shapes = shapes,
        title = {
            SliderPreferenceTitle(
                colors = colors,
                enabled = enabled,
                title = title,
                valueText = valueText,
            )
        },
        modifier = modifier,
        colors = colors,
        contentPadding = contentPadding,
        verticalAlignment = verticalAlignment,
        enabled = enabled,
        icon = icon,
        summary = {
            Column {
                summary?.invoke()
                Slider(
                    state = sliderState,
                    onValueChange = onSliderValueChange,
                    enabled = enabled,
                    onValueChangeFinished = { onValueChange(sliderState.value) },
                )
            }
        },
    )
}

@Composable
private fun SliderPreferenceTitle(
    colors: ListItemColors,
    enabled: Boolean,
    title: @Composable () -> Unit,
    valueText: @Composable (() -> Unit)?,
) {
    if (valueText == null) {
        title()
        return
    }
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(modifier = Modifier.weight(1f).alignByBaseline()) {
            title()
        }
        Box(modifier = Modifier.alignByBaseline()) {
            val colorAnimationSpec = MaterialTheme.motionScheme.defaultEffectsSpec<Color>()
            val transition = updateTransition(enabled, "SliderPreferenceValueTextColor")
            val supportingColor by
                transition.animateColor(transitionSpec = { colorAnimationSpec }) { state ->
                    colors.supportingContentColor(
                        enabled = state,
                        selected = false,
                        dragged = false,
                    )
                }
            CompositionLocalProvider(LocalContentColor provides supportingColor) {
                ProvideTextStyle(value = MaterialTheme.typography.bodyMedium, content = valueText)
            }
        }
    }
}
