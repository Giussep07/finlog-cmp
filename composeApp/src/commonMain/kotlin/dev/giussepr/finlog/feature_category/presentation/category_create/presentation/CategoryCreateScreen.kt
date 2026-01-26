package dev.giussepr.finlog.feature_category.presentation.category_create.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Shuffle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.giussepr.finlog.core.presentation.icons.IconResolver
import dev.giussepr.finlog.core.presentation.uitls.hexToColor
import dev.giussepr.finlog.core.theme.FinlogTheme
import dev.giussepr.finlog.core.theme.extendedColors
import dev.giussepr.finlog.feature_category.presentation.category_create.presentation.CategoryCreateViewModel.Companion.CUSTOM_ICON_NAME
import finlog.composeapp.generated.resources.Res
import finlog.composeapp.generated.resources.category_name
import finlog.composeapp.generated.resources.color
import finlog.composeapp.generated.resources.icon
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import kotlin.collections.mapOf

@Composable
fun CategoryCreateRoot() {
    val viewModel: CategoryCreateViewModel = koinViewModel()
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    val intentProcessor = viewModel::handleIntent
    CategoryCreateScreen(
        uiState = uiState,
        onIconClick = {
            intentProcessor(CategoryCreateUiIntent.OnIconSelected(it))
        },
        onColorClick = {
            intentProcessor(CategoryCreateUiIntent.OnColorSelected(it))
        }
    )
}

@Composable
fun CategoryCreateScreen(
    uiState: CategoryCreateUiState,
    onIconClick: (String) -> Unit = {},
    onColorClick: (String) -> Unit = {}
) {
    val categoryNameState = rememberTextFieldState()
    val keyboard = LocalSoftwareKeyboardController.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            OutlinedTextField(
                state = categoryNameState,
                lineLimits = TextFieldLineLimits.SingleLine,
                label = { Text(stringResource(Res.string.category_name)) },
                modifier = Modifier
                    .fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Done
                ),
                onKeyboardAction = KeyboardActionHandler {
                    keyboard?.hide()
                },
                leadingIcon = if (uiState.iconSelected.isNotEmpty()) {
                    {
                        val selectedColor =
                            if (uiState.colorSelected == CUSTOM_ICON_NAME && uiState.shuffleColor.isNotEmpty())
                                uiState.shuffleColor.hexToColor()
                            else
                                uiState.colorSelected.hexToColor()

                        val color = if (uiState.colorSelected.isNotEmpty()) {
                            selectedColor.copy(alpha = 0.1f)
                        } else {
                            MaterialTheme.colorScheme.surfaceContainerHigh
                        }

                        val iconColor = if (uiState.colorSelected.isNotEmpty()) {
                            selectedColor
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }

                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(color)
                                .padding(5.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                modifier = Modifier,
                                imageVector = IconResolver.resolve(
                                    uiState.iconSelected
                                ),
                                contentDescription = null,
                                tint = iconColor
                            )
                        }
                    }
                } else {
                    null
                }
            )
        }

        item {
            SectionHeader(text = stringResource(Res.string.icon))
        }

        items(
            items = uiState.defaultIcons.keys.toList(),
            key = { "icon_row_$it" }
        ) { row ->
            IconGrid(
                row = row,
                uiState = uiState,
                onIconClick = onIconClick,
            )
        }

        item {
            SectionHeader(text = stringResource(Res.string.color))
        }

        items(
            items = uiState.defaultColors.keys.toList(),
            key = { "color_row_$it" }
        ) { row ->
            ColorGrid(
                row = row,
                uiState = uiState,
                onColorClick = onColorClick,
            )
        }
    }
}

@Composable
private fun SectionHeader(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        modifier = modifier
    )
}

@Composable
private fun IconGrid(
    modifier: Modifier = Modifier,
    row: String,
    uiState: CategoryCreateUiState,
    onIconClick: (String) -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        val rowIcons = uiState.defaultIcons.getValue(row)
        rowIcons.forEach { icon ->
            val isSelected = uiState.iconSelected == icon
            val isCustomIcon = icon == CUSTOM_ICON_NAME

            val backgroundColor = when {
                isSelected -> MaterialTheme.colorScheme.primaryContainer
                isCustomIcon -> Color.Transparent
                else -> MaterialTheme.colorScheme.surfaceContainerHigh
            }

            val iconColor = when {
                isSelected -> MaterialTheme.colorScheme.onPrimaryContainer
                else -> MaterialTheme.colorScheme.onSurfaceVariant
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(backgroundColor)
                    .then(
                        if (icon == CUSTOM_ICON_NAME)
                            Modifier
                                .dashedBorder(MaterialTheme.colorScheme.onBackground)
                        else Modifier
                    )
                    .clickable(onClick = {
                        onIconClick(icon)
                    })
                    .padding(8.dp)
            ) {
                if (icon == CUSTOM_ICON_NAME) {
                    Icon(
                        modifier = Modifier
                            .size(24.dp)
                            .align(Alignment.Center),
                        imageVector = Icons.Outlined.Add,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                } else {
                    Icon(
                        modifier = Modifier
                            .size(24.dp)
                            .align(Alignment.Center),
                        imageVector = IconResolver.resolve(icon),
                        contentDescription = null,
                        tint = iconColor
                    )
                }
            }
        }
    }
}

@Composable
private fun ColorGrid(
    modifier: Modifier = Modifier,
    row: String,
    uiState: CategoryCreateUiState,
    onColorClick: (String) -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        val rowColors = uiState.defaultColors.getValue(row)
        rowColors.forEach { color ->
            val isSelected = uiState.colorSelected.equals(color, ignoreCase = true)
            val isCustomColor = color == CUSTOM_ICON_NAME
            val isCustomColorShuffle =
                color == CUSTOM_ICON_NAME && uiState.shuffleColor.isNotEmpty()

            val backgroundColor: Color = when {
                isCustomColorShuffle -> uiState.shuffleColor.hexToColor()
                else -> color.hexToColor()
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(backgroundColor)
                    .then(if (isCustomColor) Modifier.dashedBorder(MaterialTheme.colorScheme.onBackground) else Modifier)
                    .clickable(onClick = {
                        onColorClick(color)
                    })
                    .padding(8.dp)
            ) {
                when {
                    isSelected -> {
                        Icon(
                            modifier = Modifier
                                .size(24.dp)
                                .align(Alignment.Center),
                            imageVector = Icons.Outlined.Check,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }

                    color == CUSTOM_ICON_NAME -> {
                        Icon(
                            modifier = Modifier
                                .size(24.dp)
                                .align(Alignment.Center),
                            imageVector = Icons.Outlined.Shuffle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }
        }
    }
}

private fun Modifier.dashedBorder(color: Color) = drawBehind {
    val pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
    drawRoundRect(
        color = color,
        style = Stroke(width = 3.dp.toPx(), pathEffect = pathEffect),
        cornerRadius = CornerRadius(42.dp.toPx())
    )
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    FinlogTheme {
        val uiState = CategoryCreateUiState(
            defaultIcons = mapOf(
                "first_row" to listOf(
                    "receipt",
                    "receipt_long",
                    "paid",
                    "credit_card",
                    "account_balance",
                    "payments",
                    "palette"
                ),
                "second_row" to listOf(
                    "attach_money",
                    "shopping_cart",
                    "remove_shopping_cart",
                    "store",
                    "directions_car",
                    "home",
                    "category"
                ),
                "third_row" to listOf(
                    "bolt",
                    "flight",
                    "restaurant",
                    "fastfood",
                    "school",
                    "work",
                    CUSTOM_ICON_NAME
                )
            ),
            defaultColors = mapOf(
                "first_row" to listOf(
                    "#DC7269",
                    "#E29044",
                    "#EABB40",
                    "#77D47E",
                    "#6BC9B8",
                    "#6E98F2"
                ),
                "second_row" to listOf(
                    "#818cf8",
                    "#A78BFA",
                    "#F472B6",
                    "#9cafa3",
                    "#6b7280",
                    CUSTOM_ICON_NAME
                )
            ),
            iconSelected = "fastfood",
            colorSelected = "#77D47E"
        )

        CategoryCreateScreen(
            uiState = uiState
        )
    }
}
