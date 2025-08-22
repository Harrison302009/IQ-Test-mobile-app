package com.example.iqtest.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import com.example.iqtest.ui.theme.JainiPurva

class QuestionComponent () {
    private val subjects = mapOf(
        "English" to listOf(
            "1. Identify the error: 'Neither of the boys have done their homework.'",
            "2. Choose the correct sentence"
        ),
        "Mathematics" to listOf(
            "1. If x + 3 = 7, what is the value of x?",
            "2. What is the next number in the sequence: 2, 4, 8, 16, ....?"
        )
    )
    @Composable
    fun Questions(subject: String) {
        Box {
            val linkedSubject = subjects[subject]
            Text(text = subject, fontFamily = JainiPurva, fontSize = 19.sp, color = Color.White)
            linkedSubject?.forEach { topics ->
                Text(text = topics, style = MaterialTheme.typography.bodySmall.copy(color = Color.White))
            }
        }
    }
}