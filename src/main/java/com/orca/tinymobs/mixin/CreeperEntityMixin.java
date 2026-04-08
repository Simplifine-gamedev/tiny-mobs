package com.orca.tinymobs.mixin;

import com.orca.tinymobs.TinyMobsConfig;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(CreeperEntity.class)
public abstract class CreeperEntityMixin {

    @Shadow
    private int explosionRadius;

    @ModifyArg(method = "explode", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/World;createExplosion(Lnet/minecraft/entity/Entity;DDDFLnet/minecraft/world/World$ExplosionSourceType;)Lnet/minecraft/world/explosion/Explosion;"),
            index = 4)
    private float modifyExplosionRadius(float original) {
        // Scale the explosion radius by our config
        return original * TinyMobsConfig.creeperExplosionScale;
    }
}
