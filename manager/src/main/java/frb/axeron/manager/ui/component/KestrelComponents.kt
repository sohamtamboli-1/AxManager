package frb.axeron.manager.ui.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import frb.axeron.manager.ui.theme.KestrelColors
import frb.axeron.manager.ui.theme.KestrelRadii

@Composable
fun KestrelHeroStatusCard(
    modeBadge: String,
    title: String,
    subtitle: String,
    isWorking: Boolean,
    useGreenActiveStyle: Boolean = true,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val dark = isSystemInDarkTheme()
    val useGreen = isWorking && useGreenActiveStyle

    val bgBrush = when {
        useGreen && dark -> Brush.horizontalGradient(
            listOf(KestrelColors.ActiveGreenBgDark, KestrelColors.ActiveGreenBgDark.copy(alpha = 0.85f))
        )
        useGreen -> Brush.horizontalGradient(
            listOf(KestrelColors.ActiveGreenBg, Color(0xFFCDECC9))
        )
        else -> Brush.linearGradient(
            listOf(KestrelColors.SteelBlueLight, KestrelColors.SteelBlue, KestrelColors.SteelBlueDark)
        )
    }

    val contentColor = when {
        useGreen && dark -> KestrelColors.ActiveGreenTextDark
        useGreen -> KestrelColors.ActiveGreenText
        else -> KestrelColors.OnSteelBlue
    }

    val badgeBg = when {
        useGreen && dark -> KestrelColors.ActiveGreenAccentDark
        useGreen -> KestrelColors.ActiveGreenAccent
        else -> Color.White
    }

    val badgeText = if (useGreen) Color.White else KestrelColors.SteelBlueDark

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(148.dp)
            .clip(RoundedCornerShape(KestrelRadii.HeroCard))
            .background(bgBrush)
            .clickable(onClick = onClick)
    ) {
        if (useGreen) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = 12.dp, y = 12.dp)
                    .size(110.dp)
                    .clip(CircleShape)
                    .background(
                        if (dark) KestrelColors.ActiveGreenAccentDark
                        else KestrelColors.ActiveGreenAccent
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .size(64.dp)
                        .offset(x = (-6).dp, y = (-6).dp)
                )
            }
        } else {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val center = Offset(size.width * 0.90f, size.height * 0.22f)
                listOf(28.dp, 54.dp, 82.dp, 112.dp).forEachIndexed { idx, radius ->
                    drawCircle(
                        color = Color.White.copy(alpha = 0.22f - idx * 0.04f),
                        radius = radius.toPx(),
                        center = center,
                        style = Stroke(width = if (idx == 0) 0f else 1.5.dp.toPx())
                    )
                }
                drawCircle(
                    color = Color.White.copy(alpha = 0.24f),
                    radius = 18.dp.toPx(),
                    center = center
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = badgeBg
            ) {
                Text(
                    text = modeBadge.uppercase(),
                    color = badgeText,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }

            Column {
                Text(
                    text = title,
                    color = contentColor,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    color = contentColor.copy(alpha = 0.85f),
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
fun KestrelStatCard(
    count: Int,
    label: String,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val dark = isSystemInDarkTheme()
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(KestrelRadii.Card))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(KestrelRadii.Card),
        color = if (dark) KestrelColors.DarkCard else KestrelColors.LightCard
    ) {
        Column(modifier = Modifier.padding(horizontal = 18.dp, vertical = 16.dp)) {
            Text(
                text = count.toString(),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun KestrelTagPill(
    text: String,
    modifier: Modifier = Modifier,
) {
    val dark = isSystemInDarkTheme()
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(KestrelRadii.TagPill),
        color = if (dark) KestrelColors.TagLavenderBgDark else KestrelColors.TagLavenderBg
    ) {
        Text(
            text = text.uppercase(),
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (dark) KestrelColors.TagLavenderTextDark else KestrelColors.TagLavenderText,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

@Composable
fun KestrelInfoRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(0.42f)
        )
        Text(
            text = value,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(0.58f)
        )
    }
}

@Composable
fun KestrelSettingsRow(
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    trailingText: String? = null,
    badgeText: String? = null,
    showChevron: Boolean = true,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val dark = isSystemInDarkTheme()
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(KestrelRadii.Card))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(KestrelRadii.Card),
        color = if (dark) KestrelColors.DarkCard else KestrelColors.LightCard
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(KestrelRadii.IconBox))
                    .background(if (dark) KestrelColors.TagLavenderBgDark else KestrelColors.TagLavenderBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (dark) KestrelColors.TagLavenderTextDark else KestrelColors.SteelBlueDark,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = title,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (badgeText != null) {
                        Spacer(modifier = Modifier.width(8.dp))
                        KestrelTagPill(text = badgeText)
                    }
                }
                if (!subtitle.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            if (trailingText != null) {
                Text(
                    text = trailingText,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(end = 4.dp)
                )
            }
            if (showChevron) {
                Icon(
                    imageVector = Icons.Rounded.ChevronRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun KestrelFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val dark = isSystemInDarkTheme()
    val bg = when {
        selected && dark -> KestrelColors.DarkFilterSelected
        selected -> KestrelColors.LightFilterSelected
        dark -> KestrelColors.DarkCard
        else -> KestrelColors.LightCard
    }
    val fg = when {
        selected && dark -> KestrelColors.DarkFilterSelectedText
        selected -> KestrelColors.LightFilterSelectedText
        else -> MaterialTheme.colorScheme.onSurface
    }
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(50),
        color = bg
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            color = fg,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp)
        )
    }
}
