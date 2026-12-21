package com.fovistudios.grimbral.entity;
import com.fovistudios.grimbral.network.GrimbralHorrorNetworking;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.*;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;
public class CampaneroCiegoEntity extends HostileEntity {
  private int bellCd = 160;
  public CampaneroCiegoEntity(EntityType<? extends HostileEntity> t, World w) { super(t, w); this.experiencePoints = 15; }
  public static DefaultAttributeContainer.Builder createAttributes() {
    return HostileEntity.createHostileAttributes().add(EntityAttributes.MAX_HEALTH, 40.0)
      .add(EntityAttributes.MOVEMENT_SPEED, 0.24).add(EntityAttributes.ATTACK_DAMAGE, 10.0).add(EntityAttributes.FOLLOW_RANGE, 18.0);
  }
  @Override protected void initGoals() {
    this.goalSelector.add(1, new MeleeAttackGoal(this, 1.2, false));
    this.goalSelector.add(2, new WanderAroundFarGoal(this, 0.85));
    this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
  }
  @Override public void tick() {
    super.tick();
    if (this.getWorld() instanceof ServerWorld sw && --bellCd <= 0) {
      bellCd = 200;
      this.playSound(SoundEvents.BLOCK_BELL_RESONATE, 2.5f, 0.75f);
      GrimbralHorrorNetworking.sendCueNear(sw, this.getX(), this.getY(), this.getZ(), 18.0, "BELL_PULSE", 0.65f, 25);
      for (LivingEntity e : sw.getEntitiesByClass(LivingEntity.class, this.getBoundingBox().expand(14.0), x -> x != this && x.isAlive())) {
        e.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 60, 0, false, false));
      }
    }
  }
}
