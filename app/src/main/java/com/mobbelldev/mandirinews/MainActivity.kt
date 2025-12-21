package com.mobbelldev.mandirinews

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import com.mobbelldev.mandirinews.navigation.NavigationRoot
import com.mobbelldev.mandirinews.ui.screen.main.viewmodel.MainViewModel
import com.mobbelldev.mandirinews.ui.theme.MandiriNewsTheme
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val viewModel: MainViewModel by viewModel()

        setContent {
            MandiriNewsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LaunchedEffect(Unit) {
                        viewModel
                    }

                    NavigationRoot(modifier = Modifier.padding(paddingValues = innerPadding))
                }
            }
        }
    }
}