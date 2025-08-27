package net.masik.mythiccharms.util;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.server.world.ServerWorld;

public class ParticleHelper {

    public static void spawnParticle(PlayerEntity player, SimpleParticleType particle, double x, double y, double z,
                                     int count, double deltaX, double deltaY, double deltaZ, double speed) {

        if (player.getServer() != null) {

            ServerWorld world = player.getServer().getWorld(player.getWorld().getRegistryKey());

            if (world != null) {

                world.spawnParticles(particle, x, y, z, count, deltaX, deltaY, deltaZ, speed);

            }

        }

    }

}
