package com.example.jettriviachris.component

import android.R
import android.util.Log
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonDefaults.buttonColors

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults

import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.Paragraph
import androidx.compose.ui.text.ParagraphStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jettriviachris.model.QuestionItem
import com.example.jettriviachris.screens.QuestionViewModel
import com.example.jettriviachris.util.AppColors

@Composable
fun Questions(viewModel: QuestionViewModel) {

    val data = viewModel.data.value
    val questionIndex = remember { mutableStateOf(0) }

    when {

        data.loading == true -> {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        !data.data.isNullOrEmpty() -> {

            val questions = data.data!!
            val question = questions[questionIndex.value]

            QuestionDisplay(
                question = question,
                questionIndex = questionIndex,
                viewModel = viewModel,
                onNextClicked = {

                    if (questionIndex.value < questions.lastIndex) {
                        questionIndex.value++
                    }
                }
            )
        }

        else -> {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No Questions Found")
            }
        }
    }
}

@Composable
fun QuestionDisplay(
    question: QuestionItem,
    questionIndex: MutableState<Int>,
    viewModel: QuestionViewModel,
    onNextClicked: () -> Unit
) {

    val choicesState = remember(question) {
        question.choices?.toMutableList() ?: mutableListOf()
    }

    val answerState = remember(question) {
        mutableStateOf<Int?>(null)
    }

    val correctAnswerState = remember(question) {
        mutableStateOf(false)
    }

    val updateAnswer: (Int) -> Unit = { index ->

        answerState.value = index

        correctAnswerState.value =
            choicesState[index] == question.answer
    }

    val pathEffect = PathEffect.dashPathEffect(
        floatArrayOf(10f, 10f),
        0f
    )

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(4.dp),
        color = AppColors.mDarkPurple
    ) {

        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            if (questionIndex.value >= 3) ShowProgress(score = questionIndex.value)

            QuestionTracker(
                counter = questionIndex.value,
                outOf = viewModel.getTotalQuestionCount()
            )

            Spacer(modifier = Modifier.height(10.dp))

            DrawDotterLine(pathEffect)

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = question.question,
                modifier = Modifier.padding(6.dp),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.mOffWhite
            )

            Spacer(modifier = Modifier.height(20.dp))

            choicesState.forEachIndexed { index, answerText ->

                val backgroundColor =
                    when {
                        answerState.value == null -> Color.Transparent

                        index == answerState.value &&
                                correctAnswerState.value -> {
                            Color.Green.copy(alpha = 0.2f)
                        }

                        index == answerState.value &&
                                !correctAnswerState.value -> {
                            Color.Red.copy(alpha = 0.2f)
                        }

                        else -> Color.Transparent
                    }

                Row(
                    modifier = Modifier
                        .padding(3.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(15.dp))
                        .background(backgroundColor)
                        .border(
                            width = 2.dp,
                            color = AppColors.mLightGray,
                            shape = RoundedCornerShape(15.dp)
                        )
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    RadioButton(
                        selected = (answerState.value == index),
                        onClick = {
                            updateAnswer(index)
                        }
                    )

                    Text(
                        text = answerText,
                        color = AppColors.mOffWhite,
                        fontSize = 16.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = onNextClicked,
                modifier = Modifier.align(Alignment.CenterHorizontally),
                shape = RoundedCornerShape(34.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.mLightGray
                )
            ) {
                Text("Next")
            }
        }
    }
}


@Composable
fun QuestionTracker(
    counter: Int = 10,
    outOf: Int = 100
) {

    Text(
        text = buildAnnotatedString {

            withStyle(
                style = SpanStyle(
                    color = AppColors.mLightGray,
                    fontSize = 20.sp
                )
            ) {
                append("Question ")
            }

            withStyle(
                style = SpanStyle(
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 27.sp
                )
            ) {
                append("$counter")
            }

            withStyle(
                style = SpanStyle(
                    color = AppColors.mLightGray,
                    fontSize = 20.sp
                )
            ) {
                append("/$outOf")
            }
        },Modifier.padding(20.dp)
    )
}


@Composable
fun DrawDotterLine(pathEffect: PathEffect){
    Canvas(modifier = Modifier
        .fillMaxWidth()
        .height(1.dp)){
        drawLine(
            color = AppColors.mLightGray,
            start = Offset(0f,0f),
            end = Offset(size.width, y = 0f),
            pathEffect = pathEffect)
    }
}


@Preview
@Composable
fun ShowProgress(score: Int = 12){

    val gradient = Brush.linearGradient(listOf(
        Color(0xFFF95075), Color(0xFFBE6BE5)))

    val progressFactor by remember(score) { mutableStateOf(score*0.005f) }
    //creazione container
    Row(modifier = Modifier
        .padding(3.dp)
        .fillMaxWidth()
        .height(45.dp)
        .border(width = 4.dp,
            brush = Brush.linearGradient(
                colors = listOf(AppColors.mLightBlue, AppColors.mLightPurple)),
            shape = RoundedCornerShape(34.dp))
        .clip(RoundedCornerShape(
            topStartPercent = 50,
            topEndPercent = 50,
            bottomEndPercent = 50,
            bottomStartPercent = 50))
        .background(Color.Transparent),
        verticalAlignment = Alignment.CenterVertically){

        //barra di progresso dentro il container
        Button(
            modifier = Modifier.fillMaxWidth(progressFactor)
                .background(brush = gradient),
            onClick = {},
            contentPadding = PaddingValues(1.dp),
            enabled = false,
            elevation = null,
            colors = buttonColors(
                containerColor = Color.Transparent,
                disabledContainerColor = Color.Transparent
            )) {
            Text(text = (score*10).toString(),
                modifier = Modifier.clip(RoundedCornerShape(23.dp))
                    .fillMaxHeight(0.87f)
                    .fillMaxWidth()
                    .padding(6.dp),
                color = AppColors.mOffWhite,
                textAlign = TextAlign.Center)

        }
    }
}

