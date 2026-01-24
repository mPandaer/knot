package com.pandaer.knot.domain.model

/**
 * Predefined color palette for tags.
 * Colors are Material Design 3 compliant hex strings.
 */
object TagPalette {

    /**
     * Available tag colors as hex strings.
     * A curated selection of Material Design 3 colors for visual consistency and accessibility.
     */
    private val colors = listOf(
        "#F44336", // Red
        "#E91E63", // Pink
        "#9C27B0", // Purple
        "#673AB7", // Deep Purple
        "#3F51B5", // Indigo
        "#2196F3", // Blue
        "#03A9F4", // Light Blue
        "#00BCD4", // Cyan
        "#009688", // Teal
        "#4CAF50", // Green
        "#8BC34A", // Light Green
        "#CDDC39", // Lime
        "#FFC107", // Amber
        "#FF9800", // Orange
        "#FF5722", // Deep Orange
        "#795548", // Brown
        "#607D8B", // Blue Grey
    )

    /**
     * Returns a random color from the palette.
     * Used for auto-assigning colors when creating new tags.
     *
     * @return A hex color string (e.g., "#F44336")
     */
    fun getRandomColor(): String = colors.random()

    /**
     * Returns all available colors in the palette.
     *
     * @return List of hex color strings
     */
    fun getAllColors(): List<String> = colors.toList()

    /**
     * Validates if a color string is in the predefined palette.
     *
     * @param colorHex The hex color string to validate
     * @return true if the color is in the palette, false otherwise
     */
    fun isValidColor(colorHex: String): Boolean = colorHex in colors
}
