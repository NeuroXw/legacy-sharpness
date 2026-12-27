package com.legacysharpness.client;

import com.legacysharpness.LegacySharpness;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

/**
 * Adds one gray line to an enchanted item's tooltip showing the total damage
 * Sharpness contributes under the legacy formula.
 */
@EventBusSubscriber(modid = LegacySharpness.MOD_ID, value = Dist.CLIENT)
public final class SharpnessTooltipHandler {
    private static final String SHARPNESS_BONUS_KEY = "tooltip." + LegacySharpness.MOD_ID + ".sharpness_bonus";

    private SharpnessTooltipHandler() {
    }

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (stack.isEmpty()) {
            return;
        }

        // Respect the item's tooltip display settings, just like vanilla enchantment lines.
        TooltipDisplay display = event.getDisplay();
        if (display.hideTooltip() || !display.shows(DataComponents.ENCHANTMENTS)) {
            return;
        }

        // ItemStack#getEnchantments() is deprecated in 26.4; read the component directly.
        ItemEnchantments enchantments = stack.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
        if (enchantments.isEmpty()) {
            return;
        }

        for (Holder<Enchantment> enchantment : enchantments.keySet()) {
            if (!enchantment.is(Enchantments.SHARPNESS)) {
                continue;
            }

            int level = enchantments.getLevel(enchantment);
            if (level <= 0) {
                return;
            }

            String bonus = LegacySharpness.formatSharpnessBonus(level);
            event.getToolTip().add(Component.translatable(
                    SHARPNESS_BONUS_KEY,
                    bonus,
                    Enchantment.getFullname(enchantment, level)
            ).withStyle(ChatFormatting.GRAY));
            return;
        }
    }
}
