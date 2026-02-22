package com.example.assignment3q4.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.assignment3q4.ui.theme.Assignment3Q4Theme

/**
 * Q4: Responsive Layout – Phone vs Tablet
 *
 * Requirements:
 * - Narrow: single Column; Wide: Row with left pane (nav/options) + right pane (detail)
 * - BoxWithConstraints or window size classes
 * - NavigationRail or NavigationDrawer (or custom left pane with ListItem) for wide mode; 6+ M3 components
 * - weight(), fillMaxHeight(); one of verticalScroll, LazyColumn, LazyVerticalGrid
 */
@Composable
fun ResponsiveScreen() {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Text("Build responsive layout: Column on phone, Row (nav + detail) on tablet.", style = MaterialTheme.typography.bodyMedium)
    }
}

@Preview(showBackground = true)
@Composable
fun ResponsiveScreenPreview() { Assignment3Q4Theme { ResponsiveScreen() } }
