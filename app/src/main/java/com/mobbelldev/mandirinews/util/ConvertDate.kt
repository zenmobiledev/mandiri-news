package com.mobbelldev.mandirinews.util

import java.text.SimpleDateFormat
import java.util.Locale


fun String.convertDate(): String {
    return try {
        // publishedAt backend result: 2025-12-19T00:06:00Z
        val input = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.ENGLISH)
        val output = SimpleDateFormat("d MMM, yyyy", Locale.getDefault())
        val date = input.parse(this)
        return date?.let { output.format(it) } ?: "Invalid Date"
    } catch (e: Exception) {
        e.printStackTrace().toString()
    }
}