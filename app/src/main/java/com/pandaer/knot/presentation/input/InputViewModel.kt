package com.pandaer.knot.presentation.input

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pandaer.knot.domain.model.ItemType
import com.pandaer.knot.domain.usecase.CreateNoteUseCase
import com.pandaer.knot.domain.usecase.CreateTodoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the bottom input bar.
 * Manages the input text, item type selection, and submit enablement.
 * Handles item creation via use cases.
 *
 * TODO (Phase 4.2): Add tag selection support
 * - Add selectedTags: List<String> to InputUiState
 * - Add onToggleTag(tag: String) method
 * - Pass selected tags to CreateNoteUseCase/CreateTodoUseCase
 *
 * TODO (Phase 4.2): Add reminder support for TODO items
 * - Add remindedAt: Long? to InputUiState
 * - Add onSetReminder(timestamp: Long?) method
 * - Pass remindedAt to CreateTodoUseCase
 */
@HiltViewModel
class InputViewModel @Inject constructor(
    private val createNoteUseCase: CreateNoteUseCase,
    private val createTodoUseCase: CreateTodoUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(InputUiState())
    val uiState: StateFlow<InputUiState> = _uiState.asStateFlow()

    /**
     * Called when the user changes the input text.
     * Updates the text in state and enables/disables submit button.
     */
    fun onTextChanged(text: String) {
        _uiState.value = _uiState.value.copy(
            text = text,
            isSubmitEnabled = text.isNotBlank(),
            error = null // Clear error when user types
        )
    }

    /**
     * Called when the user changes the item type (NOTE or TODO).
     */
    fun onTypeChanged(type: ItemType) {
        _uiState.value = _uiState.value.copy(type = type)
    }

    /**
     * Called when the user submits the input.
     * Creates a note or todo based on the current type.
     *
     * Note: Tags and reminders are hardcoded to empty/null for v1.
     * These will be added in Phase 4.2 (Tag & Reminder UI).
     */
    fun onSubmit() {
        val currentState = _uiState.value

        // Don't submit if text is blank
        if (currentState.text.isBlank()) {
            return
        }

        viewModelScope.launch {
            try {
                when (currentState.type) {
                    ItemType.NOTE -> {
                        // TODO: Pass selected tags in Phase 4.2
                        createNoteUseCase(currentState.text, tags = emptyList())
                    }
                    ItemType.TODO -> {
                        // TODO: Pass selected tags and reminder in Phase 4.2
                        createTodoUseCase(
                            currentState.text,
                            tags = emptyList(),
                            remindedAt = null
                        )
                    }
                }

                // Clear text and error after success
                _uiState.value = InputUiState(
                    type = currentState.type,
                    isSubmitEnabled = false,
                    error = null
                )

            } catch (e: Exception) {
                // Preserve text and show error
                _uiState.value = currentState.copy(
                    error = e.message ?: "Failed to create item"
                )
            }
        }
    }
}
