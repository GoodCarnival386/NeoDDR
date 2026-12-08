package com.local.neodd.entity;

import com.local.neodd.ModEntities;
import com.local.neodd.RegrowthInteractions;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

public final class RegrowthMob extends PathfinderMob implements GeoEntity {
    public enum Behavior { HOSTILE, FLYING_HOSTILE, PASSIVE, STATIONARY }

    private final Behavior behavior;
    private final RawAnimation idle;
    private final RawAnimation moving;
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public RegrowthMob(EntityType<? extends RegrowthMob> type, Level level, Behavior behavior,
                       String idle, String moving) {
        super(type, level);
        this.behavior = behavior;
        this.idle = RawAnimation.begin().thenLoop(idle);
        this.moving = RawAnimation.begin().thenLoop(moving);
        if (behavior == Behavior.FLYING_HOSTILE) {
            moveControl = new FlyingMoveControl(this, 20, true);
            navigation = new FlyingPathNavigation(this, level);
            setNoGravity(true);
        }
        if (!level.isClientSide && behavior != Behavior.STATIONARY) {
            configureGoals();
        }
    }

    private void configureGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        if (isHostile()) {
            goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0, true));
            targetSelector.addGoal(1, new HurtByTargetGoal(this));
            targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        }
        if (behavior == Behavior.FLYING_HOSTILE) {
            goalSelector.addGoal(3, new WaterAvoidingRandomFlyingGoal(this, 1.0));
        } else {
            goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 1.0));
        }
        goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8F));
    }

    private boolean isHostile() {
        return behavior == Behavior.HOSTILE || behavior == Behavior.FLYING_HOSTILE;
    }

    @Override
    public void tick() {
        super.tick();
        if (level() instanceof ServerLevel server && getType() == ModEntities.REPLICATE.type().get()) {
            if (tickCount == 1) server.sendParticles(ParticleTypes.POOF, getX(), getY() + 0.8, getZ(), 40, 0.4, 0.7, 0.4, 0);
            if (tickCount >= 200) vanish(server);
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level() instanceof ServerLevel server && getType() == ModEntities.REPLICATE.type().get() && amount > 0) {
            vanish(server);
            return true;
        }
        return super.hurt(source, amount);
    }

    private void vanish(ServerLevel server) {
        server.sendParticles(ParticleTypes.POOF, getX(), getY() + 0.8, getZ(), 40, 0.4, 0.7, 0.4, 0);
        playSound(SoundEvents.ILLUSIONER_CAST_SPELL, 1, 1);
        discard();
    }

    @Override
    public void playerTouch(Player player) {
        super.playerTouch(player);
        if (!level().isClientSide && getType() == ModEntities.STALKER.type().get()
                && !player.isCreative() && !player.isSpectator() && !player.hasEffect(RegrowthInteractions.INSANITY)) {
            player.addEffect(new MobEffectInstance(RegrowthInteractions.INSANITY, 400, 1, false, false));
            player.playSound(com.local.neodd.ModSounds.JUMPSCARE.get(), 1, 1);
        }
    }

    @Override
    protected boolean shouldDespawnInPeaceful() {
        return getType().getCategory() == net.minecraft.world.entity.MobCategory.MONSTER;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return getType().getCategory() == net.minecraft.world.entity.MobCategory.MONSTER;
    }

    public static AttributeSupplier.Builder createAttributes(double health, double speed, double attack, double followRange) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health).add(Attributes.MOVEMENT_SPEED, speed)
                .add(Attributes.ATTACK_DAMAGE, attack).add(Attributes.FOLLOW_RANGE, followRange)
                .add(Attributes.FLYING_SPEED, speed);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "movement", 4,
                state -> state.setAndContinue(state.isMoving() ? moving : idle)));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}