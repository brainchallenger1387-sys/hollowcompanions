package net.romcat.hollowcompanions.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.romcat.hollowcompanions.HollowCompanions;
import net.romcat.hollowcompanions.entity.custom.TheKnightEntity;
import net.romcat.hollowcompanions.entity.custom.WanderingHuskEntity;
import net.romcat.hollowcompanions.entity.custom.NailAttackEntity;

public class ModEntities{

    public static final EntityType<TheKnightEntity> KNIGHT = Registry.register(Registries.ENTITY_TYPE ,
            Identifier.of(HollowCompanions.MOD_ID , "knight"),
            EntityType.Builder.create(TheKnightEntity::new , SpawnGroup.CREATURE)
                    .dimensions(0.5f,1f)
                    .build());

    public static final EntityType<WanderingHuskEntity> WANDERING_HUSK = Registry.register(Registries.ENTITY_TYPE ,
            Identifier.of(HollowCompanions.MOD_ID , "wanderinghusk"),
            EntityType.Builder.create(WanderingHuskEntity::new , SpawnGroup.MONSTER)
                    .dimensions(0.8f , 1.2f)
                    .build());

    public static final EntityType<NailAttackEntity> NailAttack = Registry.register(Registries.ENTITY_TYPE ,
            Identifier.of(HollowCompanions.MOD_ID , "nailattack"),
            EntityType.Builder.<NailAttackEntity>create(NailAttackEntity::new, SpawnGroup.MISC)
                    .dimensions(1f , 1f)
                    .build());

    public static void registerModEntities(){
        HollowCompanions.LOGGER.info("registering Mod entities for" + HollowCompanions.MOD_ID);
    }
}
