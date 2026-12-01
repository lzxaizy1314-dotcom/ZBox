package com.github.tvbox.osc.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.github.tvbox.osc.ui.theme.IosColor
import com.github.tvbox.osc.ui.theme.IosMotion

/** 原型 .source-logo 渐变：系统蓝 → #6750FF。 */
val IosSourceLogoGradient: Brush = Brush.linearGradient(
    listOf(IosColor.SysBlue, Color(0xFF6750FF)),
)

/**
 * iOS 按压反馈：按下缩放到 [pressedScale]（原型 :active 的 transform），松开弹回。
 * 无水波纹，对应原型 transition transform var(--t-fast)。
 */
fun Modifier.iosPressScale(
    pressed: Boolean,
    pressedScale: Float = 0.9f,
    modifier: Modifier = Modifier,
): Modifier {
    return modifier.graphicsLayer {
        val s = if (pressed) pressedScale else 1f
        scaleX = s
        scaleY = s
    }
}

/**
 * 一体玻璃工具组（原型 .tool-group）：36dp 高胶囊，玻璃底 + 细描边，
 * 内部按钮平分宽度并以 0.5dp 发丝线分隔。
 */
@Composable
fun IosToolGroup(
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit,
) {
    Row(
        modifier = modifier
            .height(36.dp)
            .clip(RoundedCornerShape(percent = 50))
            .background(IosColor.Glass)
            .border(0.5.dp, IosColor.Hairline, RoundedCornerShape(percent = 50)),
        verticalAlignment = Alignment.CenterVertically,
        content = content,
    )
}

/** 工具组内的单个按钮（原型 .tool-btn）：按压时铺 10% 白底并缩放。 */
@Composable
fun IosToolButton(
    onClick: () -> Unit,
    enabled: Boolean = true,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val bg by androidx.compose.animation.animateColorAsState(
        targetValue = if (pressed) Color.White.copy(alpha = 0.10f) else Color.Transparent,
        animationSpec = tween(IosMotion.FAST_MS),
        label = "toolBtnBg",
    )
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.9f else 1f,
        animationSpec = tween(IosMotion.FAST_MS, easing = IosMotion.EaseOut),
        label = "toolBtnScale",
    )
    Box(
        modifier = modifier
            .height(36.dp)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .clickable(
                interactionSource = interaction,
                indication = null,
                enabled = enabled,
                onClick = onClick,
            )
            .background(bg)
            .padding(horizontal = 20.dp),
        contentAlignment = Alignment.Center,
    ) {
        content()
    }
}

/** iOS 圆形按钮（原型 .round-btn）：玻璃底 + 细描边，按压缩小。 */
@Composable
fun IosRoundButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 36.dp,
    content: @Composable () -> Unit,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.88f else 1f,
        animationSpec = tween(IosMotion.FAST_MS, easing = IosMotion.EaseOut),
        label = "roundBtnScale",
    )
    Box(
        modifier = modifier
            .size(size)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .background(IosColor.Glass, CircleShape)
            .border(0.5.dp, IosColor.Hairline, CircleShape)
            .clickable(
                interactionSource = interaction,
                indication = null,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
        content = { content() },
    )
}

/** 原型 .source-capsule 的玻璃胶囊容器：36dp 高、玻璃底 + 细描边，按压缩放 0.95。 */
@Composable
fun IosSourceCapsule(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable RowScope.(pressed: Boolean) -> Unit,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.95f else 1f,
        animationSpec = tween(IosMotion.FAST_MS, easing = IosMotion.EaseOut),
        label = "sourceCapsuleScale",
    )
    Row(
        modifier = modifier
            .height(36.dp)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .background(IosColor.Glass, RoundedCornerShape(percent = 50))
            .border(0.5.dp, IosColor.Hairline, RoundedCornerShape(percent = 50))
            .clickable(
                interactionSource = interaction,
                indication = null,
                onClick = onClick,
            )
            .padding(start = 8.dp, end = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        content(pressed)
    }
}

