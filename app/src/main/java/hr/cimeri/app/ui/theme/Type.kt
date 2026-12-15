package hr.cimeri.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import hr.cimeri.app.R

/** Serifni font za naslove i iznose. */
val DmSerifDisplay = FontFamily(Font(R.font.dm_serif_display, FontWeight.Normal))

/** Manrope je varijabilni font: svaka debljina čita se iz iste datoteke. */
@OptIn(ExperimentalTextApi::class)
val Manrope = FontFamily(
    listOf(FontWeight.Normal, FontWeight.Medium, FontWeight.SemiBold, FontWeight.Bold).map { weight ->
        Font(
            resId = R.font.manrope,
            weight = weight,
            variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight)),
        )
    }
)

private val Base = Typography()

val CimeriTypography = Typography(
    displayLarge = TextStyle(fontFamily = DmSerifDisplay, fontSize = 50.sp, lineHeight = 52.sp),
    displayMedium = TextStyle(fontFamily = DmSerifDisplay, fontSize = 44.sp, lineHeight = 46.sp),
    headlineLarge = TextStyle(fontFamily = DmSerifDisplay, fontSize = 34.sp, lineHeight = 38.sp),
    headlineMedium = TextStyle(fontFamily = DmSerifDisplay, fontSize = 30.sp, lineHeight = 34.sp),
    titleLarge = Base.titleLarge.copy(fontFamily = Manrope, fontWeight = FontWeight.Bold, fontSize = 18.sp),
    titleMedium = Base.titleMedium.copy(fontFamily = Manrope, fontWeight = FontWeight.SemiBold, fontSize = 16.sp),
    bodyLarge = Base.bodyLarge.copy(fontFamily = Manrope, fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = Base.bodyMedium.copy(fontFamily = Manrope, fontSize = 15.sp, lineHeight = 22.sp),
    bodySmall = Base.bodySmall.copy(fontFamily = Manrope, fontSize = 13.sp, lineHeight = 18.sp),
    labelLarge = Base.labelLarge.copy(fontFamily = Manrope, fontWeight = FontWeight.Bold, fontSize = 16.sp),
    labelMedium = Base.labelMedium.copy(fontFamily = Manrope, fontWeight = FontWeight.SemiBold, fontSize = 13.sp),
    labelSmall = Base.labelSmall.copy(
        fontFamily = Manrope,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
        letterSpacing = 0.06.em,
    ),
)
