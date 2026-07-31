package net.romcat.hollowcompanions.entity.gecko;

import net.minecraft.util.Identifier;
import net.romcat.hollowcompanions.HollowCompanions;
import net.romcat.hollowcompanions.entity.custom.TheKnightEntity;
import software.bernie.geckolib.model.GeoModel;

public class knightgeomod extends GeoModel<TheKnightEntity> {
    @Override
    public Identifier getModelResource(TheKnightEntity animatable) {
        return Identifier.of(HollowCompanions.MOD_ID , "geo/entity/theknight.geo.json");
    }

    @Override
    public Identifier getTextureResource(TheKnightEntity animatable) {
        return Identifier.of(HollowCompanions.MOD_ID , "textures/entity/knight.png");
    }

    @Override
    public Identifier getAnimationResource(TheKnightEntity animatable) {
        return Identifier.of(HollowCompanions.MOD_ID , "animations/entity/theknight.animation.json");
    }
}
