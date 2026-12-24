package de.Roboter007.moderntabs.color;

import org.jetbrains.annotations.Nullable;

import java.util.HashMap;

public class ColorPresets {

    public static final HashMap<String, SimpleColor> COLOR_PRESETS = new HashMap<>();

    public static final SimpleColor ALICE_BLUE = createPreset("alice_blue", "F0F8FF");
    public static final SimpleColor ANTIQUE_WHITE = createPreset("antique_white", "FAEBD7");
    public static final SimpleColor AQUA = createPreset("aqua", "00FFFF", "cyan");
    public static final SimpleColor AQUAMARINE = createPreset("aquamarine", "7FFFD4");
    public static final SimpleColor AZURE = createPreset("azure", "F0FFFF");
    public static final SimpleColor BEIGE = createPreset("beige", "F5F5DC");
    public static final SimpleColor BISQUE = createPreset("bisque", "FFE4C4");
    public static final SimpleColor BLACK = createPreset("black", "000000");
    public static final SimpleColor BLANCHED_ALMOND = createPreset("blanched_almond", "FFEBCD");
    public static final SimpleColor BLUE = createPreset("blue", "0000FF");
    public static final SimpleColor BLUE_VIOLET = createPreset("blue_violet", "8A2BE2");
    public static final SimpleColor BROWN = createPreset("brown", "A52A2A");
    public static final SimpleColor BURLYWOOD = createPreset("burlywood", "DEB887");
    public static final SimpleColor CADET_BLUE = createPreset("cadet_blue", "5F9EA0");
    public static final SimpleColor CHARTREUSE = createPreset("chartreuse", "7FFF00");
    public static final SimpleColor CHARCOAL = createPreset("charcoal", "36454F");
    public static final SimpleColor CHOCOLATE = createPreset("chocolate", "D2691E");
    public static final SimpleColor CORAL = createPreset("coral", "FF7F50");
    public static final SimpleColor CORNFLOWER_BLUE = createPreset("cornflower_blue", "6495ED");
    public static final SimpleColor CORNSILK = createPreset("cornsilk", "FFF8DC");
    public static final SimpleColor CRIMSON = createPreset("crimson", "DC143C");
    public static final SimpleColor CYAN = AQUA;

    public static final SimpleColor DARK_BLUE = createPreset("dark_blue", "00008B");
    public static final SimpleColor DARK_CYAN = createPreset("dark_cyan", "008B8B");
    public static final SimpleColor DARK_GOLDENROD = createPreset("dark_goldenrod", "B8860B");
    public static final SimpleColor DARK_GRAY = createPreset("dark_gray", "A9A9A9", "dark_grey");
    public static final SimpleColor DARK_GREEN = createPreset("dark_green", "006400");
    public static final SimpleColor DARK_GREY = DARK_GRAY;
    public static final SimpleColor DARK_KHAKI = createPreset("dark_khaki", "BDB76B");
    public static final SimpleColor DARK_MAGENTA = createPreset("dark_magenta", "8B008B");
    public static final SimpleColor DARK_OLIVE_GREEN = createPreset("dark_olive_green", "556B2F");
    public static final SimpleColor DARK_ORANGE = createPreset("dark_orange", "FF8C00");
    public static final SimpleColor DARK_ORCHID = createPreset("dark_orchid", "9932CC");
    public static final SimpleColor DARK_RED = createPreset("dark_red", "8B0000");
    public static final SimpleColor DARK_SALMON = createPreset("dark_salmon", "E9967A");
    public static final SimpleColor DARK_SEA_GREEN = createPreset("dark_sea_green", "8FBC8F");
    public static final SimpleColor DARK_SLATE_BLUE = createPreset("dark_slate_blue", "483D8B");
    public static final SimpleColor DARK_SLATE_GRAY = createPreset("dark_slate_gray", "2F4F4F", "dark_slate_grey");
    public static final SimpleColor DARK_SLATE_GREY = DARK_SLATE_GRAY;
    public static final SimpleColor DARK_TURQUOISE = createPreset("dark_turquoise", "00CED1");
    public static final SimpleColor DARK_VIOLET = createPreset("dark_violet", "9400D3");

    public static final SimpleColor DEEP_PINK = createPreset("deep_pink", "FF1493");
    public static final SimpleColor DEEP_SKY_BLUE = createPreset("deep_sky_blue", "00BFFF");
    public static final SimpleColor DIM_GRAY = createPreset("dim_gray", "696969", "dim_grey");
    public static final SimpleColor DIM_GREY = DIM_GRAY;
    public static final SimpleColor DODGER_BLUE = createPreset("dodger_blue", "1E90FF");
    public static final SimpleColor FIREBRICK = createPreset("firebrick", "B22222");
    public static final SimpleColor FLORAL_WHITE = createPreset("floral_white", "FFFAF0");
    public static final SimpleColor FOREST_GREEN = createPreset("forest_green", "228B22");
    public static final SimpleColor FUCHSIA = createPreset("fuchsia", "FF00FF", "magenta");
    public static final SimpleColor GAINSBORO = createPreset("gainsboro", "DCDCDC");
    public static final SimpleColor GHOST_WHITE = createPreset("ghost_white", "F8F8FF");
    public static final SimpleColor GOLD = createPreset("gold", "FFD700");
    public static final SimpleColor GOLDENROD = createPreset("goldenrod", "DAA520");
    public static final SimpleColor GRAY = createPreset("gray", "808080", "grey");
    public static final SimpleColor GREEN = createPreset("green", "008000");
    public static final SimpleColor GREEN_YELLOW = createPreset("green_yellow", "ADFF2F");
    public static final SimpleColor GREY = GRAY;
    public static final SimpleColor HONEYDEW = createPreset("honeydew", "F0FFF0");
    public static final SimpleColor HOT_PINK = createPreset("hot_pink", "FF69B4");

    public static final SimpleColor INDIAN_RED = createPreset("indian_red", "CD5C5C");
    public static final SimpleColor INDIGO = createPreset("indigo", "4B0082");
    public static final SimpleColor IVORY = createPreset("ivory", "FFFFF0");
    public static final SimpleColor KHAKI = createPreset("khaki", "F0E68C");
    public static final SimpleColor LAVENDER = createPreset("lavender", "E6E6FA");
    public static final SimpleColor LAVENDER_BLUSH = createPreset("lavender_blush", "FFF0F5");
    public static final SimpleColor LAWN_GREEN = createPreset("lawn_green", "7CFC00");
    public static final SimpleColor LEMON_CHIFFON = createPreset("lemon_chiffon", "FFFACD");

    public static final SimpleColor LIGHT_BLUE = createPreset("light_blue", "ADD8E6");
    public static final SimpleColor LIGHT_CORAL = createPreset("light_coral", "F08080");
    public static final SimpleColor LIGHT_CYAN = createPreset("light_cyan", "E0FFFF");
    public static final SimpleColor LIGHT_GOLDENROD_YELLOW = createPreset("light_goldenrod_yellow", "FAFAD2");
    public static final SimpleColor LIGHT_GRAY = createPreset("light_gray", "D3D3D3", "light_grey");
    public static final SimpleColor LIGHT_GREEN = createPreset("light_green", "90EE90");
    public static final SimpleColor LIGHT_GREY = LIGHT_GRAY;
    public static final SimpleColor LIGHT_PINK = createPreset("light_pink", "FFB6C1");
    public static final SimpleColor LIGHT_SALMON = createPreset("light_salmon", "FFA07A");
    public static final SimpleColor LIGHT_SEA_GREEN = createPreset("light_sea_green", "20B2AA");
    public static final SimpleColor LIGHT_SKY_BLUE = createPreset("light_sky_blue", "87CEFA");
    public static final SimpleColor LIGHT_SLATE_GRAY = createPreset("light_slate_gray", "778899", "light_slate_grey");
    public static final SimpleColor LIGHT_SLATE_GREY = LIGHT_SLATE_GRAY;
    public static final SimpleColor LIGHT_STEEL_BLUE = createPreset("light_steel_blue", "B0C4DE");
    public static final SimpleColor LIGHT_YELLOW = createPreset("light_yellow", "FFFFE0");
    public static final SimpleColor LIME = createPreset("lime", "00FF00");
    public static final SimpleColor LIME_GREEN = createPreset("lime_green", "32CD32");
    public static final SimpleColor LINEN = createPreset("linen", "FAF0E6");

    public static final SimpleColor MAGENTA = FUCHSIA;
    public static final SimpleColor MAROON = createPreset("maroon", "800000");
    public static final SimpleColor MEDIUM_AQUAMARINE = createPreset("medium_aquamarine", "66CDAA");
    public static final SimpleColor MEDIUM_BLUE = createPreset("medium_blue", "0000CD");
    public static final SimpleColor MEDIUM_ORCHID = createPreset("medium_orchid", "BA55D3");
    public static final SimpleColor MEDIUM_PURPLE = createPreset("medium_purple", "9370DB");
    public static final SimpleColor MEDIUM_SEA_GREEN = createPreset("medium_sea_green", "3CB371");
    public static final SimpleColor MEDIUM_SLATE_BLUE = createPreset("medium_slate_blue", "7B68EE");
    public static final SimpleColor MEDIUM_SPRING_GREEN = createPreset("medium_spring_green", "00FA9A");
    public static final SimpleColor MEDIUM_TURQUOISE = createPreset("medium_turquoise", "48D1CC");
    public static final SimpleColor MEDIUM_VIOLET_RED = createPreset("medium_violet_red", "C71585");
    public static final SimpleColor MIDNIGHT_BLUE = createPreset("midnight_blue", "191970");
    public static final SimpleColor MINT_CREAM = createPreset("mint_cream", "F5FFFA");
    public static final SimpleColor MISTY_ROSE = createPreset("misty_rose", "FFE4E1");
    public static final SimpleColor MOCCASIN = createPreset("moccasin", "FFE4B5");
    public static final SimpleColor NAVAJO_WHITE = createPreset("navajo_white", "FFDEAD");
    public static final SimpleColor NAVY = createPreset("navy", "000080");
    public static final SimpleColor OLD_LACE = createPreset("old_lace", "FDF5E6");
    public static final SimpleColor OLIVE = createPreset("olive", "808000");
    public static final SimpleColor OLIVE_DRAB = createPreset("olive_drab", "6B8E23");
    public static final SimpleColor ORANGE = createPreset("orange", "FFA500");
    public static final SimpleColor ORANGE_RED = createPreset("orange_red", "FF4500");
    public static final SimpleColor ORCHID = createPreset("orchid", "DA70D6");

    public static final SimpleColor PALE_GOLDENROD = createPreset("pale_goldenrod", "EEE8AA");
    public static final SimpleColor PALE_GREEN = createPreset("pale_green", "98FB98");
    public static final SimpleColor PALE_TURQUOISE = createPreset("pale_turquoise", "AFEEEE");
    public static final SimpleColor PALE_VIOLET_RED = createPreset("pale_violet_red", "DB7093");
    public static final SimpleColor PAPAYA_WHIP = createPreset("papaya_whip", "FFEFD5");
    public static final SimpleColor PEACH_PUFF = createPreset("peach_puff", "FFDAB9");
    public static final SimpleColor PERU = createPreset("peru", "CD853F");
    public static final SimpleColor PINK = createPreset("pink", "FFC0CB");
    public static final SimpleColor PLUM = createPreset("plum", "DDA0DD");
    public static final SimpleColor POWDER_BLUE = createPreset("powder_blue", "B0E0E6");
    public static final SimpleColor PURPLE = createPreset("purple", "800080");
    public static final SimpleColor REBECCA_PURPLE = createPreset("rebecca_purple", "663399");
    public static final SimpleColor RED = createPreset("red", "FF0000");
    public static final SimpleColor ROSY_BROWN = createPreset("rosy_brown", "BC8F8F");
    public static final SimpleColor ROYAL_BLUE = createPreset("royal_blue", "4169E1");
    public static final SimpleColor SADDLE_BROWN = createPreset("saddle_brown", "8B4513");
    public static final SimpleColor SALMON = createPreset("salmon", "FA8072");
    public static final SimpleColor SANDY_BROWN = createPreset("sandy_brown", "F4A460");
    public static final SimpleColor SEA_GREEN = createPreset("sea_green", "2E8B57");
    public static final SimpleColor SEA_SHELL = createPreset("sea_shell", "FFF5EE");
    public static final SimpleColor SIENNA = createPreset("sienna", "A0522D");
    public static final SimpleColor SILVER = createPreset("silver", "C0C0C0");
    public static final SimpleColor SKY_BLUE = createPreset("sky_blue", "87CEEB");
    public static final SimpleColor SLATE_BLUE = createPreset("slate_blue", "6A5ACD");
    public static final SimpleColor SLATE_GRAY = createPreset("slate_gray", "708090", "slate_grey");
    public static final SimpleColor SLATE_GREY = SLATE_GRAY;
    public static final SimpleColor SNOW = createPreset("snow", "FFFAFA");
    public static final SimpleColor SPRING_GREEN = createPreset("spring_green", "00FF7F");
    public static final SimpleColor STEEL_BLUE = createPreset("steel_blue", "4682B4");
    public static final SimpleColor TAN = createPreset("tan", "D2B48C");
    public static final SimpleColor TEAL = createPreset("teal", "008080");
    public static final SimpleColor THISTLE = createPreset("thistle", "D8BFD8");
    public static final SimpleColor TOMATO = createPreset("tomato", "FF6347");
    public static final SimpleColor TURQUOISE = createPreset("turquoise", "40E0D0");
    public static final SimpleColor VIOLET = createPreset("violet", "EE82EE");
    public static final SimpleColor WHEAT = createPreset("wheat", "F5DEB3");
    public static final SimpleColor WHITE = createPreset("white", "FFFFFF");
    public static final SimpleColor WHITE_SMOKE = createPreset("white_smoke", "F5F5F5");
    public static final SimpleColor YELLOW = createPreset("yellow", "FFFF00");
    public static final SimpleColor YELLOW_GREEN = createPreset("yellow_green", "9ACD32");

    public static SimpleColor createPreset(String name, String hex, String... alternativeNames) {
        SimpleColor color = new SimpleColor(hex);

        COLOR_PRESETS.put(name, color);
        for (String alternativeName : alternativeNames) {
            COLOR_PRESETS.put(alternativeName, color);
        }
        return color;
    }

    @Nullable
    public static SimpleColor byName(String name) {
        // replace some characters if needed
        return COLOR_PRESETS.get(name.strip().toLowerCase().replace(' ', '_').replace('-', '_'));
    }
}