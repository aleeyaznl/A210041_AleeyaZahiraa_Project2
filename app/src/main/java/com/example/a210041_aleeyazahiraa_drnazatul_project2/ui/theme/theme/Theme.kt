package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(

    primary = Primary,

    secondary = Secondary,

    background = Background,

    surface = Surface,

    onPrimary = OnPrimary,

    onSecondary = OnSecondary,

    onBackground = OnBackground,

    onSurface = OnSurface
)

@Composable
fun Project2Theme(
    content: @Composable () -> Unit
) {

    MaterialTheme(

        colorScheme = LightColors,

        typography = Typography(),

        content = content
    )
}