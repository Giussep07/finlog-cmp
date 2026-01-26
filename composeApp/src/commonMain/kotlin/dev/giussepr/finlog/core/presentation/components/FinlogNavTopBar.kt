@file:OptIn(ExperimentalMaterial3Api::class)

package dev.giussepr.finlog.core.presentation.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.giussepr.finlog.core.theme.FinlogTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun FinlogNavTopBar(title: String, onNavigateBack: () -> Unit = {}) {
    TopAppBar(
        navigationIcon = {
            IconButton(
                onClick = onNavigateBack
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                    contentDescription = "Navigate back",
                )
            }
        },
        title = {
            Text(
                modifier = Modifier.padding(start = 4.dp),
                text = title,
                color = MaterialTheme.colorScheme.onBackground
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
            titleContentColor = MaterialTheme.colorScheme.onBackground
        )
    )
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    FinlogTheme {
        Scaffold(
            modifier = Modifier
                .fillMaxSize(),
            topBar = {
                FinlogNavTopBar(
                    title = "Finlog Nav Top Bar"
                )
            }
        ) {

        }
    }
}
