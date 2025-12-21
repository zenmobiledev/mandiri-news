package com.mobbelldev.mandirinews.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.mobbelldev.mandirinews.ui.screen.main.MainScreen

@Composable
fun NavigationRoot(modifier: Modifier = Modifier) {
    val backStack = remember { mutableStateListOf<Any>(Route.NewsList) }

    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        entryProvider = { key ->
            when (key) {
                is Route.NewsList -> {
                    NavEntry(key) {
                        MainScreen()
                    }
                }

                else -> NavEntry(Unit) { Text(text = "Not Found") }
            }
        },
    )
}