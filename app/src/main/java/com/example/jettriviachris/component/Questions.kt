package com.example.jettriviachris.component

import android.util.Log
import androidx.compose.runtime.Composable
import com.example.jettriviachris.screens.QuestionViewModel

@Composable
fun Questions(viewModel: QuestionViewModel) {
    val questions = viewModel.data.value.data?.toMutableList()
    if (viewModel.data.value.loading == true){
        Log.d("Loading", "Questions: ...Loading... ")
    }else{
        Log.d("Loading", "Questions: Loading STOPPED..")
        questions?.forEach { questionItem ->
            Log.d("Result", "Questions: ${questionItem.question}")
        }
    }


}