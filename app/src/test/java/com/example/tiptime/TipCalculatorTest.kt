package com.example.tiptime

import org.junit.Assert.assertEquals
import org.junit.Test

class TipCalculatorTest {

    @Test
    fun calculateTip_15Percent_100Bill_returns15() {
        val result = calculateTip(amount = 100.0)
        assertEquals("$15.00", result)
    }

    @Test
    fun calculateTip_20Percent_50Bill_returns10() {
        val result = calculateTip(amount = 50.0, tipPercent = 20.0)
        assertEquals("$10.00", result)
    }

    @Test
    fun calculateTip_10Percent_30Bill_returns3() {
        val result = calculateTip(amount = 30.0, tipPercent = 10.0)
        assertEquals("$3.00", result)
    }

    @Test
    fun calculateTip_roundUp_15Percent_10_50_returns1_65() {
        val result = calculateTip(amount = 10.5, tipPercent = 15.0, roundUp = true)
        assertEquals("$1.65", result)
    }

    @Test
    fun calculateTip_zeroAmount_returns0() {
        val result = calculateTip(amount = 0.0)
        assertEquals("$0.00", result)
    }
}