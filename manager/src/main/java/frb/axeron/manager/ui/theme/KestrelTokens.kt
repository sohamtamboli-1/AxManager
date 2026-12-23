package frb.axeron.manager.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Kestrel (Titan_X_Labs) visual tokens inspired by SukiSU Nova's
 * Material 3 Expressive aesthetic, tailored for non-root ADB/Shell mode.
 */
object KestrelColors {
    // Primary steel-blue hero & active pill accent
    val SteelBlue = Color(0xFF3D6098)
    val SteelBlueLight = Color(0xFF4A6FA5)
    val SteelBlueDark = Color(0xFF2B4670)
    val OnSteelBlue = Color(0xFFFFFFFF)

    // Soft mint-green "Working" state card
    val ActiveGreenBg = Color(0xFFDFF2DD)
    val ActiveGreenAccent = Color(0xFF34A853)
    val ActiveGreenText = Color(0xFF14351C)

    // Dark mode equivalents
    val ActiveGreenBgDark = Color(0xFF1B3320)
    val ActiveGreenAccentDark = Color(0xFF5CCB75)
    val ActiveGreenTextDark = Color(0xFFD9F3DC)

    // Lavender / periwinkle micro-tag pills (SHELL, SHIZUKU, WEBUI, UID 2000)
    val TagLavenderBg = Color(0xFFDCE1FF)
    val TagLavenderText = Color(0xFF313F8A)
    val TagLavenderBgDark = Color(0xFF2C345E)
    val TagLavenderTextDark = Color(0xFFDCE1FF)

    // Extended "+ Install" FAB & subtle highlights
    val InstallFabBg = Color(0xFFADC6FF)
    val InstallFabText = Color(0xFF102A5C)

    // Surfaces (light / dark)
    val LightBackground = Color(0xFFF5F6FA)
    val LightCard = Color(0xFFECEEF5)
    val LightCardElevated = Color(0xFFFFFFFF)
    val LightFilterSelected = Color(0xFF1B1C20)
    val LightFilterSelectedText = Color(0xFFFFFFFF)

    val DarkBackground = Color(0xFF111318)
    val DarkCard = Color(0xFF1C2028)
    val DarkCardElevated = Color(0xFF232833)
    val DarkFilterSelected = Color(0xFFE3E7F0)
    val DarkFilterSelectedText = Color(0xFF111318)
}

object KestrelRadii {
    val HeroCard = 24.dp
    val Card = 20.dp
    val CardInner = 16.dp
    val SearchBar = 28.dp
    val NavCapsule = 32.dp
    val TagPill = 8.dp
    val IconBox = 12.dp
}

object KestrelBanner {
    const val ASCII = """
 _  __ _____ ____ _____ ____  _____ _     
| |/ /| ____/ ___|_   _|  _ \| ____| |    
| ' / |  _| \___ \ | | | |_) |  _| | |    
| . \ | |___ ___) || | |  _ <| |___| |___ 
|_|\_\|_____|____/ |_| |_| \_\_____|_____|
              by Titan_X_Labs
"""
}
