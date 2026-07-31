package net.romcat.hollowcompanions.entity.gecko;

import net.minecraft.util.Identifier;
import net.romcat.hollowcompanions.HollowCompanions;
import net.romcat.hollowcompanions.entity.custom.WanderingHuskEntity;
import software.bernie.geckolib.model.GeoModel;

public class WanderingHuskgeomod extends GeoModel<WanderingHuskEntity> {

    @Override
    public Identifier getModelResource(WanderingHuskEntity animatable) {
        return Identifier.of(HollowCompanions.MOD_ID , "geo/entity/wanderinghusk.geo.json");
    }

    @Override
    public Identifier getTextureResource(WanderingHuskEntity animatable) {
        return Identifier.of(HollowCompanions.MOD_ID , "textures/entity/wanderinghusk.png");
    }

    @Override
    public Identifier getAnimationResource(WanderingHuskEntity animatable) {
        return Identifier.of(HollowCompanions.MOD_ID , "animations/entity/wanderinghusk.animation.json");
    }
}
