package com.example.jettriviachris.screens

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.util.copy
import com.example.jettriviachris.data.DataOrException
import com.example.jettriviachris.model.QuestionItem
import com.example.jettriviachris.repo.QuestionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuestionViewModel @Inject constructor(
    private val repository: QuestionRepository
) : ViewModel() {

    var data = mutableStateOf(DataOrException<ArrayList<QuestionItem>, Exception>())

    init {
        getAllQuestions()
    }

    private fun getAllQuestions() {
        viewModelScope.launch {
            data.value = data.value.copy(loading = true)

            data.value = repository.getAllQuestions()

            data.value = data.value.copy(loading = false)
        }
    }

    fun getTotalQuestionCount(): Int{
        return data.value.data?.toMutableList()?.size!!
    }
}