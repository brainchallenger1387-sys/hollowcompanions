package net.romcat.hollowcompanions.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.romcat.hollowcompanions.HollowCompanions;
import net.romcat.hollowcompanions.block.custom.ShatteredMaskBlock;
import net.romcat.hollowcompanions.component.ModDataComponents;
import net.romcat.hollowcompanions.item.custom.MaskBlockItem;

public class ModBlocks {
    private static Block registerBlock(String name , Block block){
        registerBlockItem(name , block);
        return Registry.register(Registries.BLOCK , Identifier.of(HollowCompanions.MOD_ID , name) , block);
    }

    private static void registerBlockItem(String name , Block block){
        Registry.register(Registries.ITEM , Identifier.of(HollowCompanions.MOD_ID , name) , new BlockItem(block ,
                new Item.Settings()));
    }

    private static Block registerCustomBlock(String name , Block block){
        Registry.register(Registries.ITEM , Identifier.of(HollowCompanions.MOD_ID , name), new MaskBlockItem(block ,
                new Item.Settings().maxCount(1)));
        return Registry.register(Registries.BLOCK , Identifier.of(HollowCompanions.MOD_ID , name) , block);
    }

    public static Block shatteredmaskblock = registerCustomBlock("maskblock" , new ShatteredMaskBlock(
            AbstractBlock.Settings.create().requiresTool().strength(2.0f).sounds(BlockSoundGroup.BONE).nonOpaque())
    );
    public static void registerModBlocks(){
        HollowCompanions.LOGGER.info("registers Mod blocks for " + HollowCompanions.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            ItemStack mask1 = new ItemStack(ModBlocks.shatteredmaskblock);
            mask1.setCount(1);
            ItemStack mask2 = mask1.copy();
            ItemStack mask3 = mask1.copy();
            ItemStack mask4 = mask1.copy();
            mask1.set(ModDataComponents.MASK_STATE , ShatteredMaskBlock.MaskState.SHATTERED_3);
            mask2.set(ModDataComponents.MASK_STATE , ShatteredMaskBlock.MaskState.SHATTERED_2);
            mask3.set(ModDataComponents.MASK_STATE , ShatteredMaskBlock.MaskState.SHATTERED_1);
            mask4.set(ModDataComponents.MASK_STATE , ShatteredMaskBlock.MaskState.REPAIRED);
            entries.add(mask4);entries.add(mask1);entries.add(mask2);entries.add(mask3);
        });

    }
}
