package net.romcat.hollowcompanions.entity.custom;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.romcat.hollowcompanions.entity.ModEntities;
import net.romcat.hollowcompanions.sound.ModSounds;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.Random;

import static java.lang.Math.max;
import static java.lang.Math.min;

public class TheKnightEntity extends TameableEntity implements GeoEntity {
    //------------------------------------------------FIELDS -----------------------------------------------------
    protected static final RawAnimation IDLE_ANIM = RawAnimation.begin().thenLoop("idle");
    protected static final RawAnimation WALKING_ANIM = RawAnimation.begin().thenLoop("walking");
//    public final AnimationState idleAnimationState = new AnimationState();
//    private int idleAnimationTimeout = 0;
    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    private int LastDealtDamage = 0;
    //-------------------------------------------GETTERS-----------------------------------------------------------
    //-----------------------------------------SETTERS-------------------------------------------------------------

    //--------------------------------------------CONSTRUCTOR ------------------------------------------------------
    public TheKnightEntity(EntityType<? extends TameableEntity> entityType, World world) {
        super(entityType, world);
        this.setInSittingPose(false);
    }

    // --------------------------------------GOALS AND ATTRIBUTES-----------------------------------------------------

    @Override
    protected void initGoals() {
        this.goalSelector.add(0 , new SwimGoal(this));
        this.targetSelector.add(0 , new ConditionalTrackOwnerAttackerGoal(this));
        this.targetSelector.add(0 , new AttackWithOwnerGoal(this));
        this.goalSelector.add(0 , new MeleeAttackGoal(this , 1 , false));
//        this.goalSelector.add(5 , new LookAtEntityGoal(this , PlayerEntity.class , 4.0f));
        this.goalSelector.add(1 , new ConditionalFollowOwnerGoal(this , 1 , 3.0f , 5.0f));
        this.goalSelector.add(2 , new ConditionalWanderAroundGoal(this , 1 ));
        this.targetSelector.add(0, new ConditionalRevengeGoal(this));
    }

    public static DefaultAttributeContainer.Builder createAttribute(){
        return TameableEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH , 5)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED , 0.3)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE , 5)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE , 20)
                .add(EntityAttributes.)
    }

//    @Override
//    protected float modifyAppliedDamage(DamageSource source, float amount) {
////        float num = super.modifyAppliedDamage(source, amount);
////        if(source.isOf(DamageTypes.FALL)){
////            num = 0;
////        }
////        return num;
//    }


    //    @Override
//    public void tick() {
//        super.tick();
//        if(this.getWorld().isClient()){
//            this.setupAnimationStates();
//        }
//    }

    //-------------------------------------------CUSTOM GOALS-------------------------------------------------------
    private static class ConditionalFollowOwnerGoal extends FollowOwnerGoal{
        private final TheKnightEntity knight;
        public ConditionalFollowOwnerGoal(TameableEntity tameable, double speed, float minDistance, float maxDistance) {
            super(tameable, speed, minDistance, maxDistance);
            this.knight = (TheKnightEntity)tameable;
        }
        @Override
        public boolean canStart() {
            return !this.knight.isInSittingPose() && super.canStart();
        }

        @Override
        public boolean shouldContinue() {
            return !this.knight.isInSittingPose() && super.shouldContinue();
        }
    }
    private static class ConditionalWanderAroundGoal extends WanderAroundGoal{
        private final TheKnightEntity knight;
        public ConditionalWanderAroundGoal(PathAwareEntity mob, double speed) {
            super(mob, speed);
            this.knight = (TheKnightEntity) mob;
        }
        public ConditionalWanderAroundGoal(PathAwareEntity mob, double speed, int chance) {
            super(mob, speed, chance);
            this.knight = (TheKnightEntity) mob;
        }
        public ConditionalWanderAroundGoal(PathAwareEntity entity, double speed, int chance, boolean canDespawn) {
            super(entity, speed, chance, canDespawn);
            this.knight = (TheKnightEntity) mob;
        }
        @Override
        public boolean canStart() {
//            HollowCompanions.LOGGER.info("isSitting valuue : " + this.knight.isSitting());
            return super.canStart() && !this.knight.isInSittingPose();
        }

        @Override
        public boolean shouldContinue() {
            return super.shouldContinue() && !this.knight.isInSittingPose();
        }
    }

    private static class ConditionalTrackOwnerAttackerGoal extends TrackOwnerAttackerGoal{
        TheKnightEntity knight;
        public ConditionalTrackOwnerAttackerGoal(TameableEntity tameable) {
            super(tameable);
            this.knight = (TheKnightEntity) tameable;
        }

        @Override
        public boolean canStart() {
            return super.canStart() && !this.knight.isInSittingPose();
        }

        @Override
        public boolean shouldContinue() {
            return super.shouldContinue() && !this.knight.isInSittingPose();
        }
    }

    private static class ConditionalRevengeGoal extends RevengeGoal{
        TheKnightEntity  knight;
        public ConditionalRevengeGoal(PathAwareEntity mob, Class<?>... noRevengeTypes) {
            super(mob, noRevengeTypes);
            this.knight = (TheKnightEntity) mob;
        }
        @Override
        public boolean canStart() {
            return super.canStart() && !this.knight.isInSittingPose();
        }

        @Override
        public boolean shouldContinue() {
            return super.shouldContinue() && !this.knight.isInSittingPose();
        }
    }

    //-----------------------------------------------ANIMATION-----------------------------------------------------
    protected <E extends TheKnightEntity>PlayState mobilityAnimController(final AnimationState<E> event){
        if (this.isInSittingPose()) {
            return event.setAndContinue(RawAnimation.begin().thenLoop("sitting_idle"));
        }
        if (event.isMoving()) {
            return event.setAndContinue(WALKING_ANIM);
        }
        return event.setAndContinue(IDLE_ANIM);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "mobility", 0, this::mobilityAnimController));
        controllers.add(new AnimationController<>(this, "hurt_left", 0, state -> PlayState.STOP)
                .triggerableAnim("hurt_left", RawAnimation.begin().thenPlay("hurt_left")));
        controllers.add(new AnimationController<>(this,"hurt_right", 0 , state -> PlayState.STOP)
                .triggerableAnim("hurt_right", RawAnimation.begin().thenPlay("hurt_right")));
        controllers.add(new AnimationController<>(this , "attack", 0 , state -> PlayState.STOP)
                .triggerableAnim("attack" , RawAnimation.begin().thenPlay("attack")));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.geoCache;
    }

    //----------------------------------------------------NBT-------------------------------------------------------


    //-----------------------------------------------BEHAVIORAL OVERRIDES-------------------------------------------

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return false;
    }

    @Override
    public @Nullable PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return null;
    }

    @Override
    public void tick() {
//        HollowCompanions.LOGGER.info("debug works");
        super.tick();
    }

    @Override
    public boolean isAffectedBySplashPotions() {
        return false;
//        return super.isAffectedBySplashPotions();
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        if (source.isOf(DamageTypes.FALL)){
            return false;
        }
//        if(source.isOf(DamageTypes.PLAYER_ATTACK)){
//            PlayerEntity player = (PlayerEntity) source.getAttacker();
//            if(this.isOwner(player)){
//                return false;
//            }
//        }
        boolean result = super.damage(source, amount);
        if(result) this.setInSittingPose(false);
        return result;
    }
    @Override
    public void onDamaged(DamageSource damageSource) {
        super.onDamaged(damageSource);
        Random random = new Random();
        if(random.nextBoolean()){
            this.triggerAnim("hurt_left" , "hurt_left");
        }
        else{
            this.triggerAnim("hurt_right" , "hurt_right");
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        this.onAttacking(target);
        return true;
    }

    @Override
    public void onAttacking(Entity target) {
        this.triggerAnim("attack" , "attack");
        NailAttackEntity nail = new NailAttackEntity(ModEntities.NailAttack , (ServerWorld)this.getEntityWorld() , this);
        nail.setPosition(this.getPos().add(this.getRotationVector().multiply(1.5)));
        this.getEntityWorld().spawnEntity(nail);
        super.onAttacking(target);
    }

    @Override
    protected float modifyAppliedDamage(DamageSource source, float amount) {
        if(amount == 0x1.fffffeP+127f){
            return 0x1.fffffeP+127f;
        }
        if(amount <= 0){
            return 0;
        }
        int result = (amount >= 15 ? 2 : 1);
        this.LastDealtDamage = result;
        return result;
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        if(this.isTamed() && this.isOwner(player)){
            if(this.getWorld().isClient()) return ActionResult.SUCCESS;
            this.setInSittingPose(!this.isInSittingPose());
            if(this.isInSittingPose()){
                this.stopMovement();
            }
            return ActionResult.SUCCESS;
        }
        return super.interactMob(player, hand);
    }

    @Override
    public boolean canHaveStatusEffect(StatusEffectInstance effect) {
//        return super.canHaveStatusEffect(effect);
        return false;
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource source) {
        return (this.LastDealtDamage == 2 ? ModSounds.KnightHurtDoubleSound : ModSounds.KnightHurtSound);
    }

    @Override
    public boolean shouldTryTeleportToOwner() {
        return false;
    }
}
