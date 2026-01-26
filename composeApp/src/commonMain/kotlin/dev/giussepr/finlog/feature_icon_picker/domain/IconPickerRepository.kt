package dev.giussepr.finlog.feature_icon_picker.domain

import dev.giussepr.finlog.feature_icon_picker.domain.model.Icon

interface IconPickerRepository {
    suspend fun getIcons(): List<Icon>
}
