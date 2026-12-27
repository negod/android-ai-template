package com.example.template.designsystem

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource

/** The icon set: 24 x 24 outlines with round ends. [BrandIcon] gives them the colour of the text around them. */
object BrandIcons {
    @DrawableRes val back: Int = R.drawable.ic_back

    @DrawableRes val forward: Int = R.drawable.ic_forward

    @DrawableRes val check: Int = R.drawable.ic_check

    @DrawableRes val close: Int = R.drawable.ic_close

    @DrawableRes val bell: Int = R.drawable.ic_bell

    @DrawableRes val list: Int = R.drawable.ic_list

    @DrawableRes val grid: Int = R.drawable.ic_grid
}

/** Pass null as [description] only when the text next to the icon says the same thing. */
@Composable
fun BrandIcon(@DrawableRes icon: Int, description: String?, modifier: Modifier = Modifier) {
    Icon(painterResource(icon), description, modifier.size(Dimensions.iconSize))
}
