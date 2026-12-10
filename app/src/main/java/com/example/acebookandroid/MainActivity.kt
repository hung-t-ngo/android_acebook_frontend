package com.example.acebookandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.example.acebookandroid.ui.theme.AcebookAndroidTheme
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AcebookAndroidTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val viewModel: AcebookViewModel = viewModel()

                    if (viewModel.isLoggedIn) {
                        Text("Logged in as ${viewModel.username}", Modifier.padding(innerPadding))
                    } else {
                        LoginScreen(viewModel, Modifier.padding(innerPadding))
                    }
                }
            }
        }
    }
}