package com.fovistudios.grimbral.mixin;

import com.fovistudios.grimbral.ai.GrimbralAlertSystem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class NoiseEventsMixin {

    @Mixin(BlockState.class)
    public static class ChestOpenNoiseMixin {
        @Inject(method = "useWithoutItem", at = @At("HEAD"))
        private void grimbral$onChestUse(Level level, Player player, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {
            if (!(level instanceof ServerLevel serverLevel)) return;
            BlockState self = (BlockState) (Object) this;
            if (self.getBlock() instanceof ChestBlock) {
                BlockPos pos = hit.getBlockPos();
                GrimbralAlertSystem.addNoise(player, GrimbralAlertSystem.NOISE_CHEST, pos);
                GrimbralAlertSystem.addSoundSource(pos, GrimbralAlertSystem.NOISE_CHEST, serverLevel.getGameTime());
            }
        }

        @Inject(method = "useItemOn", at = @At("HEAD"))
        private void grimbral$onChestUseItem(ItemStack stack, Level level, Player player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {
            if (!(level instanceof ServerLevel serverLevel)) return;
            BlockState self = (BlockState) (Object) this;
            if (self.getBlock() instanceof ChestBlock) {
                BlockPos pos = hit.getBlockPos();
                GrimbralAlertSystem.addNoise(player, GrimbralAlertSystem.NOISE_CHEST, pos);
                GrimbralAlertSystem.addSoundSource(pos, GrimbralAlertSystem.NOISE_CHEST, serverLevel.getGameTime());
            }
        }
    }

    @Mixin(Projectile.class)
    public static class ProjectileNoiseMixin {
        @Inject(method = "onHit", at = @At("TAIL"))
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
