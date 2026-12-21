package com.fovistudios.grimbral.entity;
import com.fovistudios.grimbral.network.GrimbralHorrorNetworking;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.*;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;
public class DevoradorEntity extends HostileEntity {
  private int stalkCd = 120;
  public DevoradorEntity(EntityType<? extends HostileEntity> t, World w) { super(t, w); this.experiencePoints = 18; }
  public static DefaultAttributeContainer.Builder createAttributes() {
    return HostileEntity.createHostileAttributes().add(EntityAttributes.MAX_HEALTH, 55.0).add(EntityAttributes.ARMOR, 4.0)
      .add(EntityAttributes.MOVEMENT_SPEED, 0.25).add(EntityAttributes.ATTACK_DAMAGE, 8.0).add(EntityAttributes.FOLLOW_RANGE, 22.0);
  }
  @Override protected void initGoals() {
    this.goalSelector.add(1, new MeleeAttackGoal(this, 1.25, false));
    this.goalSelector.add(2, new WanderAroundFarGoal(this, 0.8));
    this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
  }
  @Override public void tick() {
    super.tick();
    if (this.getWorld() instanceof ServerWorld sw && this.getTarget() != null && --stalkCd <= 0) {
      stalkCd = 180;
      sw.spawnParticles(ParticleTypes.SMOKE, this.getX(), this.getY() + 1.1, this.getZ(), 12, 0.5, 0.5, 0.5, 0.02);
      this.playSound(SoundEvents.ENTITY_WARDEN_HEARTBEAT, 1.5f, 0.7f);
      GrimbralHorrorNetworking.sendCueNear(sw, this.getX(), this.getY(), this.getZ(), 18.0, "STALK_CUE", 0.35f, 16);
    }
  }
  @Override public boolean tryAttack(ServerWorld w, Entity target) {
    boolean h = super.tryAttack(w, target);
    if (h && target instanceof LivingEntity le) le.addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 100, 1));
    return h;
  }
}
