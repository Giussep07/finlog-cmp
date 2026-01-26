package dev.giussepr.finlog.feature_icon_picker.data

import dev.giussepr.finlog.feature_icon_picker.domain.IconPickerRepository
import dev.giussepr.finlog.feature_icon_picker.domain.model.Icon
import finlog.composeapp.generated.resources.Res
import kotlinx.serialization.json.Json

class IconPickerRepositoryImpl(private val json: Json): IconPickerRepository {
    override suspend fun getIcons(): List<Icon> {
        val jsonString = Res.readBytes("files/finlog_icons.json").decodeToString()
        val icons = json.decodeFromString<List<Icon>>(jsonString)
        return icons
    }
}