package com.example.template.designsystem

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private val Tabs = listOf(
    TabItem("Colors", BrandIcons.grid),
    TabItem("Type", BrandIcons.list),
    TabItem("Parts", BrandIcons.check)
)

/** Shows every colour, text style and component. Add new shared components here in the same change. */
@Composable
fun DesignCatalog(initialTab: Int = 0) {
    var tab by rememberSaveable { mutableIntStateOf(initialTab) }
    AppFrame(bottomBar = { TabBar(Tabs, tab) { tab = it } }) {
        when (tab) {
            0 -> ColorsPage()
            1 -> TypePage()
            else -> ComponentsPage(onBack = { tab = 0 })
        }
    }
}

@Composable
private fun ColorsPage() {
    val colors = MaterialTheme.colorScheme
    Page {
        BrandLogo()
        Heading("Colors")
        Section("Roles") {
            Swatch("Highlight", BrandHighlight, OnBrandHighlight)
            Swatch("primary", colors.primary, colors.onPrimary)
            Swatch("primaryContainer", colors.primaryContainer, colors.onPrimaryContainer)
            Swatch("tertiary", colors.tertiary, colors.onTertiary)
            Swatch("background", colors.background, colors.onBackground)
            Swatch("background, muted text", colors.background, colors.onSurfaceVariant)
            Swatch("background, error text", colors.background, colors.error)
            Swatch("surfaceContainer", colors.surfaceContainer, colors.onSurface)
            Swatch("outline", colors.outline, colors.background)
            Swatch("outlineVariant", colors.outlineVariant, colors.onSurface)
        }
        Section("Accents: filled and outlined") {
            Accent.entries.forEach { accent ->
                val tint = accent.colors()
                Row(horizontalArrangement = Arrangement.spacedBy(Dimensions.itemGap)) {
                    Swatch(accent.name, tint.fill, tint.on, Modifier.weight(1f))
                    Swatch(accent.name, colors.surfaceContainer, colors.onSurface, Modifier.weight(1f), tint.edge)
                }
            }
        }
    }
}

@Composable
private fun TypePage() {
    Page {
        Heading("Type")
        MaterialTheme.typography.samples().forEach { (name, style) ->
            Column {
                Muted("$name, ${style.fontSize.value.toInt()}/${style.lineHeight.value.toInt()}")
                Text("Hello 123", style = style)
            }
        }
    }
}

private fun Typography.samples() = listOf(
    "displayLarge" to displayLarge,
    "displayMedium" to displayMedium,
    "displaySmall" to displaySmall,
    "headlineLarge" to headlineLarge,
    "headlineMedium" to headlineMedium,
    "headlineSmall" to headlineSmall,
    "titleLarge" to titleLarge,
    "titleMedium" to titleMedium,
    "titleSmall" to titleSmall,
    "bodyLarge" to bodyLarge,
    "bodyMedium" to bodyMedium,
    "bodySmall" to bodySmall,
    "labelLarge" to labelLarge,
    "labelMedium" to labelMedium,
    "labelSmall" to labelSmall
)

@Composable
private fun ComponentsPage(onBack: () -> Unit) {
    var text by rememberSaveable { mutableStateOf("") }
    Page {
        BackHeader("Components", onBack) { RoundIconButton(BrandIcons.bell, "Example action") {} }
        Section("Buttons") {
            PrimaryButton("PrimaryButton") {}
            Row(horizontalArrangement = Arrangement.spacedBy(Dimensions.itemGap)) {
                SecondaryButton("Secondary", Modifier.weight(1f)) {}
                SecondaryButton("Delete", Modifier.weight(1f), MaterialTheme.colorScheme.error) {}
            }
            Row(horizontalArrangement = Arrangement.spacedBy(Dimensions.itemGap)) {
                RoundIconButton(BrandIcons.back, "Previous") {}
                RoundIconButton(BrandIcons.forward, "Next", enabled = false) {}
            }
        }
        Section("Cards") {
            BrandCard { CardText("BrandCard", "Muted text for details") }
            BrandCard(onClick = {}) { CardText("BrandCard with onClick", "The whole card is one button") }
        }
        Section("Icons and symbol") { Icons() }
        Section("Text field") {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Label") },
                singleLine = true,
                shape = MaterialTheme.shapes.small
            )
        }
    }
}

@Composable
private fun CardText(title: String, details: String) {
    Column(Modifier.padding(Dimensions.cardPadding)) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        Muted(details)
    }
}

@Composable
private fun Icons() {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(Dimensions.cardPadding),
        itemVerticalAlignment = Alignment.CenterVertically
    ) {
        BrandSymbol(Modifier.size(Dimensions.touchTarget))
        listOf(
            BrandIcons.back,
            BrandIcons.forward,
            BrandIcons.check,
            BrandIcons.close,
            BrandIcons.bell,
            BrandIcons.list,
            BrandIcons.grid
        ).forEach { BrandIcon(it, null) }
    }
}

@Composable
private fun Section(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(Dimensions.itemGap)) {
        Heading(title, style = MaterialTheme.typography.titleSmall)
        content()
    }
}

@Composable
private fun Swatch(
    name: String,
    color: Color,
    text: Color,
    modifier: Modifier = Modifier,
    edge: Color = MaterialTheme.colorScheme.outlineVariant
) {
    Surface(modifier.fillMaxWidth(), MaterialTheme.shapes.small, color, text, border = BorderStroke(2.dp, edge)) {
        Text(name, Modifier.padding(12.dp), style = MaterialTheme.typography.labelMedium)
    }
}

@Preview(name = "Light", heightDp = 1200)
@Preview(name = "Dark", heightDp = 1200, uiMode = UI_MODE_NIGHT_YES)
@Preview(name = "Large text", heightDp = 1200, fontScale = 1.5f)
private annotation class CatalogPreviews

@CatalogPreviews
@Composable
private fun ColorsPreview() = BrandTheme { DesignCatalog(initialTab = 0) }

@CatalogPreviews
@Composable
private fun TypePreview() = BrandTheme { DesignCatalog(initialTab = 1) }

@CatalogPreviews
@Composable
private fun ComponentsPreview() = BrandTheme { DesignCatalog(initialTab = 2) }
