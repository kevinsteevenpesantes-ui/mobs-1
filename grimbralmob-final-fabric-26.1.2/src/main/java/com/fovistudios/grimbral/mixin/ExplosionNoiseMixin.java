package com.fovistudios.grimbral.mixin;

import com.fovistudios.grimbral.ai.GrimbralAlertSystem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ServerExplosion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerExplosion.class)
public abstract class ExplosionNoiseMixin {
    @Shadow public abstract ServerLevel level();

    @Inject(method = "explode", at = @At("TAIL"))
    private void grimbral$onExplode(CallbackInfo ci) {
        ServerLevel level = level();
        ServerExplosion exp = (ServerExplosion) (Object) this;
        BlockPos pos = BlockPos.containing(exp.center());
        long tick = level.getGameTime();

        GrimbralAlertSystem.addSoundSource(pos, GrimbralAlertSystem.NOISE_EXPLOSION, tick);
        for (Player player : level.players()) {
            if (player.distanceToSqr(pos.getX(), pos.getY(), pos.getZ()) <= 48.0 * 48.0) {
                GrimbralAlertSystem.addNoise(player, GrimbralAlertSystem.NOISE_EXPLOSION, pos);
            }
        }
    }
}
