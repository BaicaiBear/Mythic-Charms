package net.masik.mythiccharms.util;

import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.entity.LivingEntity;
import net.minecraft.registry.Registries;
import net.minecraft.server.ServerAdvancementLoader;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public class AdvancementsHelper {

    public static void grantAdvancement(LivingEntity entity, Identifier id) {

        if (entity.getWorld().isClient) return;

        if (!entity.isPlayer()) return;

        if (entity.getServer() == null) return;
// 取消了成就操作修bug（懒惰的小熊白菜）
//        Advancement advancement = (Advancement) Registries.REGISTRIES.get(Identifier.of("advancement")).get(id);
//        if (advancement != null) ((ServerPlayerEntity) entity).getAdvancementTracker().grantCriterion(new AdvancementEntry(id, advancement), "requirement");

    }

}
