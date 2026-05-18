package com.example.jettriviachris.repo

import android.util.Log
import com.example.jettriviachris.data.DataOrException
import com.example.jettriviachris.model.QuestionItem
import com.example.jettriviachris.network.QuestionApi
import javax.inject.Inject


class QuestionRepository @Inject constructor(
    private val api: QuestionApi
) {

    suspend fun getAllQuestions(): DataOrException<ArrayList<QuestionItem>, Exception> {
        val result = DataOrException<ArrayList<QuestionItem>, Exception>()

        return try {
            result.loading = true
            result.data = api.getAllQuestions()
            result.loading = false
            result

        } catch (e: Exception) {
            result.e = e
            result.loading = false
            result
        }
    }
}