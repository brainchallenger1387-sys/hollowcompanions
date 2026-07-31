package net.romcat.hollowcompanions.entity.client;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.entity.EntityType;
import net.romcat.hollowcompanions.entity.custom.WanderingHuskEntity;
import net.romcat.hollowcompanions.entity.gecko.WanderingHuskgeomod;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class WanderingHuskRenderer extends GeoEntityRenderer<WanderingHuskEntity> {
    public WanderingHuskRenderer(EntityRendererFactory.Context context) {super(context, new WanderingHuskgeomod());}
}
