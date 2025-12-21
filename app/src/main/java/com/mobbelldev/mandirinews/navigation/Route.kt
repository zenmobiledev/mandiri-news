package com.mobbelldev.mandirinews.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey {
    @Serializable
    data object NewsList : Route, NavKey
}