package com.soft.roomdatabasedemo1.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/** The header stays dark in both themes, so its text is always white. */
val HeaderColor = Color(0xFF0B4F6C)

// One color for each field of the add / edit dialog, plus the edit and delete buttons.
val NameColor = Color(0xFF1565C0) // blue
val DepartmentColor = Color(0xFF6A1B9A) // purple
val SalaryColor = Color(0xFF2E7D32) // green
val EditColor = Color(0xFF1565C0) // blue
val DeleteColor = Color(0xFFC62828) // red

private val LightColors = lightColorScheme(
    primary = Color(0xFF0B5C7A),
    onPrimary = Color.White,
    tertiary = Color(0xFFFF8A50),
    onTertiary = Color(0xFF3A1200),
    background = Color(0xFFFFFBF5),
    surface = Color(0xFFFFFBF5),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF8BD0EE),
    onPrimary = Color(0xFF003546),
    tertiary = Color(0xFFFF8A50),
    onTertiary = Color(0xFF3A1200),
)

private val departmentColors = mapOf(
    "engineering" to Color(0xFF1565C0), // blue
    "design" to Color(0xFFAD1457), // pink
    "hr" to Color(0xFF2E7D32), // green
    "finance" to Color(0xFFAD4A00), // orange
    "sales" to Color(0xFF6A1B9A), // purple
)

private val otherColors = listOf(
    Color(0xFF00695C), // teal
    Color(0xFFC62828), // red
    Color(0xFF283593), // indigo
    Color(0xFF6D4C41), // brown
)

/** The same department always gets the same color, including departments you type yourself. */
fun departmentColor(department: String): Color {
    val key = department.lowercase()
    return departmentColors[key] ?: otherColors[key.hashCode().mod(otherColors.size)]
}

@Composable
fun EmployeeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        content = content,
    )
}
