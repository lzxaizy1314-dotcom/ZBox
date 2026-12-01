package com.github.tvbox.osc.ui.theme

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** iOS 风格设计 token，与原型 avbox-ios-prototype.html 的 :root 一一对应。 */
object IosColor {
    val SysBlue = Color(0xFF0A84FF)
    val SysBluePress = Color(0xFF0069D9)
    val SysRed = Color(0xFFFF453A)
    val SysGreen = Color(0xFF30D158)
    val SysOrange = Color(0xFFFF9F0A)
    val SysPurple = Color(0xFFBF5AF2)
    val SysTeal = Color(0xFF64D2FF)
    val SysPink = Color(0xFFFF375F)

    // 深色模式标签色
    val Label = Color(0xF5FFFFFF)
    val Label2 = Color(0x9EFFFFFF)
    val Label3 = Color(0x5CFFFFFF)
    val Hairline = Color(0x14FFFFFF)
    val Glass = Color(0xB81E1E26)
    val Surface = Color(0xFF1C1C22)
    val Surface2 = Color(0xFF26262E)
    val BgDark = Color(0xFF0B0B0F)
    val BgElevDark = Color(0xFF131318)

    // 浅色模式标签色（跟随系统浅色时使用）
    val LabelLight = Color(0xF2000000)
    val Label2Light = Color(0x99000000)
    val Label3Light = Color(0x4D000000)
    val HairlineLight = Color(0x1F000000)
    val GlassLight = Color(0xCCF7F7FA)
    val SurfaceLight = Color(0xFFFFFFFF)
    val Surface2Light = Color(0xFFF2F2F7)
    val BgLight = Color(0xFFF2F2F7)
    val BgElevLight = Color(0xFFF7F7FA)
}

object IosRadius {
    val xs = 8.dp
    val sm = 12.dp
    val md = 16.dp
    val lg = 20.dp
    val xl = 28.dp
    val pill = 999.dp

    fun pill() = RoundedCornerShape(percent = 50)
    fun card() = RoundedCornerShape(md)
    fun sheet() = RoundedCornerShape(topStart = xl, topEnd = xl)
}

object IosSpacing {
    val s1 = 4.dp
    val s2 = 8.dp
    val s3 = 12.dp
    val s4 = 16.dp
    val s5 = 20.dp
    val s6 = 24.dp
    val s8 = 32.dp
}

object IosFont {
    val largeTitle = 34.sp
    val title1 = 28.sp
    val title2 = 22.sp
    val title3 = 20.sp
    val headline = 17.sp
    val body = 17.sp
    val callout = 16.sp
    val subhead = 15.sp
    val footnote = 13.sp
    val caption = 12.sp
    val caption2 = 11.sp
}

object IosMotion {
    const val FAST_MS = 180
    const val BASE_MS = 300
    const val SLOW_MS = 420
    const val SPRING_MS = 520

    /** iOS 减速曲线 cubic-bezier(.22,1,.36,1) */
    val EaseOut: Easing = CubicBezierEasing(0.22f, 1f, 0.36f, 1f)

    /** iOS 回弹 cubic-bezier(.34,1.56,.64,1) */
    val EaseSpring: Easing = CubicBezierEasing(0.34f, 1.56f, 0.64f, 1f)

    /** 对应 Compose spring，用于按压回弹 / 区块扩散。 */
    fun <T> springSpec() = spring<T>(
        dampingRatio = Spring.DampingRatioMediumBouncy,
        stiffness = Spring.StiffnessMediumLow,
    )
}
