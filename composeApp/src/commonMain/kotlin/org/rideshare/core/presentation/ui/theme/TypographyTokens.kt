package org.rideshare.core.presentation.ui.theme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import rideshare.composeapp.generated.resources.Res
import rideshare.composeapp.generated.resources.lato_regular
import rideshare.composeapp.generated.resources.open_sans_italic
import rideshare.composeapp.generated.resources.open_sans_regular

@Composable
fun GetRideShareFontFamily() = FontFamily(
    Font(Res.font.open_sans_regular),
    Font(Res.font.open_sans_italic)
)

@Composable
fun GetRideShareHeadlineFontFamily() = FontFamily(
    Font(Res.font.lato_regular)
)

@Composable
fun RideShareTypography() = Typography(
    displayLarge = TextStyle(
        fontFamily = GetRideShareHeadlineFontFamily(),
        fontSize = 57.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 64.sp
    ),
    displayMedium = TextStyle(
        fontFamily = GetRideShareHeadlineFontFamily(),
        fontSize = 45.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 52.sp
    ),
    displaySmall = TextStyle(
        fontFamily = GetRideShareHeadlineFontFamily(),
        fontSize = 36.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 44.sp
    ),
    headlineLarge = TextStyle(
        fontFamily = GetRideShareHeadlineFontFamily(),
        fontSize = 32.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 40.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = GetRideShareHeadlineFontFamily(),
        fontSize = 28.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 32.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = GetRideShareHeadlineFontFamily(),
        fontSize = 24.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 32.sp
    ),
    titleLarge = TextStyle(
        fontFamily = GetRideShareFontFamily(),
        fontSize = 22.sp,
        fontWeight = FontWeight.Medium,
        lineHeight = 28.sp
    ),
    titleMedium = TextStyle(
        fontFamily = GetRideShareFontFamily(),
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 24.sp
    ),
    titleSmall = TextStyle(
        fontFamily = GetRideShareFontFamily(),
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        lineHeight = 20.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = GetRideShareFontFamily(),
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 24.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = GetRideShareFontFamily(),
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 20.sp
    ),
    bodySmall = TextStyle(
        fontFamily = GetRideShareFontFamily(),
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 16.sp
    ),
    labelLarge = TextStyle(
        fontFamily = GetRideShareFontFamily(),
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 18.sp
    ),
    labelMedium = TextStyle(
        fontFamily = GetRideShareFontFamily(),
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        lineHeight = 16.sp
    ),
    labelSmall = TextStyle(
        fontFamily = GetRideShareFontFamily(),
        fontSize = 11.sp,
        fontWeight = FontWeight.Medium,
        lineHeight = 16.sp
    )
)