package com.example.phoneusagetracker.ui.theme

import androidx.compose.runtime.Composable
import com.example.phoneusagetracker.AppTheme

@Composable
fun PhoneusageTrackerTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    AppTheme(content = content)
}
