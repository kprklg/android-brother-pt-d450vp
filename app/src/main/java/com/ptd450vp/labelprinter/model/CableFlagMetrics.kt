package com.ptd450vp.labelprinter.model

import kotlin.math.roundToInt

/** Shared geometry and limits for [LabelBlock.CableFlagBlock]. Pure Kotlin for unit tests. */
object CableFlagMetrics {
    /** Length of each printed half (the visible flag wing), millimetres. */
    const val HALF_LENGTH_MM = 35f

    const val DEFAULT_DIAMETER_MM = 5.5f
    const val MIN_DIAMETER_MM = 2f
    const val MAX_DIAMETER_MM = 15f

    /** Typical UTP Cat5e/Cat6 cable diameters (mm) shown as quick presets in the editor. */
    val PRESET_DIAMETERS_MM = listOf(5.0f, 5.5f, 6.0f)

    fun sanitizeDiameter(diameterMm: Float): Float =
        diameterMm.coerceIn(MIN_DIAMETER_MM, MAX_DIAMETER_MM)

    fun gapPx(diameterMm: Float, dotsPerMm: Float = TapeWidth.DOTS_PER_MM): Int =
        (sanitizeDiameter(diameterMm) * dotsPerMm).roundToInt()

    fun halfWidthPx(dotsPerMm: Float = TapeWidth.DOTS_PER_MM): Int =
        (HALF_LENGTH_MM * dotsPerMm).roundToInt()

    fun totalWidthPx(diameterMm: Float, dotsPerMm: Float = TapeWidth.DOTS_PER_MM): Int =
        halfWidthPx(dotsPerMm) * 2 + gapPx(diameterMm, dotsPerMm)

    fun totalLengthMm(diameterMm: Float): Float =
        HALF_LENGTH_MM * 2 + sanitizeDiameter(diameterMm)
}
