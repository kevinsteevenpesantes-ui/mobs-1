package com.fovistudios.grimbral.mixin;

import com.fovistudios.grimbral.ai.GrimbralAlertSystem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ServerExplosion;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerExplosion.class)
public class ExplosionNoiseMixin {

    @Inject(method = "explode", at = @At("TAIL"), require = 0)
    private void grimbral$onExplode(CallbackInfoReturnable<Boolean> cir) {
        ServerExplosion explosion = (ServerExplosion) (Object) this;
        ServerLevel level = explosion.level();
        if (level == null) return;

        Vec3 center = explosion.center();
        BlockPos pos = BlockPos.containing(center);
        GrimbralAlertSystem.addSoundSource(pos, GrimbralAlertSystem.NOISE_EXPLOSION, level.getGameTime());
    }
}
