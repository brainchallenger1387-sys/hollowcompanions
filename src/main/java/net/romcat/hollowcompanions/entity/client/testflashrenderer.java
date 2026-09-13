package net.romcat.hollowcompanions.entity.client;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.romcat.hollowcompanions.entity.custom.NailAttackEntity;
import net.romcat.hollowcompanions.entity.gecko.testflashgeomod;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class testflashrenderer extends GeoEntityRenderer<NailAttackEntity> {
    public testflashrenderer(EntityRendererFactory.Context context) {
        super(context , new testflashgeomod());
    }
}
