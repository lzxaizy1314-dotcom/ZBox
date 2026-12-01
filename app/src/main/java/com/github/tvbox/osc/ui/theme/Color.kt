package com.github.tvbox.osc.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.SelectableChipColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val ColorScheme.cardContainer: Color
    get() = surfaceBright

val SuccessGreen: Color = Color(0xFF4CAF50)

// ---- ZBox 二开 · iOS 风格主题色板 ----
// 去掉暖纸杂志风，改为 iOS 深色玻璃（深色）+ iOS 浅色（浅色）两套。
// 保留函数名以最小化调用点改动；内部改为 iOS 色板映射。

/** 默认种子色（iOS 系统蓝），供 ThemeConfig 引用。 */
val PaperSeedArgb: Int = 0xFF0A84FF.toInt()

/** 深色：iOS 深色底 + 系统蓝点缀，玻璃层用 surfaceContainer 承载。 */
fun ColorScheme.toIosDark(): ColorScheme = copy(
    background = IosColor.BgDark,
    onBackground = IosColor.Label,
    surface = IosColor.BgDark,
    onSurface = IosColor.Label,
    surfaceDim = IosColor.BgDark,
    surfaceBright = IosColor.Surface2,
    surfaceContainerLowest = IosColor.BgDark,
    surfaceContainerLow = IosColor.BgElevDark,
    surfaceContainer = IosColor.Surface,
    surfaceContainerHigh = IosColor.Surface2,
    surfaceContainerHighest = Color(0xFF2E2E37),
    surfaceVariant = IosColor.Surface2,
    onSurfaceVariant = IosColor.Label2,
    primary = IosColor.SysBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF0A2A4D),
    onPrimaryContainer = IosColor.SysTeal,
    secondary = IosColor.SysBlue,
    onSecondary = Color.White,
    tertiary = IosColor.SysPurple,
    outline = IosColor.Label3,
    outlineVariant = IosColor.Hairline,
    surfaceTint = IosColor.SysBlue,
)

/** 浅色：iOS 浅色底（#F2F2F7）+ 系统蓝点缀。 */
fun ColorScheme.toIosLight(): ColorScheme = copy(
    background = IosColor.BgLight,
    onBackground = IosColor.LabelLight,
    surface = IosColor.BgLight,
    onSurface = IosColor.LabelLight,
    surfaceDim = Color(0xFFE5E5EA),
    surfaceBright = IosColor.SurfaceLight,
    surfaceContainerLowest = IosColor.SurfaceLight,
    surfaceContainerLow = IosColor.SurfaceLight,
    surfaceContainer = IosColor.SurfaceLight,
    surfaceContainerHigh = IosColor.Surface2Light,
    surfaceContainerHighest = Color(0xFFE5E5EA),
    surfaceVariant = IosColor.Surface2Light,
    onSurfaceVariant = IosColor.Label2Light,
    primary = IosColor.SysBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCE9FF),
    onPrimaryContainer = IosColor.SysBluePress,
    secondary = IosColor.SysBlue,
    onSecondary = Color.White,
    tertiary = IosColor.SysPurple,
    outline = IosColor.Label3Light,
    outlineVariant = IosColor.HairlineLight,
    surfaceTint = IosColor.SysBlue,
)

fun ColorScheme.toPureBlack(): ColorScheme = copy(
    background = Color.Black,
    surface = Color.Black,
    surfaceDim = Color.Black,
    surfaceContainerLowest = Color.Black,
    surfaceContainer = Color.Black,
    surfaceContainerLow = Color(0xFF060606),
    surfaceContainerHigh = Color(0xFF0B0B0B),
    surfaceContainerHighest = Color(0xFF121212),
    surfaceBright = Color(0xFF141414),
    surfaceVariant = Color(0xFF1A1A1A),
    surfaceTint = Color.Black,
)

@Composable
fun ColorScheme.filterChipColors(containerColor: Color = Color.Transparent): SelectableChipColors =
    FilterChipDefaults.filterChipColors(
        containerColor = containerColor,
        selectedContainerColor = primaryContainer,
        selectedLabelColor = onPrimaryContainer,
    )
