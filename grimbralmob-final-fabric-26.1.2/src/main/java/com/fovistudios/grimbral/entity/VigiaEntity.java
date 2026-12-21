package com.fovistudios.grimbral.entity;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.*;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
public class VigiaEntity extends HostileEntity {
  public VigiaEntity(EntityType<? extends HostileEntity> t, World w) { super(t, w); this.experiencePoints = 14; }
  public static DefaultAttributeContainer.Builder createAttributes() {
    return HostileEntity.createHostileAttributes().add(EntityAttributes.MAX_HEALTH, 36.0).add(EntityAttributes.ARMOR, 3.0)
      .add(EntityAttributes.MOVEMENT_SPEED, 0.20).add(EntityAttributes.ATTACK_DAMAGE, 6.0).add(EntityAttributes.FOLLOW_RANGE, 28.0);
  }
  @Override protected void initGoals() {
    this.goalSelector.add(1, new MeleeAttackGoal(this, 1.1, false));
    this.goalSelector.add(2, new WanderAroundFarGoal(this, 0.7));
    this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
  }
  @Override public void tick() {
    super.tick();
    if (this.getWorld() instanceof ServerWorld sw && this.age % 30 == 0) {
      for (PlayerEntity p : sw.getEntitiesByClass(PlayerEntity.class, this.getBoundingBox().expand(22.0), LivingEntity::isAlive)) {
        if (this.canSee(p)) {
          p.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 45, 0, false, false));
          p.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 45, 0, false, false));
        }
      }
    }
  }
}
