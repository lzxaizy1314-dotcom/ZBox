package com.github.tvbox.osc.ui.navbar

import com.github.tvbox.osc.ui.WindowWidthClass

object NavMetrics {

    const val SURFACE_RAIL_WIDTH_DP = 80

    // 手机端 iOS 悬空胶囊底栏：64dp 高 + 12dp 底距 = 76dp 页面需让出的高度。
    const val IOS_TAB_BAR_HEIGHT_DP = 64
    const val IOS_TAB_BAR_MARGIN_DP = 12
    const val IOS_TAB_BAR_RESERVE_DP = IOS_TAB_BAR_HEIGHT_DP + IOS_TAB_BAR_MARGIN_DP

    fun axisFor(widthClass: WindowWidthClass): NavAxis =
        if (widthClass == WindowWidthClass.Compact) NavAxis.Horizontal else NavAxis.Vertical

    fun actionSlotFor(tabCount: Int): Int = tabCount / 2

    // 横向导航为悬空胶囊，不占 Scaffold 高度；纵向（宽屏）仍是左侧 NavigationRail 的宽度。
    fun reserveDp(axis: NavAxis): Int =
        if (axis == NavAxis.Vertical) SURFACE_RAIL_WIDTH_DP else 0
}
