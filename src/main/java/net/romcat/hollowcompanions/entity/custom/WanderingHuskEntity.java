package net.romcat.hollowcompanions.entity.custom;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import net.romcat.hollowcompanions.HollowCompanions;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.util.GeckoLibUtil;

import static java.lang.Byte.valueOf;

public class WanderingHuskEntity extends HostileEntity implements GeoEntity {
    //--------------------------------------FIELDS---------------------------------------------------;

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    private static final TrackedData<Boolean> HAS_TARGET = DataTracker.registerData(WanderingHuskEntity.class,
            TrackedDataHandlerRegistry.BOOLEAN);// & 2 == relative has target , & 4 == absolute has target

    private static final TrackedData<Integer> ChargeInfo = DataTracker.registerData(WanderingHuskEntity.class ,
            TrackedDataHandlerRegistry.INTEGER);

//--------------------------------------------DATA TRACKERS -----------------------------------------------------------

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(HAS_TARGET , false);
        builder.add(ChargeInfo , 0);
    }

    public Boolean hasTarget(){
        return dataTracker.get(HAS_TARGET);
    }
//-------------------------------------------CONSTRUCTOR---------------------------------------------
    public WanderingHuskEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
    }
//----------------------------------------GOALS AND ATTRIBUTES---------------------------------------------
    @Override
    protected void initGoals() {
        this.goalSelector.add(5 , new ConditionalWanderAroundGoal(this , 0.75f , 20));
        this.goalSelector.add(0 , new ConditionalMeleeAttackGoal(this , 1 , false));
        this.targetSelector.add(0 , new ActiveTargetGoal<>(this , TheKnightEntity.class , true , true));
        this.targetSelector.add(0 , new ActiveTargetGoal<>(this , PlayerEntity.class , true , true));
    }

    public static DefaultAttributeContainer.Builder createAttribute(){
        return HostileEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH , 15)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED , 0.15f)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE , 2.5f);
    }
//------------------------------------------CUSTOM GOALS-------------------------------------------------------------
    private static class ConditionalMeleeAttackGoal extends MeleeAttackGoal{
    WanderingHuskEntity wanderingHusk;
        public ConditionalMeleeAttackGoal(PathAwareEntity mob, double speed, boolean pauseWhenMobIdle) {
            super(mob, speed, pauseWhenMobIdle);
            this.wanderingHusk = (WanderingHuskEntity) mob;
        }
        @Override
        public boolean canStart() {
            return super.canStart() && (this.wanderingHusk.dataTracker.get(ChargeInfo) >= 0);
        }

        @Override
            public boolean shouldContinue() {
//                HollowCompanions.LOGGER.info("TheValue : {}" , this.wanderingHusk.dataTracker.get(ChargeInfo) > 0);
                return super.shouldContinue() && (this.wanderingHusk.dataTracker.get(ChargeInfo) >= 0);
            }
    }
    private static class ConditionalWanderAroundGoal extends WanderAroundGoal{
        WanderingHuskEntity wanderingHusk;
        public ConditionalWanderAroundGoal(PathAwareEntity mob, double speed) {
            super(mob, speed);
            this.wanderingHusk = (WanderingHuskEntity) mob;
        }

        public ConditionalWanderAroundGoal(PathAwareEntity mob, double speed, int chance) {
            super(mob, speed, chance);
            this.wanderingHusk = (WanderingHuskEntity) mob;
        }

        public ConditionalWanderAroundGoal(PathAwareEntity entity, double speed, int chance, boolean canDespawn) {
            super(entity, speed, chance, canDespawn);
            this.wanderingHusk = (WanderingHuskEntity) mob;
        }

        @Override
        public boolean canStart() {
            return super.canStart() && !this.wanderingHusk.hasTarget();
        }

        @Override
        public boolean shouldContinue() {
//            HollowCompanions.LOGGER.info("We are moving ...");
            return super.shouldContinue() && !this.wanderingHusk.hasTarget();
        }
    }

//------------------------------------------ANIMATION---------------------------------------------------------------
    protected <E extends WanderingHuskEntity>PlayState mobilityAnimController(final AnimationState<E> events){
//        HollowCompanions.LOGGER.info(
//                "moving={} velocity={} limbSwing={} limbSwingAmount={}",
//                events.isMoving(),
//                this.getVelocity(),
//                this.limbAnimator.getPos(),
//                this.limbAnimator.getSpeed()
//        );
//        HollowCompanions.LOGGER.info("Here is what ya wanted pal" + this.getMovementSpeed());
        if(this.hasTarget()  && (events.isMoving()) && dataTracker.get(ChargeInfo) > 0){
//            HollowCompanions.LOGGER.info("Here are what you wanted :{}"  , dataTracker.get(ChargeInfo) );

            return events.setAndContinue(RawAnimation.begin().thenLoop("chasing"));
        }
        if((events.isMoving() || this.limbAnimator.getSpeed() > 2e-5)  && dataTracker.get(ChargeInfo) >= 0 && !this.hasTarget()){
//            HollowCompanions.LOGGER.info("No way it fucking doesnt register");
            return events.setAndContinue(RawAnimation.begin().thenLoop("walking"));
        }
//        this.stopMovement();
        return events.setAndContinue(RawAnimation.begin().thenLoop("idle"));
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this , "mobility" , 0 , this::mobilityAnimController));
        controllers.add(new AnimationController<>(this , "attack" , 0 , state -> PlayState.STOP)
                .triggerableAnim("attack" , RawAnimation.begin().thenPlay("attack")));
    }

    @Override
    public void onAttacking(Entity target) {
        this.triggerAnim("attack" , "attack");
        super.onAttacking(target);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return geoCache;
    }
    //------------------------------------------BEHAVIORAL OVERRIDES------------------------------------------------


    @Override
    public void setTarget(@Nullable LivingEntity target) {
        super.setTarget(target); // dont know yet if other targets count in this or not.
        if(!this.getWorld().isClient()){
            dataTracker.set(HAS_TARGET, (target != null));
            dataTracker.set(ChargeInfo, (target != null ? dataTracker.get(ChargeInfo) : 0));
        }
        EntityAttributeInstance speedAttribute = this.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED);
        if(speedAttribute == null) return;
        speedAttribute.removeModifier(Identifier.of(HollowCompanions.MOD_ID , "chase_speed"));
        if(target != null){
//            HollowCompanions.LOGGER.info("So um here is the target{}" , this.getTarget());
            speedAttribute.addTemporaryModifier(new EntityAttributeModifier(
                    Identifier.of(HollowCompanions.MOD_ID , "chase_speed"),
                    1,
                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
            ));
        }
    }

    @Override
    public void tickMovement() {
//        HollowCompanions.LOGGER.info("maybe " +  this.getMovementSpeed());
        if(this.hasTarget()){
            int ChargeTime = dataTracker.get(ChargeInfo);
//            HollowCompanions.LOGGER.info("Here is ya first ChargeTime:{}" ,  ChargeTime);
            if(ChargeTime < 0){
//            HollowCompanions.LOGGER.info("LOGICALLY SPEAKING IT SHOULD COME HERE");
//            this.stopMovement();
//            HollowCompanions.LOGGER.info(
//                "velocity={} limbSwing={} limbSwingAmount={}",
//                this.getVelocity(),
//                this.limbAnimator.getPos(),
//                this.limbAnimator.getSpeed()
//        );
                dataTracker.set(ChargeInfo, ++ChargeTime);
                if(ChargeTime == 0){
                    dataTracker.set(ChargeInfo, 40);
                }
            }
            if(ChargeTime > 0){
                dataTracker.set(ChargeInfo , --ChargeTime);
                if(ChargeTime == 0){
                    dataTracker.set(ChargeInfo, -5);
                }
            }
            if (dataTracker.get(ChargeInfo) == 0 && this.hasTarget()) {
//                HollowCompanions.LOGGER.info("so um hello?");
                this.stopMovement();
                dataTracker.set(ChargeInfo, 40);
            }
        }
        super.tickMovement();
    }

}
