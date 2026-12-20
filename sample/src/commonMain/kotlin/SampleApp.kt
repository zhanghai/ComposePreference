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

package me.zhanghai.compose.preference.sample

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.plus
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt
import me.zhanghai.compose.preference.ListPreferenceType
import me.zhanghai.compose.preference.PreferenceDefaults
import me.zhanghai.compose.preference.ProvidePreferenceFlow
import me.zhanghai.compose.preference.cardPreference
import me.zhanghai.compose.preference.checkboxPreference
import me.zhanghai.compose.preference.footerPreference
import me.zhanghai.compose.preference.listPreference
import me.zhanghai.compose.preference.mainSwitchPreference
import me.zhanghai.compose.preference.multiSelectListPreference
import me.zhanghai.compose.preference.preference
import me.zhanghai.compose.preference.preferenceCategory
import me.zhanghai.compose.preference.radioButtonPreference
import me.zhanghai.compose.preference.sliderPreference
import me.zhanghai.compose.preference.switchPreference
import me.zhanghai.compose.preference.textFieldPreference
import me.zhanghai.compose.preference.twoTargetIconButtonPreference
import me.zhanghai.compose.preference.twoTargetSwitchPreference

const val SampleTitle = "ComposePreference Sample"

@Composable
fun SampleApp() {
    SampleTheme { ProvidePreferenceFlow { SampleScreen() } }
}

@Composable
fun SampleScreen() {
    val windowInsets = WindowInsets.safeDrawing
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
    Scaffold(
        modifier = Modifier.fillMaxSize().nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            TopAppBar(
                title = { Text(text = SampleTitle) },
                modifier = Modifier.fillMaxWidth(),
                windowInsets =
                    windowInsets.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Top),
                colors =
                    TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer,
                        scrolledContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    ),
                scrollBehavior = scrollBehavior,
            )
        },
        containerColor = PreferenceDefaults.containerColor(),
        contentWindowInsets = windowInsets,
    ) { contentPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding =
                contentPadding + PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
        ) {
            mainSwitchPreference(
                key = "main_switch_preference",
                defaultValue = false,
                title = { Text(text = "Main switch preference") },
            )
            preference(
                key = "preference",
                index = 0,
                count = 7,
                title = { Text(text = "Preference") },
                modifier = Modifier.padding(top = PreferenceDefaults.SectionGap),
                icon = { Icon(imageVector = Icons.Outlined.Info, contentDescription = null) },
                summary = { Text(text = "Summary") },
            ) {}
            radioButtonPreference(
                key = "radio_button_preference",
                index = 1,
                count = 7,
                selected = true,
                title = { Text(text = "Radio button preference") },
                summary = { Text(text = "Summary") },
            ) {}
            checkboxPreference(
                key = "checkbox_preference",
                index = 2,
                count = 7,
                defaultValue = false,
                title = { Text(text = "Checkbox preference") },
                summary = { Text(text = if (it) "On" else "Off") },
            )
            switchPreference(
                key = "switch_preference",
                index = 3,
                count = 7,
                defaultValue = false,
                title = { Text(text = "Switch preference") },
                summary = { Text(text = if (it) "On" else "Off") },
            )
            twoTargetSwitchPreference(
                key = "two_target_switch_preference",
                index = 4,
                count = 7,
                defaultValue = false,
                title = { Text(text = "Two target switch preference") },
                summary = { Text(text = if (it) "On" else "Off") },
            ) {}
            twoTargetIconButtonPreference(
                key = "two_target_icon_button_preference",
                index = 5,
                count = 7,
                title = { Text(text = "Two target icon button preference") },
                summary = { Text(text = "Summary") },
                iconButtonIcon = {
                    Icon(imageVector = Icons.Outlined.Settings, contentDescription = "Settings")
                },
                onIconButtonClick = {},
            ) {}
            sliderPreference(
                key = "slider_preference",
                index = 6,
                count = 7,
                defaultValue = 0f,
                title = { Text(text = "Slider preference") },
                summary = { Text(text = "Summary") },
                valueText = { Text(text = ((it / 0.5f).roundToInt() * 0.5f).toString()) },
                sliderSteps = 9,
                sliderRange = 0f..5f,
            )
            cardPreference(
                key = "card_preference",
                title = { Text(text = "Card preference") },
                modifier = Modifier.padding(top = PreferenceDefaults.SectionGap),
                icon = { Icon(imageVector = Icons.Filled.Star, contentDescription = null) },
                summary = { Text(text = "Summary") },
                widget = {
                    IconButton(onClick = {}) {
                        Icon(imageVector = Icons.Outlined.Close, contentDescription = "Close")
                    }
                },
            ) {}
            preferenceCategory(
                key = "preference_category",
                title = { Text(text = "Preference category") },
            )
            listPreference(
                key = "list_alert_dialog_preference",
                index = 0,
                count = 5,
                defaultValue = "Alpha",
                values = listOf("Alpha", "Beta", "Canary"),
                title = { Text(text = "List preference (alert dialog)") },
                summary = { Text(text = it) },
            )
            listPreference(
                key = "list_dropdown_menu_preference",
                index = 1,
                count = 5,
                defaultValue = "Alpha",
                values = listOf("Alpha", "Beta", "Canary"),
                title = { Text(text = "List preference (dropdown menu)") },
                summary = { Text(text = it) },
                type = ListPreferenceType.DROPDOWN_MENU,
            )
            multiSelectListPreference(
                key = "multi_select_list_preference",
                index = 2,
                count = 5,
                defaultValue = setOf("Alpha", "Beta"),
                values = listOf("Alpha", "Beta", "Canary"),
                title = { Text(text = "Multi-select list preference") },
                summary = { Text(text = it.sorted().joinToString(", ")) },
            )
            textFieldPreference(
                key = "text_field_preference",
                index = 3,
                count = 5,
                defaultValue = "Text",
                title = { Text(text = "Text field preference") },
                textToValue = { it },
                summary = { Text(text = it) },
            )
            footerPreference(
                index = 4,
                count = 5,
                key = "footer_preference",
                summary = { Text(text = "Footer preference summary") },
            )
        }
    }
}

@Composable
@Preview
fun SampleAppPreview() {
    SampleApp()
}
