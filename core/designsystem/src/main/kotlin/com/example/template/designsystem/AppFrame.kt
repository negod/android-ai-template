package com.example.template.designsystem

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/**
 * The frame around every screen: the highlight line at the top, room for a [TabBar] and space for the system bars.
 *
 * It also moves the content above the on-screen keyboard. Do not add `imePadding` inside it. The activity must have
 * `android:windowSoftInputMode="adjustResize"`, otherwise Android also pushes the whole window up.
 */
@Composable
fun AppFrame(modifier: Modifier = Modifier, bottomBar: @Composable () -> Unit = {}, content: @Composable () -> Unit) {
    Scaffold(
        modifier = modifier,
        topBar = {
            Box(Modifier.fillMaxWidth().statusBarsPadding().height(4.dp).background(BrandHighlight))
        },
        bottomBar = bottomBar,
        contentWindowInsets = WindowInsets.safeDrawing
    ) { padding ->
        // The padding already includes the keyboard. Unless it is consumed, imePadding adds the same height again.
        Box(Modifier.padding(padding).consumeWindowInsets(padding).imePadding()) {
            CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurface, content = content)
        }
    }
}

data class TabItem(val label: String, @param:DrawableRes val icon: Int)

/** The main navigation, for two to four destinations of equal importance. Keep labels short, so large text fits. */
@Composable
fun TabBar(items: List<TabItem>, selectedIndex: Int, modifier: Modifier = Modifier, onSelect: (Int) -> Unit) {
    Surface(modifier, color = MaterialTheme.colorScheme.surfaceContainer) {
        Column(Modifier.navigationBarsPadding()) {
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(Modifier.fillMaxWidth().padding(horizontal = Dimensions.pageMargin).selectableGroup()) {
                items.forEachIndexed { index, item ->
                    Tab(item, index == selectedIndex, Modifier.weight(1f)) { onSelect(index) }
                }
            }
        }
    }
}

@Composable
private fun Tab(item: TabItem, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    Column(
        modifier.heightIn(min = Dimensions.tabHeight).selectable(selected, role = Role.Tab, onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(Modifier.fillMaxWidth().height(3.dp).background(if (selected) BrandHighlight else Color.Transparent))
        CompositionLocalProvider(
            LocalContentColor provides if (selected) colors.onSurface else colors.onSurfaceVariant
        ) {
            BrandIcon(item.icon, null, Modifier.padding(top = 4.dp))
            Text(item.label, textAlign = TextAlign.Center, style = MaterialTheme.typography.labelMedium)
        }
    }
}
