package net.romcat.hollowcompanions;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.Baker;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.romcat.hollowcompanions.block.ModBlocks;
import net.romcat.hollowcompanions.block.custom.ShatteredMaskBlock;
import net.romcat.hollowcompanions.component.ModDataComponents;

import java.util.Objects;

public class HollowCompanionsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelPredicateProviderRegistry.register(
                ModBlocks.shatteredmaskblock.asItem(), // the BlockItem for your ShatteredMaskBlock
                Identifier.of("hollowcompanions", "mask_state"),
                (ItemStack stack, ClientWorld world, LivingEntity entity, int seed) -> {
                    ShatteredMaskBlock.MaskState state = stack.getOrDefault(ModDataComponents.MASK_STATE , ShatteredMaskBlock.MaskState.SHATTERED_3);
                    return switch (state) {
                        case  SHATTERED_3-> 0.0f;
                        case SHATTERED_2 -> 0.33f;
                        case SHATTERED_1 -> 0.66f;
                        case REPAIRED -> 1f;
                    };
                }
        );
    }
}
