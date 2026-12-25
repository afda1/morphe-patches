package org.ungoogled.waze;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Waze map palette presets for the Google Maps and Apple Maps map themes. Waze's map colours live in the
 * Palette table of its skin Lua files (skin_values.day.lua / skin_values.night.lua); the rest of those files
 * derives road fills, strokes and label shades from those entries. Each preset is a key -> six hex digits
 * (or eight when the colour carries an alpha byte) replacement for the Palette table. Values are measured
 * from the apps' current styles (neither publishes official map colours); see the PR description.
 */
final class MapThemes {
    private MapThemes() {}

    private static final Pattern HEX = Pattern.compile("[0-9A-F]{6}([0-9A-F]{2})?");

    private static final Map<String, String> GOOGLE_DAY = preset(
            "map_background", "F5F3F3",
            "map_missing", "F5F3F3",
            "labels", "3C4043",
            "labels_strong", "202124",
            "labels_bgcolor", "FFFFFF",
            "oneWay", "3C404366",
            "points", "B8C9FE",
            "selection", "4285F4",
            "freeways", "9EB4D2",
            "primary", "ABBCD6",
            "secondary", "D8E0E7",
            "highways", "ABBCD6",
            "street", "D8E0E7",
            "private", "CFD9E3",
            "trails4x4", "CFD9E3",
            "alleys", "CFD9E3",
            "ramps", "ABBCD6",
            "parking", "ECEEF0",
            "parking_lots", "ECEEF0",
            "parking_lots_pins", "CFD9E3",
            "railroads", "C7D0D7",
            "ferry_stroke", "0A8699",
            "pedestrian", "ECEEF0",
            "trails", "8CD5B7",
            "walkway", "8CD5B7",
            "cities", "F5F3F3",
            "stations", "F0EDED",
            "parks", "C3F1D5",
            "sea", "90DAEE",
            "lakes", "90DAEE",
            "rivers", "90DAEE",
            "label_station", "5F6368",
            "label_cities", "3C4043",
            "label_vegetation", "19865F",
            "label_water", "0A8699",
            "ad_labels_color", "3C4043",
            "ad_labels_outline_color", "FFFFFF",
            "navigation", "4285F4",
            "stop_point", "EA4335",
            "alt_color_1", "34A853",
            "alt_color_2", "4285F4",
            "alt_color_3", "FBBC04",
            "alt_color_current", "4285F4"
    );

    private static final Map<String, String> GOOGLE_NIGHT = preset(
            "map_background", "19283E",
            "map_missing", "19283E",
            "labels", "D2D8E0",
            "labels_strong", "E8EAED",
            "labels_bgcolor", "142033BF",
            "oneWay", "D2D8E044",
            "points", "8AB4F8",
            "selection", "8AB4F8",
            "freeways", "536685",
            "primary", "485773",
            "secondary", "3C465E",
            "highways", "485773",
            "street", "3C465E",
            "private", "2C384E",
            "trails4x4", "2C384E",
            "alleys", "2C384E",
            "ramps", "485773",
            "parking", "1F2E46",
            "parking_lots", "1F2E46",
            "parking_lots_pins", "2C384E",
            "railroads", "283750",
            "ferry_stroke", "8AB4F8",
            "pedestrian", "1F2E46",
            "trails", "186B66",
            "walkway", "186B66",
            "cities", "19283E",
            "stations", "21314D",
            "parks", "124854",
            "sea", "030E2D",
            "lakes", "030E2D",
            "rivers", "030E2D",
            "label_station", "9AA0A6",
            "label_cities", "D2D8E0",
            "label_vegetation", "81C995",
            "label_water", "8AB4F8",
            "ad_labels_color", "D2D8E0",
            "ad_labels_outline_color", "142033BF",
            "navigation", "8AB4F8",
            "stop_point", "EA4335",
            "alt_color_1", "81C995",
            "alt_color_2", "8AB4F8",
            "alt_color_3", "FDD663",
            "alt_color_current", "8AB4F8"
    );

    private static final Map<String, String> APPLE_DAY = preset(
            "map_background", "F6F4EB",
            "map_missing", "EDEBE6",
            "labels", "6F747B",
            "labels_strong", "1C1C1E",
            "labels_bgcolor", "F9F7F0",
            "oneWay", "6F747B66",
            "points", "007AFF",
            "selection", "007AFF",
            "freeways", "F9D578",
            "primary", "FBF1C4",
            "secondary", "FFFFFF",
            "highways", "FBF1C4",
            "street", "FFFFFF",
            "private", "F0ECE0",
            "trails4x4", "D8EDD0",
            "alleys", "FDFDFD",
            "ramps", "FBF1C4",
            "parking", "E8E8EC",
            "parking_lots", "E8E8EC",
            "parking_lots_pins", "AF52DE",
            "railroads", "C9C9CE",
            "ferry_stroke", "2878B0",
            "pedestrian", "E8E8EC",
            "trails", "D8EDD0",
            "walkway", "FFFFFF",
            "cities", "FEF5E0",
            "stations", "EFEAE0",
            "parks", "C9E9AC",
            "sea", "A7D3EE",
            "lakes", "A7D3EE",
            "rivers", "A7D3EE",
            "label_station", "2F6FD6",
            "label_cities", "1C1C1E",
            "label_vegetation", "2E7D32",
            "label_water", "3A8FC2",
            "ad_labels_color", "6F747B",
            "ad_labels_outline_color", "F9F7F0",
            "navigation", "007AFF",
            "stop_point", "FF3B30",
            "alt_color_1", "34C759",
            "alt_color_2", "007AFF",
            "alt_color_3", "FF9500",
            "alt_color_current", "007AFF"
    );

    private static final Map<String, String> APPLE_NIGHT = preset(
            "map_background", "1C1C1E",
            "map_missing", "222224",
            "labels", "98989D",
            "labels_strong", "EBEBF5",
            "labels_bgcolor", "1C1C1EBF",
            "oneWay", "98989D44",
            "points", "0A84FF",
            "selection", "0A84FF",
            "freeways", "5C5133",
            "primary", "4A4633",
            "secondary", "383840",
            "highways", "4A4633",
            "street", "2F2F33",
            "private", "333336",
            "trails4x4", "1E3329",
            "alleys", "36363A",
            "ramps", "48484A",
            "parking", "252527",
            "parking_lots", "252527",
            "parking_lots_pins", "BF5AF2",
            "railroads", "3A3A3C",
            "ferry_stroke", "3D7EA6",
            "pedestrian", "303033",
            "trails", "1E3329",
            "walkway", "2F2F33",
            "cities", "202022",
            "stations", "252527",
            "parks", "1F3A30",
            "sea", "142A42",
            "lakes", "142A42",
            "rivers", "142A42",
            "label_station", "6F9BFF",
            "label_cities", "E5E5EA",
            "label_vegetation", "4A8A4A",
            "label_water", "5F8FBF",
            "ad_labels_color", "98989D",
            "ad_labels_outline_color", "1C1C1EBF",
            "navigation", "0A84FF",
            "stop_point", "FF453A",
            "alt_color_1", "30D158",
            "alt_color_2", "0A84FF",
            "alt_color_3", "FF9F0A",
            "alt_color_current", "0A84FF"
    );

    /** Whether [theme] is one of the named map palettes (as opposed to stock/black/grey). */
    static boolean isNamed(String theme) {
        return "google".equals(theme) || "apple".equals(theme);
    }

    /** The preset for [theme] in the day or night palette, or null for an unknown theme. */
    static Map<String, String> palette(String theme, boolean night) {
        if ("google".equals(theme)) return night ? GOOGLE_NIGHT : GOOGLE_DAY;
        if ("apple".equals(theme)) return night ? APPLE_NIGHT : APPLE_DAY;
        return null;
    }

    /**
     * Rewrites the Palette colour literals in [lua] for [palette] (key -> 6 hex digits, or 8 with alpha).
     * Matches a key by name only where it is assigned an rgb()/rgba() literal, so Colors entries such as
     * `street = Palette.street` are untouched, and keys that share a prefix (labels/labels_strong,
     * trails/trails4x4) cannot collide.
     */
    static String apply(String lua, Map<String, String> palette) {
        if (lua == null || palette == null || palette.isEmpty()) return lua;
        String out = lua;
        for (Map.Entry<String, String> e : palette.entrySet()) {
            String hex = e.getValue();
            if (hex == null || !HEX.matcher(hex).matches()) continue;
            Pattern p = Pattern.compile("(\\b" + Pattern.quote(e.getKey()) + "\\s*=\\s*)rgba?\\(0x[0-9a-fA-F]{6,8}\\)");
            String colour = (hex.length() == 8 ? "rgba(0x" : "rgb(0x") + hex + ")";
            out = p.matcher(out).replaceAll("$1" + colour);
        }
        return out;
    }

    private static Map<String, String> preset(String... pairs) {
        Map<String, String> m = new LinkedHashMap<>();
        for (int i = 0; i < pairs.length; i += 2) m.put(pairs[i], pairs[i + 1]);
        return Collections.unmodifiableMap(m);
    }
}
