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
public class DesolladoEntity extends HostileEntity {
  private int cueCd = 140;
  public DesolladoEntity(EntityType<? extends HostileEntity> t, World w) { super(t, w); this.experiencePoints = 16; }
  public static DefaultAttributeContainer.Builder createAttributes() {
    return HostileEntity.createHostileAttributes().add(EntityAttributes.MAX_HEALTH, 45.0)
      .add(EntityAttributes.MOVEMENT_SPEED, 0.31).add(EntityAttributes.ATTACK_DAMAGE, 7.5).add(EntityAttributes.FOLLOW_RANGE, 24.0);
  }
  @Override protected void initGoals() {
    this.goalSelector.add(1, new MeleeAttackGoal(this, 1.35, true));
    this.goalSelector.add(2, new WanderAroundFarGoal(this, 1.0));
    this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
  }
  @Override public void tick() {
    super.tick();
    if (this.getWorld() instanceof ServerWorld sw && this.getTarget() != null && --cueCd <= 0) {
      cueCd = 200;
      this.playSound(SoundEvents.AMBIENT_CAVE.value(), 1.2f, 1.35f);
      GrimbralHorrorNetworking.sendCueNear(sw, this.getX(), this.getY(), this.getZ(), 16.0, "STALK_CUE", 0.25f, 14);
    }
  }
  @Override public boolean tryAttack(ServerWorld w, Entity target) {
    boolean h = super.tryAttack(w, target);
    if (h && target instanceof LivingEntity le) le.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 80, 0));
    return h;
  }
}
