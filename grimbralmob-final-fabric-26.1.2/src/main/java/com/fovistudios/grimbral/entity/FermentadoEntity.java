package com.fovistudios.grimbral.entity;
import com.fovistudios.grimbral.network.GrimbralHorrorNetworking;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
public class FermentadoEntity extends HostileEntity {
  private boolean sacsIntact = true;
  private int sacHits = 0, gasTimer = 0, gasCd = 0;
  public FermentadoEntity(EntityType<? extends HostileEntity> t, World w) { super(t, w); this.experiencePoints = 20; }
  public static DefaultAttributeContainer.Builder createAttributes() {
    return HostileEntity.createHostileAttributes().add(EntityAttributes.MAX_HEALTH, 60.0).add(EntityAttributes.ARMOR, 6.0)
      .add(EntityAttributes.MOVEMENT_SPEED, 0.18).add(EntityAttributes.ATTACK_DAMAGE, 9.0).add(EntityAttributes.KNOCKBACK_RESISTANCE, 0.65);
  }
  @Override protected void initGoals() {
    this.goalSelector.add(1, new MeleeAttackGoal(this, 1.15, false));
    this.goalSelector.add(2, new WanderAroundFarGoal(this, 0.8));
    this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
  }
  @Override public void tick() {
    super.tick();
    if (!(this.getWorld() instanceof ServerWorld sw)) return;
    if (gasCd > 0) gasCd--;
    boolean frenzy = this.getHealth() < this.getMaxHealth() * 0.35f;
    var sp = this.getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
    if (sp != null) sp.setBaseValue(frenzy ? 0.30 : 0.18);
    if (sacsIntact && gasCd == 0 && gasTimer == 0 && this.getTarget() != null && this.squaredDistanceTo(this.getTarget()) <= 16.0) {
      gasTimer = 120; gasCd = 320;
      GrimbralHorrorNetworking.sendCueNear(sw, this.getX(), this.getY(), this.getZ(), 14.0, "GAS_SURGE", 0.45f, 20);
    }
    if (gasTimer > 0 && --gasTimer <= 100) {
      sw.spawnParticles(ParticleTypes.SNEEZE, this.getX(), this.getY() + 1.0, this.getZ(), 8, 1.4, 0.6, 1.4, 0.02);
      for (PlayerEntity p : sw.getEntitiesByClass(PlayerEntity.class, this.getBoundingBox().expand(3.0), LivingEntity::isAlive)) {
        p.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 60, 0));
      }
    }
  }
  @Override public boolean tryAttack(ServerWorld w, Entity target) {
    boolean h = super.tryAttack(w, target);
    if (h && target instanceof PlayerEntity p) { p.disableShield(true); p.addVelocity(this.getRotationVec(1.0f).multiply(1.4)); }
    return h;
  }
  @Override public boolean damage(ServerWorld w, DamageSource s, float amt) {
    float mult = s.isIn(DamageTypeTags.IS_FIRE) ? 1.5f : 1.0f;
    if (s.getAttacker() != null && sacsIntact && s.getAttacker().getPos().subtract(this.getPos()).normalize().dotProduct(this.getRotationVec(1.0f).normalize()) < -0.35) {
      mult *= 2.0f; if (++sacHits >= 3) sacsIntact = false;
    }
    return super.damage(w, s, amt * mult);
  }
}
