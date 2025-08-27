package net.masik.mythiccharms.item;

import dev.emi.trinkets.api.*;
import net.masik.mythiccharms.util.TooltipHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;

import static net.masik.mythiccharms.MythicCharms.MOD_ID;

public class TooltipTrinketItem extends TrinketItem {

    private final Boolean requiresShift;

    public TooltipTrinketItem(Settings settings, Boolean shift) {
        super(settings);
        requiresShift = shift;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        TooltipHelper.addTooltip(tooltip, (this.getTranslationKey() + ".tooltip").replace("fragile_charm_of_", "").replace("unbreakable_charm_of_", ""), requiresShift);
    }

}
