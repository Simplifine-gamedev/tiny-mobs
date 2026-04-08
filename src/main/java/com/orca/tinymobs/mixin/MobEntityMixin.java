package com.orca.tinymobs.mixin;

import com.orca.tinymobs.TinyMobs;
import com.orca.tinymobs.TinyMobsConfig;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobEntity.class)
public abstract class MobEntityMixin {

    @Unique
    private static final ThreadLocal<Boolean> tinyMobs$spawning = ThreadLocal.withInitial(() -> false);

    @Inject(method = "initialize", at = @At("RETURN"))
    private void onInitialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason,
                              EntityData entityData, CallbackInfoReturnable<EntityData> cir) {
        MobEntity self = (MobEntity)(Object)this;

        // Only spawn extras for natural spawns and spawners, not our own spawns
        if (!tinyMobs$spawning.get() && world instanceof net.minecraft.server.world.ServerWorld serverWorld) {
            if (spawnReason == SpawnReason.NATURAL || spawnReason == SpawnReason.SPAWNER ||
                    spawnReason == SpawnReason.CHUNK_GENERATION) {

                tinyMobs$spawning.set(true);
                try {
                    TinyMobs.spawnExtraMobs(serverWorld, self, self.getPos());
                } finally {
                    tinyMobs$spawning.set(false);
                }
            }
        }
    }
}
