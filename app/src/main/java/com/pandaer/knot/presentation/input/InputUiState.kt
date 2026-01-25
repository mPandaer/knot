package com.pandaer.knot.presentation.input

import com.pandaer.knot.domain.model.ItemType

/**
 * UI State for the bottom input bar.
 * Manages the input text, item type selection, and submit enablement.
 */
data class InputUiState(
    val text: String = "",
    val type: ItemType = ItemType.NOTE,
    val isSubmitEnabled: Boolean = false,
    val error: String? = null
)
