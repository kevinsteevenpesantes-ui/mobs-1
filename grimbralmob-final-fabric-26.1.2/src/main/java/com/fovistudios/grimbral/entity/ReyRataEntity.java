package com.fovistudios.grimbral.entity;
import com.fovistudios.grimbral.network.GrimbralHorrorNetworking;
import com.fovistudios.grimbral.registry.GrimbralEntities;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.*;
import net.minecraft.entity.boss.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.world.World;
public class ReyRataEntity extends HostileEntity {
  private final ServerBossBar bar = new ServerBossBar(Text.literal("El Rey Rata"), BossBar.Color.GREEN, BossBar.Style.NOTCHED_6);
  private boolean detached = false, sacBroken = false;
  private int stun = 0, summonCd = 0, lastPhase = 1;
  public ReyRataEntity(EntityType<? extends HostileEntity> t, World w) { super(t, w); this.experiencePoints = 750; }
  public static DefaultAttributeContainer.Builder createAttributes() {
    return HostileEntity.createHostileAttributes().add(EntityAttributes.MAX_HEALTH, 500.0).add(EntityAttributes.ARMOR, 10.0)
      .add(EntityAttributes.MOVEMENT_SPEED, 0.22).add(EntityAttributes.ATTACK_DAMAGE, 14.0).add(EntityAttributes.KNOCKBACK_RESISTANCE, 1.0);
  }
  @Override protected void initGoals() {
    this.goalSelector.add(1, new MeleeAttackGoal(this, 1.1, false));
    this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
  }
  @Override public void tick() {
    super.tick();
    if (!(this.getWorld() instanceof ServerWorld sw)) return;
    bar.setPercent(Math.max(0.0f, this.getHealth() / this.getMaxHealth()));
    if (this.age % 20 == 0) {
      bar.clearPlayers();
      for (ServerPlayerEntity p : sw.getPlayers()) if (p.squaredDistanceTo(this) <= 48.0 * 48.0) bar.addPlayer(p);
    }
    if (stun > 0) { stun--; this.getNavigation().stop(); return; }
    if (summonCd > 0) summonCd--;
    float ratio = this.getHealth() / this.getMaxHealth();
    int phase = ratio <= 0.30f ? 3 : (ratio <= 0.60f ? 2 : 1);
    if (phase != lastPhase) {
      lastPhase = phase;
      bar.setColor(phase == 3 ? BossBar.Color.RED : BossBar.Color.YELLOW);
      this.playSound(SoundEvents.ENTITY_RAVAGER_ROAR, 2.5f, 0.65f);
      GrimbralHorrorNetworking.sendCueNear(sw, this.getX(), this.getY(), this.getZ(), 32.0, "BOSS_PHASE", 0.9f, 35);
    }
    if (phase == 2 && summonCd == 0) {
      summonCd = 400;
      for (int i = 0; i < 2; i++) {
        FermentadoEntity m = GrimbralEntities.FERMENTADO.create(sw);
        if (m != null) { m.refreshPositionAndAngles(this.getX() + i * 2 - 1, this.getY(), this.getZ() + 2, this.getYaw(), 0); sw.spawnEntity(m); }
      }
    }
    if (phase == 3 && !detached) {
      detached = true;
      AdosadoEntity a = GrimbralEntities.ADOSADO.create(sw);
      if (a != null) { a.refreshPositionAndAngles(this.getX(), this.getY() + 1.5, this.getZ() + 1.8, this.getYaw(), 0); sw.spawnEntity(a); }
    }
    if (phase == 3 && this.age % 10 == 0) {
      sw.spawnParticles(ParticleTypes.SNEEZE, this.getX(), this.getY() + 0.6, this.getZ(), 6, 1.2, 0.4, 1.2, 0.02);
    }
  }
  @Override public boolean damage(ServerWorld w, DamageSource s, float amt) {
    float mult = s.isIn(DamageTypeTags.IS_FIRE) ? 1.25f : 1.0f;
    if (s.getAttacker() != null && !sacBroken && amt >= 10.0f) { mult *= 2.0f; sacBroken = true; stun = 80; }
    return super.damage(w, s, amt * mult);
  }
  @Override public void onDeath(DamageSource s) {
    super.onDeath(s);
    bar.clearPlayers();
    if (this.getWorld() instanceof ServerWorld sw) {
      GrimbralHorrorNetworking.sendCueNear(sw, this.getX(), this.getY(), this.getZ(), 36.0, "RAT_DEATH", 1.0f, 60);
    }
  }
}
