package dev.giussepr.finlog.feature_category.presentation.category_list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.giussepr.finlog.core.theme.FinlogTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CategoryListScreen(
    onCreateCategoryClick: () -> Unit = {}
) {
    Box {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // TODO: list categories
        }
        FloatingActionButton(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            elevation = FloatingActionButtonDefaults.elevation(3.dp),
            onClick = onCreateCategoryClick,
            content = {
                Icon(Icons.Filled.Add, "Add Category")
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    FinlogTheme {
        CategoryListScreen()
    }
}