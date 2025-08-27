package net.masik.mythiccharms.item;

import net.masik.mythiccharms.MythicCharms;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;


public class ModItems {

    //OTHER ITEMS
    public static final Item BROKEN_CHARM = registerItem("broken_charm",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.COMMON), true));

    //FRAGILE CHARMS
    public static final Item FRAGILE_CHARM_OF_FEATHERED_GRACE = registerItem("fragile_charm_of_feathered_grace",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_BLAZING_EMBRACE = registerItem("fragile_charm_of_blazing_embrace",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_EARTHS_ORDER = registerItem("fragile_charm_of_earths_order",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_GAZE_SERENITY = registerItem("fragile_charm_of_gaze_serenity",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_BOTANIC_BLESSING = registerItem("fragile_charm_of_botanic_blessing",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_FLEETING_STRIDES = registerItem("fragile_charm_of_fleeting_strides",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_NIGHTS_GUARDIAN = registerItem("fragile_charm_of_nights_guardian",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_HIGH_BOUNDS = registerItem("fragile_charm_of_high_bounds",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_DROWNED_FREEDOM = registerItem("fragile_charm_of_drowned_freedom",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_WEIGHTLESS_FLOW = registerItem("fragile_charm_of_weightless_flow",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_COLLECTORS_GIFT = registerItem("fragile_charm_of_collectors_gift",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_CLIMBERS_PATH = registerItem("fragile_charm_of_climbers_path",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_NATURES_CALL = registerItem("fragile_charm_of_natures_call",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_BARTERS_PACT = registerItem("fragile_charm_of_barters_pact",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_BATTLE_FURY = registerItem("fragile_charm_of_battle_fury",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_ECHOING_WRATH = registerItem("fragile_charm_of_echoing_wrath",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_ARROW_DANCE = registerItem("fragile_charm_of_arrow_dance",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_MOUNTAINS_STRENGTH = registerItem("fragile_charm_of_mountains_strength",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_SAFE_TERRITORY = registerItem("fragile_charm_of_safe_territory",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));
    public static final Item FRAGILE_CHARM_OF_QUIET_PRESENCE = registerItem("fragile_charm_of_quiet_presence",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE), true));


    //UNBREAKABLE CHARMS
    public static final Item UNBREAKABLE_CHARM_OF_FEATHERED_GRACE = registerItem("unbreakable_charm_of_feathered_grace",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_BLAZING_EMBRACE = registerItem("unbreakable_charm_of_blazing_embrace",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_EARTHS_ORDER = registerItem("unbreakable_charm_of_earths_order",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_GAZE_SERENITY = registerItem("unbreakable_charm_of_gaze_serenity",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_BOTANIC_BLESSING = registerItem("unbreakable_charm_of_botanic_blessing",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_FLEETING_STRIDES = registerItem("unbreakable_charm_of_fleeting_strides",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_NIGHTS_GUARDIAN = registerItem("unbreakable_charm_of_nights_guardian",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_HIGH_BOUNDS = registerItem("unbreakable_charm_of_high_bounds",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_DROWNED_FREEDOM = registerItem("unbreakable_charm_of_drowned_freedom",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_WEIGHTLESS_FLOW = registerItem("unbreakable_charm_of_weightless_flow",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_COLLECTORS_GIFT = registerItem("unbreakable_charm_of_collectors_gift",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_CLIMBERS_PATH = registerItem("unbreakable_charm_of_climbers_path",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_NATURES_CALL = registerItem("unbreakable_charm_of_natures_call",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_BARTERS_PACT = registerItem("unbreakable_charm_of_barters_pact",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_BATTLE_FURY = registerItem("unbreakable_charm_of_battle_fury",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_ECHOING_WRATH = registerItem("unbreakable_charm_of_echoing_wrath",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_ARROW_DANCE = registerItem("unbreakable_charm_of_arrow_dance",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_MOUNTAINS_STRENGTH = registerItem("unbreakable_charm_of_mountains_strength",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_SAFE_TERRITORY = registerItem("unbreakable_charm_of_safe_territory",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));
    public static final Item UNBREAKABLE_CHARM_OF_QUIET_PRESENCE = registerItem("unbreakable_charm_of_quiet_presence",
            new TooltipTrinketItem(new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof(), true));


    private static Item registerItem(String name, Item item) {

        return Registry.register(Registries.ITEM, Identifier.of(MythicCharms.MOD_ID, name), item);

    }

    public static void registerModItems() {

    }

}
