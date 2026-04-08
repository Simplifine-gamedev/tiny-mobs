package com.orca.tinymobs;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TinyMobs implements ModInitializer {
    public static final String MOD_ID = "tiny-mobs";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        TinyMobsConfig.load();
        LOGGER.info("Tiny Mobs initialized! Scale factor: " + TinyMobsConfig.scaleFactor);

        // Register entity load event to scale mobs
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (entity instanceof MobEntity mob) {
                scaleMob(mob);
            }
        });
    }

    public static void scaleMob(MobEntity mob) {
        // Skip bosses - they stay normal sized for terrifying contrast
        if (mob instanceof EnderDragonEntity || mob instanceof WitherEntity) {
            return;
        }

        // Calculate scale
        float scale = TinyMobsConfig.scaleFactor;

        // Babies are even tinier
        if (mob instanceof PassiveEntity passive && passive.isBaby()) {
            scale *= TinyMobsConfig.babyScaleMultiplier;
        }

        // Apply scale using the scale attribute (1.21.1 feature)
        var scaleAttr = mob.getAttributeInstance(EntityAttributes.GENERIC_SCALE);
        if (scaleAttr != null) {
            scaleAttr.setBaseValue(scale);
        }
    }

    public static void spawnExtraMobs(ServerWorld world, MobEntity original, Vec3d pos) {
        // Skip bosses
        if (original instanceof EnderDragonEntity || original instanceof WitherEntity) {
            return;
        }

        EntityType<?> type = original.getType();

        // Spawn additional mobs (spawnMultiplier - 1 because original already exists)
        for (int i = 0; i < TinyMobsConfig.spawnMultiplier - 1; i++) {
            Entity extra = type.create(world);
            if (extra instanceof MobEntity extraMob) {
                // Offset position slightly so they don't all stack
                double offsetX = (world.random.nextDouble() - 0.5) * 2;
                double offsetZ = (world.random.nextDouble() - 0.5) * 2;

                extraMob.setPosition(pos.x + offsetX, pos.y, pos.z + offsetZ);
                extraMob.initialize(world, world.getLocalDifficulty(BlockPos.ofFloored(pos)),
                        SpawnReason.MOB_SUMMONED, null);

                world.spawnEntity(extraMob);
            }
        }
    }
}
