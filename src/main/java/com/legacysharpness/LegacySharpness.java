package com.legacysharpness;

import net.neoforged.fml.common.Mod;

/**
 * Restores pre-1.9 Sharpness damage: +1.25 attack damage per level.
 *
 * <p>The damage change itself lives in the data override
 * {@code data/minecraft/enchantment/sharpness.json}; this class only holds shared
 * metadata and the formula used by the tooltip.</p>
 */
@Mod(LegacySharpness.MOD_ID)
public final class LegacySharpness {
    public static final String MOD_ID = "legacysharpness";

    /** Old Sharpness added 1.25 damage per level, at attack resolution. */
    public static final float SHARPNESS_DAMAGE_PER_LEVEL = 1.25F;

    public LegacySharpness() {
    }

    /**
     * Formats {@code level * 1.25} without a locale-dependent decimal separator
     * and without unnecessary trailing zeroes.
     */
    public static String formatSharpnessBonus(int level) {
        String text = String.format(java.util.Locale.ROOT, "%.2f", level * SHARPNESS_DAMAGE_PER_LEVEL);
        if (text.endsWith("0")) {
            text = text.substring(0, text.length() - 1);
        }
        if (text.endsWith(".")) {
            text = text.substring(0, text.length() - 1);
        }
        return text;
    }
}
