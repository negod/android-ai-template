# Design guide

Read this before changing any UI. The visual profile is that of Backede Consulting: orange, navy and cream, with Playfair Display for headings and Inter for everything else. All of it lives in `:core:designsystem`.

To see the result, run a debug build and open **Design catalog** from the launcher, or open the previews in `DesignCatalog.kt` in Android Studio. The catalog follows the light or dark setting of the phone.

## Design a new screen

1. Decide the one main action of the screen. It becomes the only `PrimaryButton`.
2. Start from this skeleton. `:app` already applies `BrandTheme`.

   ```kotlin
   @Composable
   fun ExampleScreen(onBack: () -> Unit, onSave: () -> Unit) {
       AppFrame {
           Page {
               BackHeader(stringResource(R.string.example_title), onBack)
               BrandCard {
                   Column(Modifier.padding(Dimensions.cardPadding)) {
                       Text(stringResource(R.string.example_name), style = MaterialTheme.typography.titleMedium)
                       Muted(stringResource(R.string.example_details))
                   }
               }
               PrimaryButton(stringResource(R.string.save), onClick = onSave)
           }
       }
   }
   ```

3. Build the rest from the [components](#components). Use Material 3 for anything missing, such as switches, dialogs and text fields; the theme already colors them. Give text fields `shape = MaterialTheme.shapes.small`.
4. Take colors from `MaterialTheme.colorScheme`, text styles from `MaterialTheme.typography` and measurements from `Dimensions`.
5. Design the loading, empty and error states too. An empty state says what to do next and has a button for it.
6. Add light, dark and large text previews, as at the end of `DesignCatalog.kt`.
7. Check the screen against the [rules](#rules) on a narrow phone, in dark mode, with font scale 1.5 and with the on-screen keyboard open.

A screen with tabs passes `bottomBar = { TabBar(items, selectedIndex) { ... } }` to `AppFrame`. Use one `AppFrame` per window.

## Rules

- Text on the highlight color is `OnBrandHighlight`. White text on orange is not allowed, because its contrast is only 2.3 to 1.
- Orange is for the main action, the selected tab and the line at the top. Do not use it as text color in light mode; use `tertiary` there.
- Everything that can be tapped is at least 48 x 48 dp.
- Color never carries meaning alone. Filled and outlined are different states, and text or a content description says the same thing.
- Count the keyboard height once. `AppFrame` handles it. Do not add `imePadding` to a screen inside it, or the content disappears when the keyboard opens. Every activity that uses it needs `android:windowSoftInputMode="adjustResize"` in the manifest. Without that, Android also pushes the whole window up, under the status bar.
- Keep tab labels to one short word. Three tabs with font scale 1.5 fit about eight letters each.
- Let text wrap and let heights grow. Use `heightIn(min = ...)` for anything that contains text.
- Headings use `Heading` or `BackHeader`, so that screen readers can jump between them.
- Put user-visible text in string resources. Write short, plain sentences.

`ContrastTest` and `ComponentsTest` check contrast, touch targets and keyboard space. Do not lower their limits to make a new color fit.

## Colors

Defined in `BrandTheme.kt`.

| Role | Light | Dark | Use |
|---|---|---|---|
| `BrandHighlight` | `#FE904D` | `#FE904D` | Main action, selected tab, top line |
| `OnBrandHighlight` | `#3C4151` | `#3C4151` | Text and icons on the highlight |
| `background`, `surface` | `#F8F4EF` | `#23262F` | Page |
| `surfaceContainer` | `#FFFFFF` | `#2E323E` | Cards, tab bar, icon buttons |
| `onSurface`, `onBackground` | `#3C4151` | `#F8F4EF` | Text |
| `onSurfaceVariant` | `#6B6B6B` | `#B9B4AE` | Supporting text, unselected tabs |
| `primary` | `#3C4151` | `#FE904D` | Material controls and text buttons |
| `onPrimary` | `#FFFFFF` | `#23262F` | Text on `primary` |
| `primaryContainer` | `#FFE3D1` | `#4A4F5E` | Soft emphasis, selected chips |
| `tertiary` | `#AF4C12` | `#FE904D` | Orange text and links |
| `outline` | `#8A8178` | `#A8A29B` | Text field borders |
| `outlineVariant` | `#E5DDD4` | `#4A4F5E` | Card borders and dividers |
| `error` | `#B3261E` | `#FFB3A8` | Errors and destructive actions |

### Accents

Six colors that tell items such as categories apart. `Accent.SAGE.colors()` returns `fill`, `on` for text on the fill, and `edge` for an outline. Defined in `Accent.kt`.

| Accent | Light fill | Light text | Dark fill | Dark text |
|---|---|---|---|---|
| `ORANGE` | `#FE904D` | `#3C4151` | `#FE904D` | `#23262F` |
| `NAVY` | `#3C4151` | `#FFFFFF` | `#AEB6CC` | `#23262F` |
| `SAGE` | `#58735A` | `#FFFFFF` | `#A3C0A5` | `#23262F` |
| `SKY` | `#4A6E92` | `#FFFFFF` | `#9BBBDA` | `#23262F` |
| `PLUM` | `#8A4B64` | `#FFFFFF` | `#D9A3B8` | `#23262F` |
| `OCHRE` | `#856414` | `#FFFFFF` | `#E3C36B` | `#23262F` |

The edge is the same as the fill, except for `ORANGE` in light mode, where it is `#C9581C`.

## Type

Sizes are font size/line height in sp. Playfair Display is always bold.

| Style | Font | Size | Use |
|---|---|---|---|
| `displayLarge` | Inter 600 | 56/60 | Large numbers and times |
| `displayMedium` | Playfair Display | 72/72 | One hero number |
| `displaySmall` | Playfair Display | 44/48 | Welcome text |
| `headlineLarge` | Playfair Display | 32/38 | Screen title |
| `headlineMedium` | Playfair Display | 26/32 | Title next to a back button |
| `headlineSmall` | Playfair Display | 24/30 | Dialog title |
| `titleLarge` | Playfair Display | 22/27 | Card title with emphasis |
| `titleMedium` | Inter 600 | 18/23 | Card title, main button |
| `titleSmall` | Inter 600 | 16/21 | Section label |
| `bodyLarge` | Inter 400 | 16/22 | Text |
| `bodyMedium` | Inter 400 | 15/20 | Supporting text |
| `bodySmall` | Inter 400 | 13/17 | Notes |
| `labelLarge` | Inter 600 | 16/21 | Buttons |
| `labelMedium` | Inter 600 | 14/18 | Tabs, segmented buttons |
| `labelSmall` | Inter 600 | 13/17 | Small labels |

Both fonts are bundled and use the SIL Open Font License. The license texts are in `src/main/assets/licenses` and must ship with the app.

## Measurements

| Name in `Dimensions` | Value | Use |
|---|---|---|
| `pageMargin` | 20 dp | Screen edge to content |
| `sectionGap` | 18 dp | Between sections of a page |
| `itemGap` | 8 dp | Between cards in a list, or a label and its field |
| `cardPadding` | 16 dp | Inside a card |
| `touchTarget` | 48 dp | Smallest size of anything tappable |
| `iconSize` | 22 dp | Icons |
| `primaryButtonHeight` | 56 dp | Minimum height |
| `secondaryButtonHeight` | 52 dp | Minimum height |
| `tabHeight` | 64 dp | Minimum height |

Corners are 8 dp for buttons and fields (`shapes.small`) and 16 dp for cards and dialogs (`shapes.large`). Cards have a 1 dp border and no shadow.

## Components

| Component | Use |
|---|---|
| `BrandTheme` | Around the whole app, every preview and every UI test |
| `AppFrame` | Around every screen: top line, system bars, keyboard, tab bar |
| `TabBar`, `TabItem` | Main navigation with two to four destinations |
| `Page` | Scrolling column with margin and spacing |
| `Heading` | Screen title |
| `BackHeader` | Title and back button on a screen opened from another one |
| `PrimaryButton` | The one main action, full width |
| `SecondaryButton` | Other actions; pass the error color when it deletes something |
| `RoundIconButton` | Action without a visible label, such as next |
| `BrandCard` | Groups content; with `onClick` the whole card is a button |
| `Muted` | Supporting text |
| `BrandIcon`, `BrandIcons` | Icons: `back`, `forward`, `check`, `close`, `bell`, `list`, `grid` |
| `BrandLogo` | Full logo, at the top of the start screen |
| `BrandSymbol` | Symbol without the name; also the launcher icon |

New icons are 24 x 24 outlines with round ends and a line width of 2 or 2.5.

Keep a component in its feature until a second feature needs it. Then move it here, remove everything product-specific, and add it to the catalog and this table in the same change.

## Use another profile

Everything that belongs to Backede Consulting is in `core/designsystem/src/main`. For an app with its own profile:

1. Replace `res/drawable/logo.xml` and `res/drawable/symbol.xml`. Keep the file names. The symbol needs a square viewport, because it is also the launcher icon.
2. Change the logo description in `res/values/strings.xml`.
3. Set `brand_highlight`, `symbol_background` and `logo_name` in `res/values/colors.xml`, and `logo_name` in `res/values-night/colors.xml`.
4. Change the colors in `BrandTheme.kt` and `Accent.kt`. `BrandHighlight` must equal `brand_highlight`. Set `OnBrandHighlight` to a color that is readable on it.
5. Replace the fonts in `res/font`, their license files and the two families in `BrandTheme.kt`.
6. Run `./gradlew :core:designsystem:testDebugUnitTest`. It fails if a color pair has too little contrast.
7. Look through the design catalog in light and dark mode, then update this guide.

Component names stay the same, so no feature code changes.
