package com.example.goldenyearsdemo.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.goldenyearsdemo.R

val poppinsFontFamily = FontFamily(
    Font(R.font.poppins_regular, FontWeight.Normal),
    Font(R.font.poppins_medium, FontWeight.Medium),
    Font(R.font.poppins_bold, FontWeight.Bold),
    Font(R.font.poppins_extrabold, FontWeight.ExtraBold),
    Font(R.font.poppins_thin, FontWeight.Thin)
)

fun getDynamicTypography(textSizeToggled: Boolean): Typography {
    val scaleFactor = if (textSizeToggled) 1.15f else 1.0f

    return Typography(
        bodySmall = TextStyle(
            fontFamily = poppinsFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp * scaleFactor,
            color = primaryTextBlack
        ),
        titleSmall = TextStyle(
            fontFamily = poppinsFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp * scaleFactor,
            color = primaryTextBlack
        ),
        headlineSmall = TextStyle(
            fontFamily = poppinsFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp * scaleFactor,
            color = primaryWhite
        ),
        displaySmall = TextStyle(
            fontFamily = poppinsFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp * scaleFactor,
            color = primaryTextBlack
        ),
        labelSmall = TextStyle(
            fontFamily = poppinsFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp * scaleFactor,
            color = primaryWhite
        ),
        bodyMedium = TextStyle(
            fontFamily = poppinsFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp * scaleFactor,
            color = primaryTextBlack
        ),
        bodyLarge = TextStyle(
            fontFamily = poppinsFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp * scaleFactor,
            color = primaryTextBlack
        )
    )
}

