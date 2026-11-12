package de.Roboter007.moderntabs.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;

// Notice: replaces some methods that are included in the Veil mod
public final class ColorUtil {

    public static final Codec<Integer> ARGB_CODEC = Codec.STRING.comapFlatMap(ColorUtil::parse, ColorUtil::toHexString);

    private ColorUtil() {}

    public static DataResult<Integer> parse(String value) {
        String hex = value.startsWith("#") ? value.substring(1) : value;
        try {
            if (hex.length() == 6) {
                return DataResult.success(0xFF000000 | (int) Long.parseLong(hex, 16));
            }
            if (hex.length() == 8) {
                return DataResult.success((int) Long.parseLong(hex, 16));
            }
        } catch (NumberFormatException ignored) {
        }
        return DataResult.error(() -> "Expected a '#RRGGBB' or '#AARRGGBB' color, got '" + value + "'");
    }

    public static String toHexString(final int argb) {
        return String.format("#%08X", argb);
    }

    public static int darken(int argb, final float amount) {
        int a = (argb >>> 24) & 0xFF;
        int r = clamp(Math.round(((argb >>> 16) & 0xFF) * (1 - amount)));
        int g = clamp(Math.round(((argb >>> 8) & 0xFF) * (1 - amount)));
        int b = clamp(Math.round((argb & 0xFF) * (1 - amount)));
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    public static int clamp(int value) {
        return Math.max(0, Math.min(255, value));
    }
}
