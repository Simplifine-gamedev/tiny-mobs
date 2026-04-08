package com.orca.tinymobs.mixin;

import net.minecraft.block.spawner.MobSpawnerLogic;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(MobSpawnerLogic.class)
public class SpawnerBlockEntityMixin {
    // Spawner mobs are handled by MobEntityMixin's initialize injection
    // This mixin is kept for potential future spawner-specific modifications
}
