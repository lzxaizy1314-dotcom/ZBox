package com.github.tvbox.osc.ui.navbar

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.tvbox.osc.ui.theme.IosColor
import com.github.tvbox.osc.ui.theme.IosMotion
import com.github.tvbox.osc.ui.theme.IosRadius
import kotlin.math.roundToInt

/** iOS 胶囊浮动底栏的单格数据。 */
data class IosTabSlot(
    @DrawableRes val iconRes: Int,
    val label: String,
    val selected: Boolean,
    val isAction: Boolean = false,
    val onClick: () -> Unit,
)

/**
 * 与原型 .tabbar 一一对应：悬空胶囊、玻璃底 + 细描边 + 厚阴影；
 * 选中态为白色 10% 胶囊滑块（弹簧平移 + 宽度缓动），图标上浮、底部系统蓝圆点。
 * 底栏不参与页面布局（调用方给 0 底部占位），由调用方负责贴底与底部安全区。
 */
@Composable
fun IosCapsuleTabBar(
    slots: List<IosTabSlot>,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    var barWidthPx by remember { mutableIntStateOf(0) }
    val padPx = with(density) { 6.dp.toPx() }
    val gapPx = with(density) { 4.dp.toPx() }
    val slotPx = if (slots.isEmpty() || barWidthPx == 0) {
        0f
    } else {
        (barWidthPx - padPx * 2f) / slots.size
    }
    val selectedIndex = slots.indexOfFirst { it.selected }.takeIf { it >= 0 } ?: 0

    Box(
        modifier = modifier
            .widthIn(max = 520.dp)
            .fillMaxWidth()
            .height(64.dp)
            .shadow(elevation = 24.dp, shape = IosRadius.pill(), clip = false)
            .background(IosColor.Glass, IosRadius.pill())
            .border(0.5.dp, IosColor.Hairline, IosRadius.pill())
            .onSizeChanged { barWidthPx = it.width },
    ) {
        if (slotPx > 0f) {
            // 指示器：left = 6dp + index*格宽，宽 = 格宽 - 4dp
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .indicatorBox(
                        targetLeftPx = padPx + selectedIndex * slotPx,
                        targetWidthPx = slotPx - gapPx,
                    )
                    .background(Color.White.copy(alpha = 0.10f), IosRadius.pill()),
            )
        }
        Row(
            modifier = Modifier
                .matchParentSize()
                .padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            slots.forEach { slot ->
                IosTabItem(slot = slot, modifier = Modifier.weight(1f), densityPx = density.density)
            }
        }
    }
}

/** 指示器位移走弹簧，宽度走缓出——对应原型 transform / width 两条独立过渡。 */
@Composable
private fun Modifier.indicatorBox(
    targetLeftPx: Float,
    targetWidthPx: Float,
): Modifier {
    val left by animateFloatAsState(
        targetValue = targetLeftPx,
        animationSpec = IosMotion.springSpec(),
        label = "indicatorLeft",
    )
    val width by animateFloatAsState(
        targetValue = targetWidthPx,
        animationSpec = tween(IosMotion.SLOW_MS, easing = IosMotion.EaseOut),
        label = "indicatorWidth",
    )
    val indicatorWidth = with(LocalDensity.current) { width.toDp() }
    return this
        .offset { IntOffset(left.roundToInt(), 0) }
        .width(indicatorWidth)
        .height(52.dp)
}

@Composable
private fun IosTabItem(slot: IosTabSlot, modifier: Modifier = Modifier, densityPx: Float) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val tint by animateColorAsState(
        targetValue = if (slot.selected) IosColor.Label else IosColor.Label3,
        animationSpec = tween(IosMotion.BASE_MS, easing = IosMotion.EaseOut),
        label = "tabTint",
    )
    val pressScale by animateFloatAsState(
        targetValue = if (pressed) 0.88f else 1f,
        animationSpec = tween(IosMotion.FAST_MS, easing = IosMotion.EaseOut),
        label = "tabPress",
    )
    val dotAlpha by animateFloatAsState(
        targetValue = if (slot.selected) 1f else 0f,
        animationSpec = tween(IosMotion.BASE_MS, easing = IosMotion.EaseOut),
        label = "tabDot",
    )
    val liftPx by animateFloatAsState(
        targetValue = if (slot.selected) -densityPx else 0f,
        animationSpec = IosMotion.springSpec(),
        label = "tabLift",
    )

    Column(
        modifier = modifier
            .graphicsLayer { scaleX = pressScale; scaleY = pressScale }
            .clickable(
                interactionSource = interaction,
                indication = null,
                onClick = slot.onClick,
            )
            .padding(vertical = 2.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(
            painter = painterResource(slot.iconRes),
            contentDescription = slot.label,
            tint = tint,
            modifier = Modifier
                .size(23.dp)
                .graphicsLayer { translationY = liftPx },
        )
        Spacer(Modifier.height(1.dp))
        Text(
            text = slot.label,
            color = tint,
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 0.1.sp,
            maxLines = 1,
        )
        Spacer(Modifier.height(2.dp))
        Box(
            modifier = Modifier
                .size(4.dp)
                .background(IosColor.SysBlue.copy(alpha = dotAlpha), CircleShape),
        )
    }
}
