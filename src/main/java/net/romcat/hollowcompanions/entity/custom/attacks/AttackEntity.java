package net.romcat.hollowcompanions.entity.custom.attacks;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;

public abstract class AttackEntity extends Entity implements GeoEntity {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);;
    public int LifeDuration;
    public int damageAmount;
    public LivingEntity Attacker;

    public AttackEntity(EntityType<? extends Entity> type, World world , Entity Attacker , int LifeDuration , int damageAmount) {
        super(type, world);
        this.Attacker = (LivingEntity) Attacker;
        this.LifeDuration = LifeDuration;
        this.damageAmount = damageAmount;
    }

//    AnimatableInstanceCache getCache(AttackEntity entity){
//        return entity.cache;
//    }


    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public boolean hasNoGravity() {
        return true;
    }

    @Override
    public boolean isAttackable() {
        return false;
    }

    @Override
    public void tick() {
        if (this.Attacker == null) {
            this.discard();
            return;
        }
        if(!this.getWorld().isClient) onCollision();
        if(this.LifeDuration == -1){
            super.tick();
            return;
        }
        if(this.age >= LifeDuration) {
            this.discard();
        }

        super.tick();
    }

//    @Override
//    public boolean collidesWith(Entity other) {
//        boolean ans = super.collidesWith(other);
//        HollowCompanions.LOGGER.info("yes it comes here somehow");
//        if(ans){
//            other.damage(new DamageSource(this.getDamageSources().registry.entryOf(DamageTypes.MOB_ATTACK),  this, this.Attacker), this.damageAmount);
//        }
//        return ans;
//    }

//    public boolean hasCollided(){
//        return !Collided.isEmpty();
//    }

    public void onCollision(){
//        HollowCompanions.LOGGER.info("surely not");
        List<Entity> Collided = this.getWorld().getOtherEntities(this , this.getBoundingBox() , entity -> {
            if(entity == this.Attacker) return false;
            if(this.Attacker instanceof TameableEntity){
                return ((TameableEntity) this.Attacker).getOwner() != entity;
            }
            return true;
        });
        for(Entity entity : Collided){
            entity.damage(new DamageSource(this.getDamageSources().registry.entryOf(DamageTypes.MOB_ATTACK),  this, this.Attacker), this.damageAmount);
//            HollowCompanions.LOGGER.info("here you collided with{}and got dealt{}", entity, this.damageAmount);
        }
        if(!Collided.isEmpty()){
            double dx = this.getX() - this.Attacker.getX();
            double dz = this.getZ() - this.Attacker.getZ();
            this.Attacker.takeKnockback(0.2 , dx , dz);
        }
    }

    @Override
    public boolean canBeHitByProjectile() {
        return false;
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {

    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {

    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {

    }
}
