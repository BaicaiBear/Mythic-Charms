package net.masik.mythiccharms.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.masik.mythiccharms.MythicCharms;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup MYTHIC_CHARMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(MythicCharms.MOD_ID, "mythic_charms_group"),
            FabricItemGroup.builder().displayName(Text.translatable("itemGroup.mythic_charms"))
                    .icon(() -> new ItemStack(ModItems.BROKEN_CHARM)).entries((displayContext, entries) -> {

                        // CHarms
                        entries.add(ModItems.FRAGILE_CHARM_OF_FEATHERED_GRACE);
                        entries.add(ModItems.FRAGILE_CHARM_OF_BLAZING_EMBRACE);
                        entries.add(ModItems.FRAGILE_CHARM_OF_EARTHS_ORDER);
                        entries.add(ModItems.FRAGILE_CHARM_OF_GAZE_SERENITY);
                        entries.add(ModItems.FRAGILE_CHARM_OF_BOTANIC_BLESSING);
                        entries.add(ModItems.FRAGILE_CHARM_OF_FLEETING_STRIDES);
                        entries.add(ModItems.FRAGILE_CHARM_OF_NIGHTS_GUARDIAN);
                        entries.add(ModItems.FRAGILE_CHARM_OF_HIGH_BOUNDS);
                        entries.add(ModItems.FRAGILE_CHARM_OF_DROWNED_FREEDOM);
                        entries.add(ModItems.FRAGILE_CHARM_OF_WEIGHTLESS_FLOW);
                        entries.add(ModItems.FRAGILE_CHARM_OF_COLLECTORS_GIFT);
                        entries.add(ModItems.FRAGILE_CHARM_OF_CLIMBERS_PATH);
                        entries.add(ModItems.FRAGILE_CHARM_OF_NATURES_CALL);
                        entries.add(ModItems.FRAGILE_CHARM_OF_BARTERS_PACT);
                        entries.add(ModItems.FRAGILE_CHARM_OF_BATTLE_FURY);
                        entries.add(ModItems.FRAGILE_CHARM_OF_ECHOING_WRATH);
                        entries.add(ModItems.FRAGILE_CHARM_OF_ARROW_DANCE);
                        entries.add(ModItems.FRAGILE_CHARM_OF_MOUNTAINS_STRENGTH);
                        entries.add(ModItems.FRAGILE_CHARM_OF_SAFE_TERRITORY);
                        entries.add(ModItems.FRAGILE_CHARM_OF_QUIET_PRESENCE);

                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_FEATHERED_GRACE);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_BLAZING_EMBRACE);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_EARTHS_ORDER);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_GAZE_SERENITY);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_BOTANIC_BLESSING);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_FLEETING_STRIDES);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_NIGHTS_GUARDIAN);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_HIGH_BOUNDS);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_DROWNED_FREEDOM);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_WEIGHTLESS_FLOW);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_COLLECTORS_GIFT);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_CLIMBERS_PATH);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_NATURES_CALL);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_BARTERS_PACT);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_BATTLE_FURY);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_ECHOING_WRATH);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_ARROW_DANCE);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_MOUNTAINS_STRENGTH);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_SAFE_TERRITORY);
                        entries.add(ModItems.UNBREAKABLE_CHARM_OF_QUIET_PRESENCE);

                    }).build());

    public static void registerItemGroups() {

    }

}
