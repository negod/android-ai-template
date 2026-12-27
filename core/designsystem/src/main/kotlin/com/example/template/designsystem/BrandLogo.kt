package com.example.template.designsystem

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource

/** The full logo with the company name. The name changes colour in dark mode. */
@Composable
fun BrandLogo(modifier: Modifier = Modifier) {
    Image(painterResource(R.drawable.logo), stringResource(R.string.logo), modifier)
}

/** The symbol without the name. It is decorative, so screen readers skip it. */
@Composable
fun BrandSymbol(modifier: Modifier = Modifier) {
    Image(painterResource(R.drawable.symbol), null, modifier)
}
