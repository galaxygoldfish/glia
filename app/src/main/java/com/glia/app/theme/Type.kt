package com.glia.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.glia.app.R

val Geist = FontFamily(
    Font(R.font.geist_thin, FontWeight.Thin),
    Font(R.font.geist_ultralight, FontWeight.ExtraLight),
    Font(R.font.geist_light, FontWeight.Light),
    Font(R.font.geist_regular, FontWeight.Normal),
    Font(R.font.geist_medium, FontWeight.Medium),
    Font(R.font.geist_semibold, FontWeight.SemiBold),
    Font(R.font.geist_bold, FontWeight.Bold),
    Font(R.font.geist_black, FontWeight.Black),
    Font(R.font.geist_ultrablack, FontWeight.ExtraBold)
)

val NyghtSerif = FontFamily(
    Font(R.font.nyght_serif_light, FontWeight.Light),
    Font(R.font.nyght_serif_light_italic, FontWeight.Light, FontStyle.Italic),
    Font(R.font.nyght_serif_regular, FontWeight.Normal),
    Font(R.font.nyght_serif_regular_italic, FontWeight.Normal, FontStyle.Italic),
    Font(R.font.nyght_serif_medium, FontWeight.Medium),
    Font(R.font.nyght_serif_medium_italic, FontWeight.Medium, FontStyle.Italic),
    Font(R.font.nyght_serif_bold, FontWeight.Bold),
    Font(R.font.nyght_serif_bold_italic, FontWeight.Bold, FontStyle.Italic),
    Font(R.font.nyght_serif_dark, FontWeight.Black),
    Font(R.font.nyght_serif_dark_italic, FontWeight.Black, FontStyle.Italic)
)

val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = Geist,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),
    titleLarge = TextStyle(
        fontFamily = Geist,
        fontSize = 21.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = (-0.42).sp
    )
)
