package com.example.acebookandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.acebookandroid.ui.theme.AcebookAndroidTheme
import kotlinx.serialization.Serializable

@Serializable
data object Login : NavKey

@Serializable
data object Feed : NavKey

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AcebookAndroidTheme {
                App()
            }
        }
    }
}

@Composable
fun App() {
    val viewModel: ViewModel = viewModel()
    FeedScreen(viewModel)
}
