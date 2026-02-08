package com.example.district

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.district.ui.screen.JobScreen
import com.example.district.ui.theme.DistrictTheme
import com.example.district.ui.viewModel.JobViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
                DistrictTheme {
                    val viewModel: JobViewModel = viewModel()
                    JobScreen(viewModel)
                }
        }
    }
}

