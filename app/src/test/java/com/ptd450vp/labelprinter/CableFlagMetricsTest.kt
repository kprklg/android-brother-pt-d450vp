package com.ptd450vp.labelprinter

import com.ptd450vp.labelprinter.model.CableFlagMetrics
import com.ptd450vp.labelprinter.model.TapeWidth
import org.junit.Assert.assertEquals
import org.junit.Test

class CableFlagMetricsTest {

    @Test
    fun geometryAt180DpiMatchesTwistedPairFlag() {
        val dots = TapeWidth.DOTS_PER_MM
        // 35 mm half -> 248 px, 5.5 mm gap -> 39 px, total 535 px (~75.5 mm)
        assertEquals(248, CableFlagMetrics.halfWidthPx(dots))
        assertEquals(39, CableFlagMetrics.gapPx(5.5f, dots))
        assertEquals(535, CableFlagMetrics.totalWidthPx(5.5f, dots))
        assertEquals(75.5f, CableFlagMetrics.totalLengthMm(5.5f), 0.001f)
    }

    @Test
    fun diameterIsClampedToSafeLimits() {
        assertEquals(2f, CableFlagMetrics.sanitizeDiameter(0.1f), 0f)
        assertEquals(15f, CableFlagMetrics.sanitizeDiameter(50f), 0f)
        assertEquals(5.5f, CableFlagMetrics.sanitizeDiameter(5.5f), 0f)
        assertEquals(listOf(5.0f, 5.5f, 6.0f), CableFlagMetrics.PRESET_DIAMETERS_MM)
    }
}
