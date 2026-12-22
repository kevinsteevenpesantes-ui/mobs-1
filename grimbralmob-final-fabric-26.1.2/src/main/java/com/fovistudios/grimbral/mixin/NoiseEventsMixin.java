package com.fovistudios.grimbral.mixin;

import com.fovistudios.grimbral.ai.GrimbralAlertSystem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public final class NoiseEventsMixin {

    @Mixin(Projectile.class)
    public static class ProjectileNoiseMixin {
        @Inject(method = "onHit", at = @At("TAIL"), require = 0)
        private void grimbral$onProjectileHit(HitResult hitResult, CallbackInfo ci) {
            Projectile proj = (Projectile) (Object) this;
            if (!(proj.level() instanceof ServerLevel serverLevel)) return;

            BlockPos pos = BlockPos.containing(hitResult.getLocation());
            float noise = (proj instanceof ThrowableItemProjectile) ? 10f : GrimbralAlertSystem.NOISE_SHOT;

            GrimbralAlertSystem.addSoundSource(pos, noise, serverLevel.getGameTime());
            Entity owner = proj.getOwner();
            if (owner instanceof Player player) {
                GrimbralAlertSystem.addNoise(player, noise, pos);
            }
        }
    }
}
