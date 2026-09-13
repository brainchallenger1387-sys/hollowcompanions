package net.romcat.hollowcompanions.entity.gecko;

import net.minecraft.util.Identifier;
import net.romcat.hollowcompanions.HollowCompanions;
import net.romcat.hollowcompanions.entity.custom.NailAttackEntity;
import software.bernie.geckolib.model.GeoModel;

public class testflashgeomod extends GeoModel<NailAttackEntity> {
    @Override
    public Identifier getModelResource(NailAttackEntity animatable) {
        return Identifier.of(HollowCompanions.MOD_ID , "geo/entity/testflash.geo.json");
    }

    @Override
    public Identifier getTextureResource(NailAttackEntity animatable) {
        return Identifier.of(HollowCompanions.MOD_ID , "textures/entity/testflash.png");
    }

    @Override
    public Identifier getAnimationResource(NailAttackEntity animatable) {
        return null;
    }
}
