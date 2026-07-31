package net.romcat.hollowcompanions.entity.client;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.TameableEntity;
import net.romcat.hollowcompanions.entity.custom.TheKnightEntity;
import net.romcat.hollowcompanions.entity.gecko.knightgeomod;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class TheKnightRenderer extends GeoEntityRenderer<TheKnightEntity> {
    public TheKnightRenderer(EntityRendererFactory.Context context) {
        super(context, new knightgeomod());
    }
}
