package org.ungoogled.patches.waze

import app.morphe.patcher.patch.BytecodePatch
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.patch.stringOption
import org.ungoogled.patches.waze.WazeConstants.COMPATIBILITY_WAZE

private val MAP_THEMES = mapOf(
    "Stock" to "stock",
    "Black" to "black",
    "Dark grey" to "grey",
    "Google Maps" to "google",
    "Apple Maps" to "apple",
)

/**
 * Map colours without a dark app (issue #126). Only the map's skin changes, written into Waze's own copy of it
 * while Waze runs (Customization.applySkin, as for Map skin and Full black's Black night map); Waze's menus, sheets
 * and buttons keep their colours. Black and Dark grey use Waze's night skin on black or dark grey; Google Maps and
 * Apple Maps rewrite the Palette table in the day files for the day choice and in the night files for the night
 * choice with that app's measured map palette (MapThemes; light in the day slot, dark in the night slot), leaving
 * the editor skins to Waze. Each choice that is not Stock wins over Map skin's day background and Full black's
 * Black night map; Stock leaves the map to them, or to Waze.
 */
@Suppress("unused")
val wazeMapThemePatch: BytecodePatch = bytecodePatch(
    name = "Map theme",
    description = "Black, dark grey, Google Maps or Apple Maps map colours by day or night. Menus keep their colours.",
    default = false,
) {
    compatibleWith(COMPATIBILITY_WAZE)
    dependsOn(wazeCustomizationPatch)

    val day by stringOption(
        key = "day",
        default = "black",
        values = MAP_THEMES,
        title = "Day map",
        description = "Black and dark grey use Waze's night colours; Google Maps and Apple Maps use their day colours.",
        required = true,
    )
    val night by stringOption(
        key = "night",
        default = "black",
        values = MAP_THEMES,
        title = "Night map",
        description = "Stock leaves it to Waze, or to Full black's Black night map; Google Maps and Apple Maps use their night colours.",
        required = true,
    )

    execute {
        for ((what, v) in listOf("day map" to day, "night map" to night)) {
            if (v !in MAP_THEMES.values) throw PatchException("the $what must be one of ${MAP_THEMES.values}, got \"$v\"")
        }
        declareWazeToggle("mapTheme")
        declareWazeValue("mapTheme", "MAP_THEME_DAY", day!!)
        declareWazeValue("mapTheme", "MAP_THEME_NIGHT", night!!)
    }
}
