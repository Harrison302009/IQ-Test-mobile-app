package com.example.iqtest

import android.os.Bundle
import android.util.Log
import kotlinx.coroutines.launch
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.iqtest.components.EnglishPage
import com.example.iqtest.components.QuestionComponent
import com.example.iqtest.ui.theme.GaMaami
import com.example.iqtest.ui.theme.IQTestTheme
import com.example.iqtest.ui.theme.IrishGrover
import fetchData
import kotlinx.coroutines.delay
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IQTestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavigatorSetup(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
var timeHolder = ""

@Composable
fun Timer(onFinish: () -> Unit) {
    var timeLeft = remember { mutableLongStateOf(3_600_000L) }
    LaunchedEffect(key1 = timeLeft.longValue) {
        if (timeLeft.longValue > 0L) {
            delay(1000L)
            timeLeft.longValue -= 1000L
        } else {
            onFinish()
        }
    }
    val hours = (timeLeft.longValue / 1000) / 3600
    val minutes = ((timeLeft.longValue / 1000) % 3600) / 60
    val seconds = (timeLeft.longValue / 1000) % 60
    val formattedTime = String.format(locale = Locale.UK, format = "%02d:%02d:%02d", hours, minutes, seconds)
    timeHolder = formattedTime
}
@Composable
fun NavigatorSetup(modifier: Modifier = Modifier) {
    val navControl = rememberNavController()
    NavHost(navController = navControl, startDestination = "home") {
        composable("home") { LandingPage(name = "Home", navControl = navControl) }
        composable("test") { TestPage(navController = navControl) }
        composable("about") { AboutUsPage(navControl = navControl) }
        composable("english") { EnglishPage(navControl = navControl) }
    }
}
@Composable
fun LandingPage(name: String, modifier: Modifier = Modifier, navControl: NavController) {
    val scope = rememberCoroutineScope()
    Box(modifier = Modifier
        .fillMaxSize()
        .background(
            brush = Brush.linearGradient(
                colors = listOf(MaterialTheme.colorScheme.background, Color(0xFF3949AB)),
                start = Offset(0f, 0f),
                end = Offset(1000f, 1000f)
            )
        )
        .padding(24.dp)) {
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.CenterHorizontally) {
            Row {
                Text(text = "Home", modifier = Modifier.clickable(onClick = { navControl.navigate("home") }, enabled = true, interactionSource = remember { MutableInteractionSource() }))
                Spacer(modifier = Modifier.size(8.dp))
                Text(text = "About Us", modifier = Modifier.clickable(enabled = true, onClick = {navControl.navigate("about")}, interactionSource = remember { MutableInteractionSource() }))
            }
            Text(text = "Test your Intelligence, $name", style = MaterialTheme.typography.titleLarge, fontFamily = GaMaami)
            Spacer(modifier = Modifier.size(4.dp))
            Text(text = "Take a quick IQ test and discover your cognitive strengths", style = MaterialTheme.typography.bodySmall.copy(color = Color.White), fontFamily = IrishGrover, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.size(5.dp))
            Button(onClick = {navControl.navigate("test")}, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surface, contentColor = Color(0xFEEEAEAE)
            )) { Text(text = "Begin Test") }
            Spacer(modifier = Modifier.size(5.dp))
            Button(onClick = {
                scope.launch {
                    val data = fetchData("https://fake-json-api.mock.beeceptor.com/users")
                    android.util.Log.d("IQTest", "data=${data?.take(200)}")
                }
            }, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surface, contentColor = Color(0xFEEEAEAE)
            )) { Text(text = "Fetch Data") }
        }
    }
}

@Composable
fun TestPage(navController: NavController) {
    Box(modifier = Modifier
        .fillMaxSize()
        .background(
            brush = Brush.linearGradient(
                colors = listOf(MaterialTheme.colorScheme.background, Color(0xFF3949AB)),
                start = Offset(0f, 0f),
                end = Offset(1000f, 1000f)
            )
        )) {
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(modifier = Modifier.size(25.dp))
            Text(text = "You will have 60 minutes to answer 60 questions from various departments. Click the button below to start whenever you're ready.", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.size(8.dp))
            Button(onClick = {navController.navigate("english")}) { Text(text = "Start Now") }
        }
    }
}

@Composable
fun AboutUsPage(navControl: NavController) {
    Box(modifier = Modifier
        .fillMaxSize()
        .background(
            brush = Brush.linearGradient(
                colors = listOf(MaterialTheme.colorScheme.background, Color(0xFF3949AB)),
                start = Offset(0f, 0f),
                end = Offset(1000f, 1000f)
            )
        )) {
        Column(modifier = Modifier
            .fillMaxWidth()
            .height(35.dp), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "About Us", style = MaterialTheme.typography.titleLarge.copy(color = Color.Black), fontFamily = GaMaami)
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    IQTestTheme(dynamicColor = false) {
        NavigatorSetup()
    }
}