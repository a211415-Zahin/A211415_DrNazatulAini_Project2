package com.example.a211415_drnazatulaini_project2.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = GoldPrimary,
    onPrimary = GoldOnPrimary,

    primaryContainer = FreshGreen,
    onPrimaryContainer = FreshGreenDark,

    secondaryContainer = DryOrange,
    onSecondaryContainer = DryOrangeDark,

    tertiaryContainer = PackageBlue,
    onTertiaryContainer = PackageBlueDark,

    errorContainer = BabyPink,
    onErrorContainer = BabyPinkDark,

    surfaceVariant = CleanPurple,
    onSurfaceVariant = CleanPurpleDark,

    surfaceContainer = DrinkCyan,
    surfaceContainerHigh = DrinkCyanDark
)

@Composable
fun A211415_DrNazatulAini_Project2Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}