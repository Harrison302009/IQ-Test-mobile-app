package com.example.iqtest.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.iqtest.Timer
import com.example.iqtest.timeHolder

@Composable
fun EnglishPage(navControl: NavController) {
    Timer(onFinish = { println("Yo") })
    Box(modifier = Modifier
        .fillMaxSize()
        .background(
            brush = Brush.linearGradient(
                colors = listOf(MaterialTheme.colorScheme.background, Color(0xFF3949AB)),
                start = Offset(0f, 0f),
                end = Offset(1000f, 1000f)
            )
        )) {
        Column {
            Column(modifier = Modifier.fillMaxWidth().height(22.dp), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = timeHolder, style = MaterialTheme.typography.labelMedium)
            }
            Text(text = "Answer all questions", style = MaterialTheme.typography.labelLarge)
            Spacer(modifier = Modifier.size(10.dp))
            val context = QuestionComponent()
            context.Questions(subject = "English")
        }
    }
}