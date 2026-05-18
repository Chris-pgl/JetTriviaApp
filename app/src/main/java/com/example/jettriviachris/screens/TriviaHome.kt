package com.example.jettriviachris.screens

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.jettriviachris.component.Questions

@Composable
fun TriviaHome( viewModel: QuestionViewModel = hiltViewModel()) {
    Questions(viewModel)
}
