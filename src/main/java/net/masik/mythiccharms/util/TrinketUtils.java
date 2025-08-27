package net.masik.mythiccharms.util;

import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.TrinketComponent;
import dev.emi.trinkets.api.TrinketsApi;
import dev.emi.trinkets.api.event.TrinketEquipCallback;
import dev.emi.trinkets.api.event.TrinketUnequipCallback;
import net.masik.mythiccharms.MythicCharms;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Pair;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static com.mojang.text2speech.Narrator.LOGGER;

public class TrinketUtils {

    public static void register() {
        TrinketEquipCallback.EVENT.register((stack, slot, entity) -> {

            // Check if equipped trinket is a Mythic Charm
            if (!stack.isIn(TagKey.of(RegistryKeys.ITEM, Identifier.of("trinkets:mythic_charm/mythic_charm")))) return;

            // Check if charm is fragile
            if (stack.isIn(TagKey.of(RegistryKeys.ITEM, Identifier.of(MythicCharms.MOD_ID, "fragile_charms")))) {

                dealDamage(entity, 2, SoundEvents.BLOCK_TUFF_BREAK);

                summonParticles(entity, stack);

                checkCombo(entity);

            }
            // Else if charm is unbreakable
            else if (stack.isIn(TagKey.of(RegistryKeys.ITEM, Identifier.of(MythicCharms.MOD_ID, "unbreakable_charms")))) {

                dealDamage(entity, 0, SoundEvents.BLOCK_DEEPSLATE_BREAK);

                summonParticles(entity, stack);

                checkCombo(entity);

            }
        });

        TrinketUnequipCallback.EVENT.register((stack, slot, entity) -> {
            // Check if unequipped trinket is a Mythic Charm
            if (!stack.isIn(TagKey.of(RegistryKeys.ITEM, Identifier.of("trinkets:mythic_charm/mythic_charm")))) return;

            // Check if charm is fragile
            if (stack.isIn(TagKey.of(RegistryKeys.ITEM, Identifier.of(MythicCharms.MOD_ID, "fragile_charms")))) {

                dealDamage(entity, 2, SoundEvents.BLOCK_TUFF_BREAK);

            }
            // Else if charm is unbreakable
            else if (stack.isIn(TagKey.of(RegistryKeys.ITEM, Identifier.of(MythicCharms.MOD_ID, "unbreakable_charms")))) {

                dealDamage(entity, 0, SoundEvents.BLOCK_DEEPSLATE_BREAK);

            }
        });
    }

    private static void dealDamage(LivingEntity entity, float amount, SoundEvent soundEvent) {

        entity.damage(entity.getDamageSources().magic(), amount);

        SoundHelper.playSoundAtEntity(entity, soundEvent, 40F);

    }

    private static void checkCombo(LivingEntity entity) {

        // Create empty string set with all charms equipped
        Set<String> charmsEquipped = new HashSet<>();

        Optional<TrinketComponent> trinket = TrinketsApi.getTrinketComponent(entity);

        if (trinket.isEmpty()) return;

        // Go through all trinkets equipped
        for (Pair<SlotReference, ItemStack> slotReferenceItemStackPair : trinket.get().getAllEquipped()) {

            // Get charm item name
            String charmName = slotReferenceItemStackPair.getRight().toString();

            // Add charm's name to created set
            charmsEquipped.add(charmName.substring(charmName.indexOf("of_") + 3));

        }

        // Go through possible combinations
        for (Set<String> stringSet : CharmHelper.COMBINATIONS) {

            // If set contains current combination
            if (charmsEquipped.containsAll(stringSet)) {

                SoundHelper.playSoundAtEntity(entity, SoundEvents.BLOCK_AMETHYST_BLOCK_RESONATE, 40F);

                // Give advancement
                AdvancementsHelper.grantAdvancement(entity, Identifier.of(MythicCharms.MOD_ID, "story/equip_combination"));

            }

        }
    }

    private static void summonParticles(LivingEntity entity, ItemStack stack) {

        if (!entity.isPlayer()) return;

        PlayerEntity player = (PlayerEntity) entity;

        // Get charm item name from an item stack
        String charmName = stack.toString();

        // Summon particle on player's back fading outwards
        ParticleHelper.spawnParticle(player,
                CharmHelper.PARTICLES.get(charmName.substring(charmName.indexOf("of_") + 3)),
                player.getX() + Math.sin(Math.toRadians(player.getYaw() + 180)) * -0.5F,
                player.getY() + 1.5F,
                player.getZ() + Math.cos(Math.toRadians(player.getYaw() + 180)) * 0.5F,
                1, 0, 0, 0, 0);

    }
}
