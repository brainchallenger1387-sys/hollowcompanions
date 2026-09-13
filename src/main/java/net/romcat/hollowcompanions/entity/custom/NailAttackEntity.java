package net.romcat.hollowcompanions.entity.custom;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.world.World;
import net.romcat.hollowcompanions.entity.custom.attacks.AttackEntity;
import software.bernie.geckolib.animatable.GeoEntity;

public class NailAttackEntity extends AttackEntity implements GeoEntity {
    public static final int LifeDuration = 5;
    public static final int damageAmount = 5;

    public NailAttackEntity(EntityType<? extends AttackEntity> type, World world) {
        super(type, world , null , LifeDuration , damageAmount);
    }

    public NailAttackEntity(EntityType<? extends AttackEntity> type, World world , Entity Attacker) {
        super(type, world , Attacker , LifeDuration , damageAmount);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {

    }
}
