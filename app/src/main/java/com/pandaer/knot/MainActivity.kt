package com.pandaer.knot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.pandaer.knot.presentation.input.InputViewModel
import com.pandaer.knot.presentation.timeline.TimelineViewModel
import com.pandaer.knot.ui.components.InputBar
import com.pandaer.knot.ui.components.TimelineScreen
import com.pandaer.knot.ui.theme.KnotTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KnotTheme {
                KnotApp()
            }
        }
    }
}

@Composable
fun KnotApp(
    timelineViewModel: TimelineViewModel = hiltViewModel(),
    inputViewModel: InputViewModel = hiltViewModel()
) {
    val timelineUiState by timelineViewModel.uiState.collectAsState()
    val inputUiState by inputViewModel.uiState.collectAsState()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
    ) { paddingValues ->
        androidx.compose.foundation.layout.Box(modifier = Modifier.padding(paddingValues)) {
            TimelineScreen(
                uiState = timelineUiState,
                onToggleTodo = { item ->
                    timelineViewModel.onToggleTodoStatus(item.id)
                }
            )

            androidx.compose.foundation.layout.Box(
                modifier = Modifier.align(Alignment.BottomCenter)
            ) {
                InputBar(
                    text = inputUiState.text,
                    type = inputUiState.type,
                    onTextChange = inputViewModel::onTextChanged,
                    onTypeChange = inputViewModel::onTypeChanged,
                    onSubmit = inputViewModel::onSubmit
                )
            }
        }
    }
}