package dev.giussepr.finlog.feature_category.presentation.category_create.presentation

import androidx.lifecycle.ViewModel
import dev.giussepr.finlog.core.presentation.uitls.randomPastelHex
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CategoryCreateViewModel : ViewModel() {
    private val _state = MutableStateFlow(CategoryCreateUiState())
    val state = _state.asStateFlow()

    init {
        loadDefaultData()
    }

    fun handleIntent(intent: CategoryCreateUiIntent) {
        when (intent) {
            is CategoryCreateUiIntent.OnIconSelected -> {
                _state.update {
                    it.copy(iconSelected = intent.iconName)
                }
            }

            is CategoryCreateUiIntent.OnColorSelected -> {
                _state.update {
                    if (intent.color == CUSTOM_ICON_NAME) {
                        it.copy(colorSelected = CUSTOM_ICON_NAME, shuffleColor = randomPastelHex())
                    } else {
                        it.copy(colorSelected = intent.color, shuffleColor = "")
                    }
                }
            }
        }
    }

    private fun loadDefaultData() {
        val icons = mapOf(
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
        )
        val colors = mapOf(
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
        )
        _state.update {
            it.copy(defaultIcons = icons, defaultColors = colors)
        }
    }

    companion object {
        const val CUSTOM_ICON_NAME = "custom_icon"
    }

}
