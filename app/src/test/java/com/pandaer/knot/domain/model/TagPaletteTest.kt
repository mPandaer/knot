package com.pandaer.knot.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests for TagPalette.
 */
class TagPaletteTest {

    @Test
    fun `getRandomColor returns a valid hex color`() {
        val color = TagPalette.getRandomColor()

        // Verify it's a valid 6-digit hex color with # prefix
        assertTrue("Color should start with #", color.startsWith("#"))
        assertEquals("Color should be 7 characters long", 7, color.length)
        assertTrue("Color should contain only hex digits after #",
            color.substring(1).all { it in '0'..'9' || it in 'A'..'F' })
    }

    @Test
    fun `getRandomColor returns a color from the palette`() {
        val allColors = TagPalette.getAllColors()
        val randomColor = TagPalette.getRandomColor()

        assertTrue("Random color should be in the palette", randomColor in allColors)
    }

    @Test
    fun `getAllColors returns non-empty list`() {
        val colors = TagPalette.getAllColors()

        assertTrue("Palette should not be empty", colors.isNotEmpty())
    }

    @Test
    fun `getAllColors returns expected colors`() {
        val colors = TagPalette.getAllColors()

        // Verify some expected Material Design colors are present
        assertTrue("Should contain Red", "#F44336" in colors)
        assertTrue("Should contain Blue", "#2196F3" in colors)
        assertTrue("Should contain Green", "#4CAF50" in colors)
    }

    @Test
    fun `isValidColor returns true for valid palette colors`() {
        assertTrue("Should be valid color", TagPalette.isValidColor("#F44336"))
        assertTrue("Should be valid color", TagPalette.isValidColor("#2196F3"))
        assertTrue("Should be valid color", TagPalette.isValidColor("#4CAF50"))
    }

    @Test
    fun `isValidColor returns false for invalid colors`() {
        assertTrue("Should be invalid color", !TagPalette.isValidColor("#000000"))
        assertTrue("Should be invalid color", !TagPalette.isValidColor("FFFFFF"))
        assertTrue("Should be invalid color", !TagPalette.isValidColor("invalid"))
        assertTrue("Should be invalid color", !TagPalette.isValidColor("#ZZZZZZ"))
    }
}
